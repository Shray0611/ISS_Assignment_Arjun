package corejava.xml;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class XmlDemo {

    public static void main(String[] args) {

        try {
            File xmlFile = new File("student.xml");

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();

            Document doc = builder.parse(xmlFile);

            doc.getDocumentElement().normalize();

            System.out.println("Root Element: " +
                    doc.getDocumentElement().getNodeName());

            NodeList studentList =
                    doc.getElementsByTagName("student");

            for (int i = 0; i < studentList.getLength(); i++) {

                Node node = studentList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {

                    Element element = (Element) node;

                    String id = element.getAttribute("id");

                    String name = element
                            .getElementsByTagName("name")
                            .item(0).getTextContent();

                    String branch = element
                            .getElementsByTagName("branch")
                            .item(0).getTextContent();

                    System.out.println(
                            "ID: " + id +
                            " | Name: " + name +
                            " | Branch: " + branch
                    );
                }
            }

        } catch (Exception e) {
            System.out.println("Error reading XML: " + e.getMessage());
        }
    }
}
