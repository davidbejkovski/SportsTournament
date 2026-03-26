package project.bejkovski.david.sportstournament.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Enumerated(EnumType.STRING)
     private SportType sportType; // FOOTBALL, BASKETBALL, HANDBALL

    @OneToMany(mappedBy = "tournament")
    @com.fasterxml.jackson.annotation.JsonIgnore//to not crash the JSON because of the infinite loop problem
    private List<Team> teams;

    @OneToMany(mappedBy = "tournament")
    @com.fasterxml.jackson.annotation.JsonIgnore//to not crash the JSON because of the infinite loop problem
    private List<Match> matches;
}
