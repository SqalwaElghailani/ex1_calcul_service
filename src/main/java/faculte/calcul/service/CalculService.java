package faculte.calcul.service;

import faculte.calcul.entities.Nombres;
import org.springframework.stereotype.Service;

@Service
public class CalculService {



    public Double calculerSomme(Double a, Double b) {
        return a + b;
    }
}
