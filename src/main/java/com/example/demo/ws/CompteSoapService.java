package com.example.demo.ws;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.Date;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
@WebService(serviceName = "BanqueWS")
public class CompteSoapService {
    private final CompteRepository comptes;

    public CompteSoapService(CompteRepository comptes) {
        this.comptes = comptes;
    }

    @WebMethod
    public List<Compte> getComptes() {
        return comptes.findAll(Sort.by("id"));
    }

    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return id == null ? null : comptes.findById(id).orElse(null);
    }

    @WebMethod
    public Compte createCompte(@WebParam(name = "solde") double solde,
                               @WebParam(name = "type") TypeCompte type) {
        if (!Double.isFinite(solde)) {
            throw new IllegalArgumentException("Le solde doit être un nombre fini.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type de compte est obligatoire.");
        }
        return comptes.save(new Compte(solde, new Date(), type));
    }

    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        return id != null && comptes.supprimerParId(id) != 0;
    }
}
