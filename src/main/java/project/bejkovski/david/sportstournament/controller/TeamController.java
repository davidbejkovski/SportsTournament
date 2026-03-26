package project.bejkovski.david.sportstournament.controller;

import org.springframework.web.bind.annotation.*;
import project.bejkovski.david.sportstournament.dto.TeamDto;
import project.bejkovski.david.sportstournament.model.Team;
import project.bejkovski.david.sportstournament.service.TeamService;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    private final TeamService teamService;

    public TeamController(TeamService teamService) {
        this.teamService = teamService;
    }

    @GetMapping
    public List<Team> findAll() {
        return teamService.findAll();
    }

    @GetMapping("/{id}")
    public Team findById(@PathVariable Long id) {
        return teamService.findById(id);
    }

    @GetMapping("/tournament/{tournamentId}")
    public List<Team> findByTournamentId(@PathVariable Long tournamentId) {
        return teamService.findByTournamentId(tournamentId);
    }

    @PostMapping
    public Team save(@RequestBody TeamDto teamDto) {
        return teamService.saveFromDto(teamDto);
    }
    @PutMapping("/{id}")
    public Team update(@PathVariable Long id, @RequestBody TeamDto teamDto) {
        return teamService.update(id, teamDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        teamService.deleteById(id);
    }
}
