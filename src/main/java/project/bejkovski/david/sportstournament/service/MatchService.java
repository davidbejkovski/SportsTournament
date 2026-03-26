package project.bejkovski.david.sportstournament.service;
import org.springframework.stereotype.Service;
import project.bejkovski.david.sportstournament.dto.MatchDto;
import project.bejkovski.david.sportstournament.dto.MatchResultDto;
import project.bejkovski.david.sportstournament.model.Match;

import java.util.List;


public interface MatchService {

    List<Match> findAll();
    Match findById(Long id);
    List<Match> findByTournamentId(Long tournamentId);
    List<Match> findByTeamId(Long teamId);
    Match save(Match match);
    Match saveFromDto (MatchDto matchDto);
    Match updateResult(Long id, MatchResultDto matchResultDto);
    void deleteById(Long id);
}
