package project.bejkovski.david.sportstournament.service.implementation;

import org.springframework.stereotype.Service;
import project.bejkovski.david.sportstournament.dto.MatchDto;
import project.bejkovski.david.sportstournament.dto.MatchResultDto;
import project.bejkovski.david.sportstournament.exception.ResourceNotFoundException;
import project.bejkovski.david.sportstournament.model.Match;
import project.bejkovski.david.sportstournament.model.Team;
import project.bejkovski.david.sportstournament.model.Tournament;
import project.bejkovski.david.sportstournament.repositories.MatchRepository;
import project.bejkovski.david.sportstournament.repositories.TeamRepository;
import project.bejkovski.david.sportstournament.repositories.TournamentRepository;
import project.bejkovski.david.sportstournament.service.MatchService;


import java.util.List;

@Service
public class MatchServiceImpl implements MatchService {
    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final TournamentRepository tournamentRepository;

    public MatchServiceImpl(MatchRepository matchRepository, TeamRepository teamRepository, TournamentRepository tournamentRepository) {
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
        this.tournamentRepository = tournamentRepository;
    }

    @Override
    public List<Match> findAll() {
        return matchRepository.findAll();
    }

    @Override
    public Match findById(Long id) {
        return matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found with id " + id));
    }

    @Override
    public List<Match> findByTournamentId(Long tournamentId) {
        return matchRepository.findByTournamentId(tournamentId);
    }

    @Override
    public List<Match> findByTeamId(Long teamId) {
        return matchRepository.findByHomeTeamIdOrAwayTeamId(teamId, teamId);
    }

    @Override
    public Match save(Match match) {
        return matchRepository.save(match);
    }

    @Override
    public Match saveFromDto(MatchDto matchDto) {
        Team homeTeam = teamRepository.
                findById(matchDto.getHomeTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("Home team not found with id " + matchDto.getHomeTeamId()));
        Team awayTeam = teamRepository.findById(matchDto.getAwayTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("Away team not found with id " + matchDto.getAwayTeamId()));
        Tournament tournament = tournamentRepository.findById(matchDto.getTournamentId())
                .orElseThrow(() -> new ResourceNotFoundException("Tournament not found with id " + matchDto.getTournamentId()));

        Match match = new Match();
        match.setHomeTeam(homeTeam);
        match.setAwayTeam(awayTeam);
        match.setHomeScore(matchDto.getHomeScore());
        match.setAwayScore(matchDto.getAwayScore());
        match.setMatchDate(matchDto.getMatchDate());
        match.setTournament(tournament);


        return matchRepository.save(match);
    }

    @Override
    public Match updateResult(Long id, MatchResultDto matchResultDto) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found with id " + id));

        match.setHomeScore(matchResultDto.getHomeScore());
        match.setAwayScore(matchResultDto.getAwayScore());

        return matchRepository.save(match);
    }

    @Override
    public void deleteById(Long id) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match not found with id " + id));

        matchRepository.delete(match);
    }
}
