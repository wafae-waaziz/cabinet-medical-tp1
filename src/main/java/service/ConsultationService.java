package ma.fsr.tp1.cabinetMedical.service;

import ma.fsr.tp1.cabinetMedical.model.Consultation;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ConsultationService {

    private final ConsultationRepository consultationRepository;
    private final RendezVousRepository rendezVousRepository;

    public ConsultationService(ConsultationRepository consultationRepository,
                               RendezVousRepository rendezVousRepository) {
        this.consultationRepository = consultationRepository;
        this.rendezVousRepository = rendezVousRepository;
    }

    public Consultation create(Long rendezVousId, LocalDateTime dateConsultation, String rapport) {
        RendezVous rdv = rendezVousRepository.findById(rendezVousId)
                .orElseThrow(() -> new RuntimeException("RendezVous not found: " + rendezVousId));

        Consultation c = new Consultation(dateConsultation, rapport, rdv);
        return consultationRepository.save(c);
    }

    public List<Consultation> getAll() {
        return consultationRepository.findAll();
    }
}
