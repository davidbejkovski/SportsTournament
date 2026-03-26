package project.bejkovski.david.sportstournament.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import project.bejkovski.david.sportstournament.model.SportType;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TournamentDto {
    private String name;
    private SportType sportType;
}