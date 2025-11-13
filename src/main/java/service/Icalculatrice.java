package service;

import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

@WebService
public interface Icalculatrice {
    @WebMethod
    int somme(@WebParam(name = "a") int a, @WebParam(name = "b") int b);

    @WebMethod
    int soustraction(@WebParam(name = "a") int a, @WebParam(name = "b") int b);

    @WebMethod
    int multiplication(@WebParam(name = "a") int a, @WebParam(name = "b") int b);

    @WebMethod
    double division(@WebParam(name = "a") int a, @WebParam(name = "b") int b);
}
