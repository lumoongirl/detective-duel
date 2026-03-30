package main;

import java.util.Map;

public class CaseStudyData {
    private final String title;
    private final String infoText;
    private final String imageClasspath;
    private final String imageFileFallback;
    private final Map<String, String> stats;

    public CaseStudyData(String title, String infoText,
                         String imageClasspath, String imageFileFallback,
                         Map<String, String> stats) {
        this.title = title;
        this.infoText = infoText;
        this.imageClasspath = imageClasspath;
        this.imageFileFallback = imageFileFallback;
        this.stats = stats;
    }

    public String getTitle() {
        return title;
    }

    public String getInfoText() {
        return infoText;
    }

    public String getImageClasspath() {
        return imageClasspath;
    }

    public String getImageFileFallback() {
        return imageFileFallback;
    }

    public Map<String, String> getStats() {
        return stats;
    }
}