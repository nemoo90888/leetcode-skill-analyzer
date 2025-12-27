package com.leetcode.api.server;

import com.leetcode.api.dto.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class LeetCodeService {

    private static final String URL = "https://leetcode.com/graphql";

    public UserProfileResponse fetchUserProfile(String username) {

        String query = """
        {
          matchedUser(username: "%s") {
            submitStatsGlobal {
              acSubmissionNum {
                difficulty
                count
              }
            }
          }
        }
        """.formatted(username);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("User-Agent", "Mozilla/5.0");

        Map<String, Object> body = Map.of("query", query);
        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(body, headers);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Map> response =
                restTemplate.postForEntity(URL, entity, Map.class);

        Map data = (Map) ((Map) response.getBody()).get("data");
        Map matchedUser = (Map) data.get("matchedUser");

        if (matchedUser == null) {
            throw new RuntimeException("User not found or profile is private");
        }

        // ---- COUNTS ----
        int easy = 0, medium = 0, hard = 0;

        List<Map> acList =
                (List<Map>) ((Map) matchedUser.get("submitStatsGlobal"))
                        .get("acSubmissionNum");

        for (Map item : acList) {
            String diff = (String) item.get("difficulty");
            int count = (Integer) item.get("count");

            switch (diff) {
                case "Easy" -> easy = count;
                case "Medium" -> medium = count;
                case "Hard" -> hard = count;
            }
        }

        int total = easy + medium + hard;
        int score = easy + (medium * 2) + (hard * 3);

        double easyPct = round((double) easy / total * 100);
        double medPct = round((double) medium / total * 100);
        double hardPct = round((double) hard / total * 100);

        double hardRatio = round((double) hard / total);

        // ---- LEVEL ----
        String level;
        List<String> reasons = new ArrayList<>();

        if (total < 50 || score < 100) {
            level = "Beginner";
            reasons.add("Low total solved problems");
            reasons.add("Weighted score below threshold");
        } else if (hardRatio >= 0.20) {
            level = "Intermediate";
            reasons.add("High exposure to hard problems");
        } else {
            level = "Intermediate";
            reasons.add("Balanced difficulty distribution");
        }

        // ---- INSIGHTS ----
        InsightsDto insights = new InsightsDto();
        insights.setHardRatio(hardRatio);
        insights.setDifficultyBias(
                hardPct > 20 ? "Medium–Hard" : "Easy–Medium");
        insights.setConsistencyLevel(
                total < 50 ? "Low" : total < 150 ? "Moderate" : "High");
        insights.setClassificationReason(reasons);

        // ---- STATS ----
        StatsDto stats = new StatsDto();
        stats.setEasy(easy);
        stats.setMedium(medium);
        stats.setHard(hard);
        stats.setTotalSolved(total);
        stats.setScore(score);
        stats.setEasyPercent(easyPct);
        stats.setMediumPercent(medPct);
        stats.setHardPercent(hardPct);

        // ---- RESPONSE ----
        UserProfileResponse res = new UserProfileResponse();
        res.setUsername(username);
        res.setStats(stats);
        res.setInsights(insights);
        res.setLevel(level);
        res.setLanguagesUsed(Collections.emptyMap());

        return res;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
