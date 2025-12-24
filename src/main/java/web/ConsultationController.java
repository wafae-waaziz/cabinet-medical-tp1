package ma.fsr.tp1.cabinetMedical.web;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.service.ConsultationService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationController {

    private final ConsultationService consultationService;

    public ConsultationController(ConsultationService consultationService) {
        this.consultationService = consultationService;
    }

    static class ConsultationRequest {
        public Long rendezVousId;
        public String dateConsultation; // "2025-12-24T20:00:00"
        public String rapport;
    }

    @PostMapping
    public Consultation create(@RequestBody ConsultationRequest req) {
        return consultationService.create(
                req.rendezVousId,
                LocalDateTime.parse(req.dateConsultation),
                req.rapport
        );
    }

    @GetMapping
    public List<Consultation> getAll() {
        return consultationService.getAll();
    }
}
