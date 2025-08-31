package service;

import model.Root;


import javax.xml.bind.*;
import java.io.IOException;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;


public class XmlWriter {
    private static final Logger log = Logger.getLogger(XmlWriter.class.getName());


    public Path writeXml(Root data, Path outDir) throws JAXBException, IOException {
        if (!Files.exists(outDir)) {
            Files.createDirectories(outDir);
        }
        String ts = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss").format(LocalDateTime.now());
        Path out = outDir.resolve("req-" + ts + ".xml");


        JAXBContext context = JAXBContext.newInstance(Root.class);
        Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        marshaller.marshal(data, out.toFile());


        log.info("XML сохранён: " + out.toAbsolutePath());
        return out;
    }
}
