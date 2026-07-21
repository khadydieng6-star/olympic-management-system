package sn.olympic.olympicmanagementsystem.soap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.xml.xpath.XPathExpression;
import org.springframework.xml.xpath.XPathExpressionFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import sn.olympic.olympicmanagementsystem.repository.AthleteRepository;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.dom.DOMResult;
import java.io.StringWriter;
import java.util.List;

@Endpoint
public class AthleteEndpoint {

    private static final String NAMESPACE_URI = "http://olympic.sn/athletes";

    @Autowired
    private AthleteRepository athleteRepository;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAthleteRequest")
    @ResponsePayload
    public Element getAthlete(@RequestPayload Element requestElement) throws Exception {
        long id = Long.parseLong(requestElement.getElementsByTagNameNS(NAMESPACE_URI, "id").item(0).getTextContent());
        var athlete = athleteRepository.findById(id).orElse(null);

        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element responseElement = document.createElementNS(NAMESPACE_URI, "getAthleteResponse");
        document.appendChild(responseElement);

        if (athlete != null) {
            Element athleteElement = document.createElementNS(NAMESPACE_URI, "athlete");
            responseElement.appendChild(athleteElement);
            addChild(document, athleteElement, "id", String.valueOf(athlete.getId()));
            addChild(document, athleteElement, "nom", athlete.getNom());
            addChild(document, athleteElement, "prenom", athlete.getPrenom());
            addChild(document, athleteElement, "sexe", athlete.getSexe());
            addChild(document, athleteElement, "nationalite", athlete.getNationalite());
            addChild(document, athleteElement, "discipline", athlete.getDiscipline());
        }

        return responseElement;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllAthletesRequest")
    @ResponsePayload
    public Element getAllAthletes() throws Exception {
        List<sn.olympic.olympicmanagementsystem.entity.Athlete> athletes = athleteRepository.findAll();

        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element responseElement = document.createElementNS(NAMESPACE_URI, "getAllAthletesResponse");
        document.appendChild(responseElement);

        for (var athlete : athletes) {
            Element athleteElement = document.createElementNS(NAMESPACE_URI, "athlete");
            responseElement.appendChild(athleteElement);
            addChild(document, athleteElement, "id", String.valueOf(athlete.getId()));
            addChild(document, athleteElement, "nom", athlete.getNom());
            addChild(document, athleteElement, "prenom", athlete.getPrenom());
            addChild(document, athleteElement, "sexe", athlete.getSexe());
            addChild(document, athleteElement, "nationalite", athlete.getNationalite());
            addChild(document, athleteElement, "discipline", athlete.getDiscipline());
        }

        return responseElement;
    }

    private void addChild(Document document, Element parent, String name, String value) {
        Element child = document.createElementNS(NAMESPACE_URI, name);
        child.setTextContent(value != null ? value : "");
        parent.appendChild(child);
    }
}