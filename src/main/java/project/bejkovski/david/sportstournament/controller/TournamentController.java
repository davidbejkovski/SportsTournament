package project.bejkovski.david.sportstournament.controller;

import org.springframework.web.bind.annotation.*;
import project.bejkovski.david.sportstournament.dto.StandingDto;
import project.bejkovski.david.sportstournament.dto.TournamentDto;
import project.bejkovski.david.sportstournament.model.Tournament;
import project.bejkovski.david.sportstournament.service.TournamentService;

import java.util.List;

@RestController
@RequestMapping("/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;


    public TournamentController(TournamentService tournamentService) {
        this.tournamentService = tournamentService;
    }

    @GetMapping
    public List<Tournament> findAll() {
        return tournamentService.findAll();
    }

    @GetMapping("/{id}")
    public Tournament findById(@PathVariable Long id) {
        return tournamentService.findById(id);
    }

    @PostMapping
    public Tournament save(@RequestBody TournamentDto tournamentDto) {
        return tournamentService.saveFromDto(tournamentDto);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tournamentService.deleteById(id);
    }

    @PutMapping("/{id}")
    public Tournament update(@PathVariable Long id, @RequestBody TournamentDto tournamentDto) {
        return tournamentService.update(id, tournamentDto);
    }
    @GetMapping("/{id}/standings")
    public List<StandingDto> getStandings(@PathVariable Long id) {
        return tournamentService.getStandings(id);
    }

}
