package project.bejkovski.david.sportstournament.service.implementation;

import org.springframework.stereotype.Service;
import project.bejkovski.david.sportstournament.dto.TeamDto;
import project.bejkovski.david.sportstournament.exception.ResourceNotFoundException;
import project.bejkovski.david.sportstournament.model.Team;
import project.bejkovski.david.sportstournament.model.Tournament;
import project.bejkovski.david.sportstournament.repositories.MatchRepository;
import project.bejkovski.david.sportstournament.repositories.TeamRepository;
import project.bejkovski.david.sportstournament.repositories.TournamentRepository;
import project.bejkovski.david.sportstournament.service.TeamService;

import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {
    private final TeamRepository teamRepository;
    private final TournamentRepository tournamentRepository;
    private final MatchRepository matchRepository;

    public TeamServiceImpl(TeamRepository teamRepository, TournamentRepository tournamentRepository, MatchRepository matchRepository) {
        this.teamRepository = teamRepository;
        this.tournamentRepository = tournamentRepository;
        this.matchRepository = matchRepository;
    }

    @Override
    public List<Team> findAll() {
        return teamRepository.findAll();
    }

    @Override
    public Team findById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id " + id));
    }

    @Override
    public List<Team> findByTournamentId(Long tournamentId) {
        return teamRepository.findByTournamentId(tournamentId);
    }

    @Override
    public Team save(Team team) {
        return teamRepository.save(team);
    }

    @Override
    public Team saveFromDto(TeamDto teamDto) {
        Tournament tournament = tournamentRepository.findById(teamDto.getTournamentId())
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + teamDto.getTournamentId()));

        Team team = new Team();
        team.setName(teamDto.getName());
        team.setTournament(tournament);

        return teamRepository.save(team);
    }

    @Override
    public Team update(Long id, TeamDto teamDto) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id " + id));

        Tournament tournament = tournamentRepository.findById(teamDto.getTournamentId())
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + teamDto.getTournamentId()));

        team.setName(teamDto.getName());
        team.setTournament(tournament);

        return teamRepository.save(team);
    }

    @Override
    public void deleteById(Long id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team not found with id " + id));

        boolean teamUsedInMatches = matchRepository.existsByHomeTeamIdOrAwayTeamId(id, id);

        if (teamUsedInMatches) {
            throw new RuntimeException("Cannot delete team with id " + id + " because it is used in matches");
        }

        teamRepository.delete(team);
    }

    }

