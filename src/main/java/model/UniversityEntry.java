package model;

import javax.xml.bind.annotation.*;


@XmlAccessorType(XmlAccessType.FIELD)
public class UniversityEntry {
    @XmlElement(name = "universityId")
    private String universityId;


    @XmlElement(name = "universityName")
    private String universityName;


    @XmlElement(name = "universityProfile")
    private UniversityProfile universityProfile;


    public UniversityEntry() {}


    public UniversityEntry(String universityId, String universityName, UniversityProfile profile) {
        this.universityId = universityId;
        this.universityName = universityName;
        this.universityProfile = profile;
    }


    // getters/setters
    public String getUniversityId() { return universityId; }
    public void setUniversityId(String universityId) { this.universityId = universityId; }
    public String getUniversityName() { return universityName; }
    public void setUniversityName(String universityName) { this.universityName = universityName; }
    public UniversityProfile getUniversityProfile() { return universityProfile; }
    public void setUniversityProfile(UniversityProfile universityProfile) { this.universityProfile = universityProfile; }
}