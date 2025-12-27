package com.leetcode.api.dto;

import java.util.Map;

public class UserProfileResponse {

    private String username;
    private StatsDto stats;
    private InsightsDto insights;
    private String level;
    private Map<String, Integer> languagesUsed;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public StatsDto getStats() { return stats; }
    public void setStats(StatsDto stats) { this.stats = stats; }

    public InsightsDto getInsights() { return insights; }
    public void setInsights(InsightsDto insights) {
        this.insights = insights;
    }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public Map<String, Integer> getLanguagesUsed() { return languagesUsed; }
    public void setLanguagesUsed(Map<String, Integer> languagesUsed) {
        this.languagesUsed = languagesUsed;
    }
}
