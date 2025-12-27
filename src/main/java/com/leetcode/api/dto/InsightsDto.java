package com.leetcode.api.dto;

import java.util.List;

public class InsightsDto {

    private double hardRatio;
    private String difficultyBias;
    private String consistencyLevel;
    private List<String> classificationReason;

    public double getHardRatio() { return hardRatio; }
    public void setHardRatio(double hardRatio) { this.hardRatio = hardRatio; }

    public String getDifficultyBias() { return difficultyBias; }
    public void setDifficultyBias(String difficultyBias) {
        this.difficultyBias = difficultyBias;
    }

    public String getConsistencyLevel() { return consistencyLevel; }
    public void setConsistencyLevel(String consistencyLevel) {
        this.consistencyLevel = consistencyLevel;
    }

    public List<String> getClassificationReason() {
        return classificationReason;
    }

    public void setClassificationReason(List<String> classificationReason) {
        this.classificationReason = classificationReason;
    }
}
