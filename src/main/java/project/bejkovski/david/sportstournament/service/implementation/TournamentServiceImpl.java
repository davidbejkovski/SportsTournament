package project.bejkovski.david.sportstournament.service.implementation;

import org.springframework.stereotype.Service;
import project.bejkovski.david.sportstournament.dto.StandingDto;
import project.bejkovski.david.sportstournament.dto.TournamentDto;
import project.bejkovski.david.sportstournament.exception.ResourceNotFoundException;
import project.bejkovski.david.sportstournament.model.Tournament;
import project.bejkovski.david.sportstournament.repositories.MatchRepository;
import project.bejkovski.david.sportstournament.repositories.TeamRepository;
import project.bejkovski.david.sportstournament.repositories.TournamentRepository;
import project.bejkovski.david.sportstournament.service.TournamentService;
import project.bejkovski.david.sportstournament.model.Match;
import project.bejkovski.david.sportstournament.model.Team;
import project.bejkovski.david.sportstournament.model.Tournament;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
public class TournamentServiceImpl implements TournamentService {
    private final TournamentRepository tournamentRepository;
    private final TeamRepository teamRepository;
    private final MatchRepository matchRepository;

    public TournamentServiceImpl(TournamentRepository tournamentRepository, TeamRepository teamRepository, MatchRepository matchRepository) {
        this.tournamentRepository = tournamentRepository;
        this.teamRepository = teamRepository;
        this.matchRepository = matchRepository;
    }

    @Override
    public List<Tournament> findAll() {
        return tournamentRepository.findAll();
    }

    @Override
    public Tournament findById(Long id) {
        return tournamentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + id));
    }

    @Override
    public Tournament save(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }

    @Override
    public void deleteById(Long id) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + id));

        boolean hasTeams = !teamRepository.findByTournamentId(id).isEmpty();

        if (hasTeams) {
            throw new RuntimeException("Cannot delete tournament with id " + id + " because it has teams");
        }

        tournamentRepository.delete(tournament);
    }

    @Override
    public Tournament saveFromDto(TournamentDto tournamentDto) {
        Tournament tournament = new Tournament();
        tournament.setName(tournamentDto.getName());
        tournament.setSportType(tournamentDto.getSportType());
        return tournamentRepository.save(tournament);
    }

    @Override
    public Tournament update(Long id, TournamentDto tournamentDto) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + id));

        tournament.setName(tournamentDto.getName());
        tournament.setSportType(tournamentDto.getSportType());

        return tournamentRepository.save(tournament);
    }

    @Override
    public List<StandingDto> getStandings(Long tournamentId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + tournamentId));

        List<Team> teams = teamRepository.findByTournamentId(tournamentId);
        List<Match> matches = matchRepository.findByTournamentId(tournamentId);

        Map<Long, StandingDto> standingsMap = new HashMap<>();

        for (Team team : teams) {
            standingsMap.put(team.getId(), new StandingDto(
                    team.getId(),
                    team.getName(),
                    0, // played
                    0, // wins
                    0, // draws
                    0, // losses
                    0, // goalsFor
                    0, // goalsAgainst
                    0, // goalDifference
                    0  // points
            ));
        }

        for (Match match : matches) {
            StandingDto homeStanding = standingsMap.get(match.getHomeTeam().getId());
            StandingDto awayStanding = standingsMap.get(match.getAwayTeam().getId());

            if (homeStanding == null || awayStanding == null) {
                continue;
            }

            homeStanding.setPlayed(homeStanding.getPlayed() + 1);
            awayStanding.setPlayed(awayStanding.getPlayed() + 1);

            homeStanding.setGoalsFor(homeStanding.getGoalsFor() + match.getHomeScore());
            homeStanding.setGoalsAgainst(homeStanding.getGoalsAgainst() + match.getAwayScore());

            awayStanding.setGoalsFor(awayStanding.getGoalsFor() + match.getAwayScore());
            awayStanding.setGoalsAgainst(awayStanding.getGoalsAgainst() + match.getHomeScore());

            if (match.getHomeScore() > match.getAwayScore()) {
                homeStanding.setWins(homeStanding.getWins() + 1);
                homeStanding.setPoints(homeStanding.getPoints() + 3);

                awayStanding.setLosses(awayStanding.getLosses() + 1);
            } else if (match.getHomeScore() < match.getAwayScore()) {
                awayStanding.setWins(awayStanding.getWins() + 1);
                awayStanding.setPoints(awayStanding.getPoints() + 3);

                homeStanding.setLosses(homeStanding.getLosses() + 1);
            } else {
                homeStanding.setDraws(homeStanding.getDraws() + 1);
                awayStanding.setDraws(awayStanding.getDraws() + 1);

                homeStanding.setPoints(homeStanding.getPoints() + 1);
                awayStanding.setPoints(awayStanding.getPoints() + 1);
            }
        }

        List<StandingDto> standings = new ArrayList<>(standingsMap.values());

        for (StandingDto standing : standings) {
            standing.setGoalDifference(standing.getGoalsFor() - standing.getGoalsAgainst());
        }

        standings.sort(Comparator
                .comparingInt(StandingDto::getPoints).reversed()
                .thenComparingInt(StandingDto::getGoalDifference).reversed()
                .thenComparingInt(StandingDto::getGoalsFor).reversed()
                .thenComparing(StandingDto::getTeamName));

        return standings;
    }
}
