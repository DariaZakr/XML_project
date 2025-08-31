package model;

import javax.xml.bind.annotation.*;


@XmlRootElement(name = "root")
@XmlAccessorType(XmlAccessType.FIELD)
public class Root {
    @XmlElement(name = "studentsInfo")
    private StudentsInfo studentsInfo;


    @XmlElement(name = "universitiesInfo")
    private UniversitiesInfo universitiesInfo;


    @XmlElement(name = "statisticalInfo")
    private StatisticalInfo statisticalInfo;


    @XmlElement(name = "processedAt")
    private String processedAt; // строка в формате 2021-04-11T18:39:17.285+03:00


    public Root() {}


    public Root(StudentsInfo studentsInfo, UniversitiesInfo universitiesInfo,
                StatisticalInfo statisticalInfo, String processedAt) {
        this.studentsInfo = studentsInfo;
        this.universitiesInfo = universitiesInfo;
        this.statisticalInfo = statisticalInfo;
        this.processedAt = processedAt;
    }


    // getters/setters
    public StudentsInfo getStudentsInfo() { return studentsInfo; }
    public void setStudentsInfo(StudentsInfo studentsInfo) { this.studentsInfo = studentsInfo; }
    public UniversitiesInfo getUniversitiesInfo() { return universitiesInfo; }
    public void setUniversitiesInfo(UniversitiesInfo universitiesInfo) { this.universitiesInfo = universitiesInfo; }
    public StatisticalInfo getStatisticalInfo() { return statisticalInfo; }
    public void setStatisticalInfo(StatisticalInfo statisticalInfo) { this.statisticalInfo = statisticalInfo; }
    public String getProcessedAt() { return processedAt; }
    public void setProcessedAt(String processedAt) { this.processedAt = processedAt; }
}