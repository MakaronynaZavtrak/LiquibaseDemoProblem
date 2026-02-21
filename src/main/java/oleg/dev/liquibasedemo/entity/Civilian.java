package oleg.dev.liquibasedemo.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;
@Data
@Entity
@Table(name="civilian")
public class Civilian {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String legalName;
    private String nationalId;

    @Column(name="birth_date", columnDefinition = "DATE")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

    @Column(name = "criminal_record")
    private boolean criminalRecord;

    @Column(name="under_surveillance")
    private boolean underSurveillance;

    @OneToMany(mappedBy = "civilian")
    private List<ImplantSession> implants;
}
