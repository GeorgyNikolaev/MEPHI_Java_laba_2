package parser;

import domain.*;
import enums.*;
import exception.MissionParsingException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.*;


public class TextMissionParser extends MissionParser {
    private final List<TextFormatParser> parsers;

    public TextMissionParser() {
        this.parsers = List.of(
                new IniFormatParser(),      // Формат с секциями [MISSION]
                new PropertiesFormatParser() // Формат с точками curse.name
        );
    }

    @Override
    public Map<String, Object> parseToMap(Path file) throws MissionParsingException {
        return Map.of();
    }

    @Override
    public Mission parse(Path file) throws MissionParsingException {
        try {
            String content = Files.readString(file);

            // Пробуем каждый парсер пока один не сработает
            for (TextFormatParser parser : parsers) {
                if (parser.supports(content)) {
                    return parser.parse(file);
                }
            }

            throw new MissionParsingException(
                    "Не удалось определить формат текстового файла: " + file
            );
        } catch (IOException e) {
            throw new MissionParsingException(
                    "Не удалось прочитать формат текстового файла: " + file
            );
        }
    }
}