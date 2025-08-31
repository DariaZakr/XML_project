package model;

import javax.xml.bind.annotation.*;
import java.util.*;


@XmlAccessorType(XmlAccessType.FIELD)
public class StatisticalInfo {
    @XmlElement(name = "statisticsEntry")
    private List<StatisticsEntry> statisticsEntry = new ArrayList<>();


    public StatisticalInfo() {}
    public StatisticalInfo(List<StatisticsEntry> entries) { this.statisticsEntry = entries; }


    public List<StatisticsEntry> getStatisticsEntry() { return statisticsEntry; }
    public void setStatisticsEntry(List<StatisticsEntry> statisticsEntry) { this.statisticsEntry = statisticsEntry; }
}