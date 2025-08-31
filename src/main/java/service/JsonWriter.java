package service;

import model.Root;
import util.JsonUtil;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.logging.*;


public class JsonWriter {
    private static final Logger log = Logger.getLogger(JsonWriter.class.getName());


    public Path writeJson(Root data, Path outDir) throws IOException {
        if (!Files.exists(outDir)) {
            Files.createDirectories(outDir);
        }
        String ts = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss").format(LocalDateTime.now());
        Path out = outDir.resolve("req-" + ts + ".json");
        String json = JsonUtil.toJson(data); // pretty printing включён в JsonUtil
        Files.writeString(out, json, StandardCharsets.UTF_8);
        log.info("JSON сохранён: " + out.toAbsolutePath());
        return out;
    }
}
