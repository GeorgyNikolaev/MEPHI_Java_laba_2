package parser;

import exception.MissionParsingException;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Универсальный парсер XML.
 * Конвертирует XML → Map, корректно обрабатывая списки элементов.
 */
public class XmlMissionParser extends MissionParser {

    @Override
    public Map<String, Object> parseToMap(Path file) throws MissionParsingException {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file.toFile());
            doc.getDocumentElement().normalize();

            return (Map<String, Object>) elementToMap(doc.getDocumentElement());

        } catch (Exception e) {
            throw new MissionParsingException("Ошибка парсинга XML: " + file, e);
        }
    }

    /**
     * Рекурсивно конвертирует элемент в Map или List
     */
    @SuppressWarnings("unchecked")
    private Object elementToMap(Element element) {
        String tagName = element.getTagName();
        NodeList children = element.getChildNodes();

        // Считаем текстовые и элементные дети
        List<Element> elementChildren = new ArrayList<>();
        StringBuilder textContent = new StringBuilder();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                elementChildren.add((Element) child);
            } else if (child.getNodeType() == Node.TEXT_NODE) {
                String text = child.getTextContent().trim();
                if (!text.isEmpty()) {
                    textContent.append(text);
                }
            }
        }

        // Если есть только текст — возвращаем строку
        if (elementChildren.isEmpty()) {
            String text = textContent.toString().trim();
            return text.isEmpty() ? Map.of() : text;
        }

        // Если есть вложенные элементы
        Map<String, Object> result = new HashMap<>();

        // Группируем дети по тегам
        Map<String, List<Object>> grouped = new HashMap<>();

        for (Element child : elementChildren) {
            String childTag = child.getTagName();
            Object childValue = elementToMap(child);

            grouped.computeIfAbsent(childTag, k -> new ArrayList<>()).add(childValue);
        }

        // Для каждого тега: если один элемент — кладём как есть, если много — в список
        for (Map.Entry<String, List<Object>> entry : grouped.entrySet()) {
            List<Object> values = entry.getValue();
            if (values.size() == 1) {
                result.put(entry.getKey(), values.get(0));
            } else {
                result.put(entry.getKey(), values);
            }
        }

        // Если у элемента есть и текст, и дети — добавляем текст как #text
        if (!textContent.toString().trim().isEmpty() && !result.isEmpty()) {
            result.put("#text", textContent.toString().trim());
        }

        return result;
    }
}