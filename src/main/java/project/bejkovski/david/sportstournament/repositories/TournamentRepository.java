package project.bejkovski.david.sportstournament.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.bejkovski.david.sportstournament.model.Tournament;

@Repository
public interface TournamentRepository
        extends JpaRepository<Tournament, Long> {
}