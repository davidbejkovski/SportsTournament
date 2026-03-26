package project.bejkovski.david.sportstournament.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.bejkovski.david.sportstournament.model.Team;

import java.util.List;

@Repository
public interface TeamRepository
        extends JpaRepository<Team, Long> {

    List<Team> findByTournamentId(Long tournamentId);
}