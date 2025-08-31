package model;

import javax.xml.bind.annotation.*;
import java.util.*;


@XmlAccessorType(XmlAccessType.FIELD)
public class StudentsInfo {
    @XmlElement(name = "studentEntry")
    private List<StudentEntry> studentEntry = new ArrayList<>();


    public StudentsInfo() {}
    public StudentsInfo(List<StudentEntry> entries) { this.studentEntry = entries; }


    public List<StudentEntry> getStudentEntry() { return studentEntry; }
    public void setStudentEntry(List<StudentEntry> studentEntry) { this.studentEntry = studentEntry; }
}