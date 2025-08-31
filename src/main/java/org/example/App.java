package org.example;

import model.*;
import service.*;


import javax.xml.bind.JAXBException;
import java.io.IOException;
import java.nio.file.Path;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.logging.*;


public class App {
    private static final Logger log = Logger.getLogger(App.class.getName());


    public static void main(String[] args) {
        try {
// 1) Собираем объект Root с точной структурой
            Root root = buildSampleData();


// 2) Генерируем XML и JSON
            Path xmlPath = new XmlWriter().writeXml(root, Path.of("xmlReqs"));
            Path jsonPath = new JsonWriter().writeJson(root, Path.of("jsonReqs"));


            log.info("Готово!\nXML: " + xmlPath.toAbsolutePath() +
                    "\nJSON: " + jsonPath.toAbsolutePath());
        } catch (JAXBException | IOException e) {
            log.log(Level.SEVERE, "Ошибка при генерации файлов", e);
        }
    }


    private static Root buildSampleData() {
// --- studentsInfo ---
        List<StudentEntry> students = Arrays.asList(
                new StudentEntry("Петров П. А.", "0001-high", 5.0),
                new StudentEntry("Алексеев С. В.", "0001-high", 5.0),
                new StudentEntry("Соколов В. В.", "0004-high", 4.8),
                new StudentEntry("Иванов А. Г.", "0001-high", 4.8),
                new StudentEntry("Васильев В. П.", "0001-high", 4.7),
                new StudentEntry("Козлов М. В.", "0002-high", 4.6),
                new StudentEntry("Игнатьев М. М.", "0003-high", 4.3),
                new StudentEntry("Фёдоров А. И.", "0002-high", 4.2),
                new StudentEntry("Иванов И. А.", "0002-high", 4.0),
                new StudentEntry("Витальев В. А.", "0001-high", 4.0),
                new StudentEntry("Сидоров Е. Г.", "0004-high", 3.9)
        );
        StudentsInfo studentsInfo = new StudentsInfo(new ArrayList<>(students));


// --- universitiesInfo ---
        List<UniversityEntry> unis = Arrays.asList(
                new UniversityEntry("0005-high", "Самарский Медицинский Институт", UniversityProfile.MEDICINE),
                new UniversityEntry("0003-high", "Московский Государственный Медицинский Университет", UniversityProfile.MEDICINE),
                new UniversityEntry("0002-high", "Московский Придуманный Институт", UniversityProfile.PHYSICS),
                new UniversityEntry("0007-high", "Казанский Университет Вычислений", UniversityProfile.MATHEMATICS),
                new UniversityEntry("0001-high", "Московский Выдуманный Университет", UniversityProfile.PHYSICS),
                new UniversityEntry("0004-high", "Тамбовский Университет Медицины", UniversityProfile.MEDICINE),
                new UniversityEntry("0006-high", "Воронежский Литературно-Переводческий Университет", UniversityProfile.LINGUISTICS)
        );
        UniversitiesInfo universitiesInfo = new UniversitiesInfo(new ArrayList<>(unis));


// --- statisticalInfo ---
        List<StatisticsEntry> stats = Arrays.asList(
                new StatisticsEntry(UniversityProfile.LINGUISTICS, 0.0),
                new StatisticsEntry(UniversityProfile.MEDICINE, 4.33),
                new StatisticsEntry(UniversityProfile.MATHEMATICS, 0.0),
                new StatisticsEntry(UniversityProfile.PHYSICS, 4.54)
        );
        StatisticalInfo statisticalInfo = new StatisticalInfo(new ArrayList<>(stats));


// processedAt в формате 2021-04-11T18:39:17.285+03:00
        String processedAt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
                .format(OffsetDateTime.now());


        return new Root(studentsInfo, universitiesInfo, statisticalInfo, processedAt);
    }
}