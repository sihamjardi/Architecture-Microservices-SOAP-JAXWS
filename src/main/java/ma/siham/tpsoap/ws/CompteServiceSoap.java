package ma.siham.tpsoap.ws;
import ma.siham.tpsoap.entities.CompteBancaire;
import ma.siham.tpsoap.entities.TypeCompte;
import ma.siham.tpsoap.repositories.CompteRepository;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.List;

@Component
@WebService
public class CompteServiceSoap {

    @Autowired
    private CompteRepository compteRepository;

    @WebMethod
    public List<CompteBancaire> listerComptes() {
        return compteRepository.findAll();
    }

    @WebMethod
    public CompteBancaire getCompte(@WebParam(name = "id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @WebMethod
    public CompteBancaire creerCompte(@WebParam(name = "solde") double solde,
                                      @WebParam(name = "type") TypeCompte type) {
        CompteBancaire compte = new CompteBancaire(null, solde, new Date(), type);
        return compteRepository.save(compte);
    }

    @WebMethod
    public boolean supprimerCompte(@WebParam(name = "id") Long id) {
        if (compteRepository.existsById(id)) {
            compteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
