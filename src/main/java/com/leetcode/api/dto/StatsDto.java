package com.leetcode.api.dto;

public class StatsDto {

    private int easy;
    private int medium;
    private int hard;
    private int totalSolved;
    private int score;

    private double easyPercent;
    private double mediumPercent;
    private double hardPercent;

    public int getEasy() { return easy; }
    public void setEasy(int easy) { this.easy = easy; }

    public int getMedium() { return medium; }
    public void setMedium(int medium) { this.medium = medium; }

    public int getHard() { return hard; }
    public void setHard(int hard) { this.hard = hard; }

    public int getTotalSolved() { return totalSolved; }
    public void setTotalSolved(int totalSolved) { this.totalSolved = totalSolved; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public double getEasyPercent() { return easyPercent; }
    public void setEasyPercent(double easyPercent) { this.easyPercent = easyPercent; }

    public double getMediumPercent() { return mediumPercent; }
    public void setMediumPercent(double mediumPercent) { this.mediumPercent = mediumPercent; }

    public double getHardPercent() { return hardPercent; }
    public void setHardPercent(double hardPercent) { this.hardPercent = hardPercent; }
}
