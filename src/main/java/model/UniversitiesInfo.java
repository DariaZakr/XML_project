package model;

import javax.xml.bind.annotation.*;
import java.util.*;


@XmlAccessorType(XmlAccessType.FIELD)
public class UniversitiesInfo {
    @XmlElement(name = "universityEntry")
    private List<UniversityEntry> universityEntry = new ArrayList<>();


    public UniversitiesInfo() {}
    public UniversitiesInfo(List<UniversityEntry> entries) { this.universityEntry = entries; }


    public List<UniversityEntry> getUniversityEntry() { return universityEntry; }
    public void setUniversityEntry(List<UniversityEntry> universityEntry) { this.universityEntry = universityEntry; }
}