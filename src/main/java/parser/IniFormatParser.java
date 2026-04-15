package parser;

import domain.Mission;
import exception.MissionParsingException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class IniFormatParser extends TextFormatParser {
    @Override
    public boolean supports(String content) {
        return content.contains("[MISSION]") || content.contains("[CURSE]");
    }

    @Override
    public Map<String, Object> parseToMap(Path file) throws MissionParsingException {
        try {
            String content = Files.readString(file);
            return parseIniToMap(content);
        } catch (IOException e) {
            throw new MissionParsingException("Ошибка чтения INI файла: " + file, e);
        }
    }

    @SuppressWarnings("unchecked")
    private Map<String, Object> parseIniToMap(String content) {
        Map<String, Object> result = new HashMap<>();
        Map<String, List<Map<String, String>>> multiSections = new HashMap<>();

        String currentSection = null;
        Map<String, String> currentData = new HashMap<>();

        for (String line : content.lines().toList()) {
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#") || line.startsWith(";")) {
                continue;
            }

            // Секция [NAME]
            if (line.startsWith("[") && line.endsWith("]")) {
                // Сохраняем предыдущую секцию
                if (currentSection != null) {
                    saveSection(result, multiSections, currentSection, currentData);
                }
                currentSection = line.substring(1, line.length() - 1).trim();
                currentData = new HashMap<>();
                continue;
            }

            // Ключ=значение
            if (currentSection != null && line.contains("=")) {
                int eqIdx = line.indexOf('=');
                String key = line.substring(0, eqIdx).trim();
                String value = line.substring(eqIdx + 1).trim();
                currentData.put(key, value);
            }
        }

        // Сохраняем последнюю секцию
        if (currentSection != null) {
            saveSection(result, multiSections, currentSection, currentData);
        }

        // Добавляем повторяющиеся секции как списки
        for (Map.Entry<String, List<Map<String, String>>> entry : multiSections.entrySet()) {
            result.put(entry.getKey().toLowerCase(), entry.getValue());
        }

        return result;
    }

    private void saveSection(Map<String, Object> result,
                             Map<String, List<Map<String, String>>> multiSections,
                             String sectionName,
                             Map<String, String> data) {
        String key = sectionName.toLowerCase();

        // Проверяем, повторяющаяся ли секция
        if (result.containsKey(key) || multiSections.containsKey(key)) {
            // Это повторяющаяся секция (SORCERER, TECHNIQUE, и т.д.)
            multiSections.computeIfAbsent(key, k -> new ArrayList<>()).add(data);
        } else if (!data.isEmpty()) {
            // Уникальная секция (MISSION, CURSE, и т.д.)
            result.put(key, data);
        }
    }
}
