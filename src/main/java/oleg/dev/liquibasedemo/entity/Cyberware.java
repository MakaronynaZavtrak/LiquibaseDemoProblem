package oleg.dev.liquibasedemo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="cyberware")
public class Cyberware {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String type;
    private String version;

    private String serialNumber;

    @OneToMany(mappedBy = "cyberware", fetch = FetchType.LAZY)
    private List<ImplantSession> sessions;
}
