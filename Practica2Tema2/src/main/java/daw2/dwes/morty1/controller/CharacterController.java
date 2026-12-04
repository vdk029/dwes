package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import daw2.dwes.morty1.model.Character;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/characters")
public class CharacterController {


    public CharacterController() {


        defaultLocation.setId(1L);
        defaultLocation.setName("Earth(Cambiar Location)");

        Character rick=new Character();
        rick.setId(nextId++);
        rick.setName("Rick Sanchez");
        rick.setStatus("Alive");
        rick.setSpecies("Human");
        rick.setLocation(defaultLocation);
        characters.add(rick);

    }
    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", characters);
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Character found = characters.stream()
                .filter(c -> id.equals(c.getId()))
                .findFirst()
                .orElse(null);
        model.addAttribute("character", found);
        return "characters/detail";
    }


    @GetMapping("/delete/{id}")
    public String deleteCharacter(@PathVariable Long id) {
        characters.removeIf(c -> id.equals(c.getId()));
        return "redirect:/characters";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("character", new Character());
        return "characters/form";
    }
    @PostMapping("/create")
    public String createCharacter(@ModelAttribute Character character) {
        character.setId(nextId++);
        character.setLocation(defaultLocation);
        characters.add(character);
        return "redirect:/characters";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Character found = characters.stream()
                .filter(c -> id.equals(c.getId()))
                .findFirst()
                .orElse(null);
        model.addAttribute("character", found);
        return "characters/form";
    }

    @PostMapping("/edit/{id}")
    public String updateCharacter(@PathVariable Long id, @ModelAttribute Character updated) {
        for (Character c : characters) {
            if (id.equals(c.getId())) {
                c.setName(updated.getName());
                c.setStatus(updated.getStatus());
                c.setSpecies(updated.getSpecies());
                break;
            }
        }
        return "redirect:/characters";
    }

    //lista de la no BD
    private final List<Character> characters=new ArrayList<>();
    private long nextId=1L;
    private final Location defaultLocation = new Location();

}

