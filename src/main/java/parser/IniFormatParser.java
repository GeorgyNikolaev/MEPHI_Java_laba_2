package parser;

import domain.Mission;
import exception.MissionParsingException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

class IniFormatParser extends TextFormatParser {
    @Override
    public boolean supports(String content) {
        return content.contains("[MISSION]") || content.contains("[CURSE]");
    }

    @Override
    public Map<String, Object> parseToMap(Path file) throws MissionParsingException {
        // Парсинг INI-формата
        try {
            String content = Files.readString(file);
            Map<String, Map<String, String>> sections = parseSections(content);
//            return sections;
            return Map.of();
        } catch (IOException e) {
            throw new MissionParsingException(
                    "Не удалось прочитать формат текстового файла: " + file
            );
        }
    }

    private Map<String, Map<String, String>> parseSections(String content) {
        Map<String, Map<String, String>> sections = new HashMap<>();
        String currentSection = null;

        for (String line : content.lines().toList()) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) continue;

            if (line.startsWith("[") && line.endsWith("]")) {
                currentSection = line.substring(1, line.length() - 1);
                sections.put(currentSection, new HashMap<>());
            } else if (currentSection != null && line.contains("=")) {
                String[] parts = line.split("=", 2);
                sections.get(currentSection).put(parts[0].trim(), parts[1].trim());
            }
        }

        return sections;
    }
}
