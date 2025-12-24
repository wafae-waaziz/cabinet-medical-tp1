package ma.fsr.tp1.cabinetMedical.web;

import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.service.RendezVousService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/rendezvous")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    public RendezVousController(RendezVousService rendezVousService) {
        this.rendezVousService = rendezVousService;
    }

    static class RendezVousRequest {
        public Long patientId;
        public Long medecinId;
        public String dateRdv; // "2025-12-24T19:30:00"
        public String statut;
    }

    @PostMapping
    public RendezVous create(@RequestBody RendezVousRequest req) {
        return rendezVousService.create(
                req.patientId,
                req.medecinId,
                LocalDateTime.parse(req.dateRdv),
                req.statut
        );
    }

    @GetMapping
    public List<RendezVous> getAll() {
        return rendezVousService.getAll();
    }
}
    