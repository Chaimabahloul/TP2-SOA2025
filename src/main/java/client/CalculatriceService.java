package client;

import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;

import jakarta.xml.ws.Service;
import jakarta.xml.ws.WebEndpoint;
import jakarta.xml.ws.WebServiceClient;
import jakarta.xml.ws.WebServiceException;
import jakarta.xml.ws.WebServiceFeature;
import service.Icalculatrice;

@WebServiceClient(
        name = "CalculatriceService",
        targetNamespace = "http://service/",
        wsdlLocation = "http://localhost:8081/calculatrice?wsdl"
)
public class CalculatriceService extends Service {

    private static final URL CALCULATRICESERVICE_WSDL_LOCATION;
    private static final WebServiceException CALCULATRICESERVICE_EXCEPTION;
    private static final QName CALCULATRICESERVICE_QNAME = new QName("http://service/", "CalculatriceService");

    static {
        URL url = null;
        WebServiceException e = null;
        try {
            url = new URL("http://localhost:8081/calculatrice?wsdl");
        } catch (MalformedURLException ex) {
            e = new WebServiceException(ex);
        }
        CALCULATRICESERVICE_WSDL_LOCATION = url;
        CALCULATRICESERVICE_EXCEPTION = e;
    }

    public CalculatriceService() {
        super(__getWsdlLocation(), CALCULATRICESERVICE_QNAME);
    }

    public CalculatriceService(WebServiceFeature... features) {
        super(__getWsdlLocation(), CALCULATRICESERVICE_QNAME, features);
    }

    public CalculatriceService(URL wsdlLocation) {
        super(wsdlLocation, CALCULATRICESERVICE_QNAME);
    }

    public CalculatriceService(URL wsdlLocation, WebServiceFeature... features) {
        super(wsdlLocation, CALCULATRICESERVICE_QNAME, features);
    }

    public CalculatriceService(URL wsdlLocation, QName serviceName) {
        super(wsdlLocation, serviceName);
    }

    public CalculatriceService(URL wsdlLocation, QName serviceName, WebServiceFeature... features) {
        super(wsdlLocation, serviceName, features);
    }

    @WebEndpoint(name = "CalculatricePort")
    public Icalculatrice getCalculatricePort() {
        return super.getPort(new QName("http://service/", "CalculatricePort"), Icalculatrice.class);
    }

    @WebEndpoint(name = "CalculatricePort")
    public Icalculatrice getCalculatricePort(WebServiceFeature... features) {
        return super.getPort(new QName("http://service/", "CalculatricePort"), Icalculatrice.class, features);
    }

    private static URL __getWsdlLocation() {
        if (CALCULATRICESERVICE_EXCEPTION != null) {
            throw CALCULATRICESERVICE_EXCEPTION;
        }
        return CALCULATRICESERVICE_WSDL_LOCATION;
    }
}
