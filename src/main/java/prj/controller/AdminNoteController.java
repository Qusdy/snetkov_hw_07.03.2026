package prj.controller;

import org.springframework.web.bind.annotation.*;
import prj.dto.NoteDto;
import prj.repository.NoteRepository;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/admin/notes")
public class AdminNoteController {

    private final NoteRepository noteRepository;

    public AdminNoteController(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    @GetMapping
    public List<NoteDto> getAllNotes() {
        return noteRepository.findAll()
                .stream()
                .map(NoteDto::new)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable("id") Long id) {
        noteRepository.deleteById(id);
    }
}