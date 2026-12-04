package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.service.EpisodeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/episodes")
public class EpisodeController {
    private final EpisodeService service;

    public EpisodeController(EpisodeService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("episodes", service.findAll());
        return "episodes/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("episode", service.findById(id));
        return "episodes/detail";
    }

    //PRactica 4 cracion episodios
    @GetMapping("/create")
    public String createEpisode(Model model) {
        daw2.dwes.morty1.model.Episode ep = new daw2.dwes.morty1.model.Episode();
        ep.setName("Episodio Piloto C-137");
        
        service.save(ep);

        model.addAttribute("episodes", service.findAll());
        return "episodes/list";
    }
}