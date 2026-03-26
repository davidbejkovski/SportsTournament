package project.bejkovski.david.sportstournament.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.bejkovski.david.sportstournament.model.Match;

import java.util.List;

@Repository
public interface MatchRepository
        extends JpaRepository<Match, Long> {

    List<Match> findByTournamentId(Long tournamentId);//it will help to find all matches in specific tournament

    List<Match> findByHomeTeamIdOrAwayTeamId(Long homeId, Long awayId);

    boolean existsByHomeTeamIdOrAwayTeamId(Long homeId, Long awayId);
}
