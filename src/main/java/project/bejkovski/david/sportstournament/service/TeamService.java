package project.bejkovski.david.sportstournament.service;

import project.bejkovski.david.sportstournament.dto.TeamDto;
import project.bejkovski.david.sportstournament.model.Team;

import java.util.List;

public interface TeamService {
    List<Team> findAll();
    Team findById(Long id);
    List<Team> findByTournamentId(Long tournamentId);
    Team save(Team team);
    Team saveFromDto(TeamDto teamDto);
    Team update(Long id, TeamDto teamDto);
    void deleteById(Long id);


}
