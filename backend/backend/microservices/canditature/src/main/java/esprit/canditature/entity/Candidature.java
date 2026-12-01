package esprit.canditature.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

public class Candidature {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=1000)
    private String motivation;
    @Column
    private LocalDate applicationDate;
    @Column(name="candidate_id", nullable=false)
    private Long candidateId;
    @Column(name="job_id", nullable=false)
    private Long jobId;



}
