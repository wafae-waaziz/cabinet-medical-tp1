package ma.fsr.tp1.cabinetMedical.service;

import ma.fsr.tp1.cabinetMedical.model.Medecin;
import ma.fsr.tp1.cabinetMedical.model.Patient;
import ma.fsr.tp1.cabinetMedical.model.RendezVous;
import ma.fsr.tp1.cabinetMedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetMedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetMedical.repository.RendezVousRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RendezVousService {

    private final RendezVousRepository rendezVousRepository;
    private final PatientRepository patientRepository;
    private final MedecinRepository medecinRepository;

    public RendezVousService(RendezVousRepository rendezVousRepository,
                             PatientRepository patientRepository,
                             MedecinRepository medecinRepository) {
        this.rendezVousRepository = rendezVousRepository;
        this.patientRepository = patientRepository;
        this.medecinRepository = medecinRepository;
    }

    public RendezVous create(Long patientId, Long medecinId, LocalDateTime dateRdv, String statut) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found: " + patientId));

        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new RuntimeException("Medecin not found: " + medecinId));

        RendezVous rdv = new RendezVous(dateRdv, statut, patient, medecin);
        return rendezVousRepository.save(rdv);
    }

    public List<RendezVous> getAll() {
        return rendezVousRepository.findAll();
    }
}
