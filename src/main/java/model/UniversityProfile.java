package model;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


@XmlType(name = "universityProfile")
@XmlEnum
public enum UniversityProfile {
    LINGUISTICS,
    MEDICINE,
    MATHEMATICS,
    PHYSICS
}