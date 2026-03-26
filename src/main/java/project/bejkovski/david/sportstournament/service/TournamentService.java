package project.bejkovski.david.sportstournament.service;

import project.bejkovski.david.sportstournament.dto.StandingDto;
import project.bejkovski.david.sportstournament.dto.TournamentDto;
import project.bejkovski.david.sportstournament.model.Tournament;

import java.util.List;

public interface TournamentService {
    List<Tournament> findAll();
    Tournament findById(Long id);
    Tournament save(Tournament tournament);
    void deleteById(Long id);
    Tournament saveFromDto(TournamentDto tournamentDto);
    Tournament update(Long id, TournamentDto tournamentDto);
    List<StandingDto> getStandings(Long tournamentId);

}
