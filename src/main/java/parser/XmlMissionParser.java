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
 * НЕ знает о структуре миссии — только конвертирует XML в Map.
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

            // Конвертируем корневой элемент в Map
            return elementToMap(doc.getDocumentElement());

        } catch (Exception e) {
            throw new MissionParsingException("Ошибка парсинга XML: " + file, e);
        }
    }

    /**
     * Рекурсивно конвертирует XML-элемент в Map
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> elementToMap(Element element) {
        Map<String, Object> result = new HashMap<>();

        NodeList children = element.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);

            if (child.getNodeType() != Node.ELEMENT_NODE) {
                continue;
            }

            Element childElem = (Element) child;
            String tagName = childElem.getTagName();

            // Рекурсивно обрабатываем вложенные элементы
            Map<String, Object> childMap = elementToMap(childElem);

            // Если есть текстовое содержимое и нет вложенных элементов — возвращаем строку
            String textContent = childElem.getTextContent().trim();
            boolean hasElementChildren = false;

            NodeList subChildren = childElem.getChildNodes();
            for (int j = 0; j < subChildren.getLength(); j++) {
                if (subChildren.item(j).getNodeType() == Node.ELEMENT_NODE) {
                    hasElementChildren = true;
                    break;
                }
            }

            Object value = hasElementChildren ? childMap :
                    (textContent.isEmpty() ? childMap : textContent);

            // Обработка повторяющихся элементов (списки)
            if (result.containsKey(tagName)) {
                Object existing = result.get(tagName);
                if (existing instanceof List) {
                    ((List<Object>) existing).add(value);
                } else {
                    List<Object> list = new ArrayList<>();
                    list.add(existing);
                    list.add(value);
                    result.put(tagName, list);
                }
            } else {
                result.put(tagName, value);
            }
        }

        return result;
    }
}