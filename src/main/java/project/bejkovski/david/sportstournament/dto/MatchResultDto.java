package project.bejkovski.david.sportstournament.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchResultDto {
    private int homeScore;
    private int awayScore;
}