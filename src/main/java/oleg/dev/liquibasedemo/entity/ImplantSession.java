package oleg.dev.liquibasedemo.entity;

import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name="implant_session")
public class ImplantSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Civilian civilian;
    @ManyToOne(fetch = FetchType.LAZY)
    private Cyberware cyberware;

    @Column(name = "installed_at", columnDefinition = "DATE")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate installedAt;

    @Column(name = "installed_by")
    private String installedBy;
}
