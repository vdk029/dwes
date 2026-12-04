package daw2.dwes.morty1.service;

import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }


    public List<Character> findAll() {
        return repository.findAll();
    }


    public Character findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    //Borrar personaje por su ID
    public void deleteCharacter(Long id) {
        repository.deleteById(id);
    }

    //Insert personaje + location
    public void save(Character character) {
        repository.save(character);
    }

    public List<Character> getCharactersTallerThan170() {
        return repository.findByHeightGreaterThan(1.70f);
    }
}
