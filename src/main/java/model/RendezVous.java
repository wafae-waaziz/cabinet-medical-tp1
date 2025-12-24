package ma.fsr.tp1.cabinetMedical.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dateRdv;
    private String statut;

    @ManyToOne
    private Patient patient;

    @ManyToOne
    private Medecin medecin;

    public RendezVous() {}

    public RendezVous(LocalDateTime dateRdv, String statut, Patient patient, Medecin medecin) {
        this.dateRdv = dateRdv;
        this.statut = statut;
        this.patient = patient;
        this.medecin = medecin;
    }

    public Long getId() { return id; }

    public LocalDateTime getDateRdv() { return dateRdv; }
    public void setDateRdv(LocalDateTime dateRdv) { this.dateRdv = dateRdv; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }

    public Medecin getMedecin() { return medecin; }
    public void setMedecin(Medecin medecin) { this.medecin = medecin; }
}
