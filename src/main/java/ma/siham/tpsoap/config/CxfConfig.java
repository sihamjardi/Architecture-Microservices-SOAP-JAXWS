package ma.siham.tpsoap.config;
import ma.siham.tpsoap.ws.CompteServiceSoap;
import lombok.AllArgsConstructor;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class CxfConfig {

    private CompteServiceSoap compteServiceSoap;
    private Bus bus;

    @Bean
    public EndpointImpl endpoint() {
        // Publie le service SOAP à l'URL /soap
        EndpointImpl endpoint = new EndpointImpl(bus, compteServiceSoap);
        endpoint.publish("/compte");
        return endpoint;
    }
}
