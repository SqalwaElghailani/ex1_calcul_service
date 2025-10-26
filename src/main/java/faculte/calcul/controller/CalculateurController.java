package faculte.calcul.controller;

import faculte.calcul.service.CalculService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/calcul")
public class CalculateurController {
    private  CalculService calculService;

    public CalculateurController(CalculService calculService) {
        this.calculService = calculService;
    }
    @GetMapping("/somme")
    public String calculerSomme(
    @RequestParam Double a,
    @RequestParam Double b) {

        Double resultat = calculService.calculerSomme(a,b);
        return String.format("La somme de %.2f et %.2f est : %.2f", a, b, resultat);
    }
}
