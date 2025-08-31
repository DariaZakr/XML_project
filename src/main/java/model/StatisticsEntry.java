package model;

import javax.xml.bind.annotation.*;


@XmlAccessorType(XmlAccessType.FIELD)
public class StatisticsEntry {
    @XmlElement(name = "universityProfile")
    private UniversityProfile universityProfile;


    @XmlElement(name = "avgScore")
    private double avgScore;


    public StatisticsEntry() {}


    public StatisticsEntry(UniversityProfile profile, double avgScore) {
        this.universityProfile = profile;
        this.avgScore = avgScore;
    }


    // getters/setters
    public UniversityProfile getUniversityProfile() { return universityProfile; }
    public void setUniversityProfile(UniversityProfile universityProfile) { this.universityProfile = universityProfile; }
    public double getAvgScore() { return avgScore; }
    public void setAvgScore(double avgScore) { this.avgScore = avgScore; }
}