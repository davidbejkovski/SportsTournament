package project.bejkovski.david.sportstournament.controller;

import org.springframework.web.bind.annotation.*;
import project.bejkovski.david.sportstournament.dto.MatchDto;
import project.bejkovski.david.sportstournament.dto.MatchResultDto;
import project.bejkovski.david.sportstournament.model.Match;
import project.bejkovski.david.sportstournament.service.MatchService;

import java.util.List;

@RestController
@RequestMapping("/matches")
public class MatchController {
    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public List<Match> findAll() {
        return matchService.findAll();
    }

    @GetMapping("/{id}")
    public Match findById(@PathVariable Long id) {
        return matchService.findById(id);
    }

    @GetMapping("/tournament/{tournamentId}")
    public List<Match> findByTournamentId(@PathVariable Long tournamentId) {
        return matchService.findByTournamentId(tournamentId);
    }

    @GetMapping("/team/{teamId}")
    public List<Match> findByTeamId(@PathVariable Long teamId) {
        return matchService.findByTeamId(teamId);
    }

    @PostMapping
    public Match save(@RequestBody MatchDto matchDto) {
        return matchService.saveFromDto(matchDto);
    }
    @PutMapping("/{id}/result")
    public Match updateResult(@PathVariable Long id, @RequestBody MatchResultDto matchResultDto) {
        return matchService.updateResult(id, matchResultDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        matchService.deleteById(id);
    }

}
