package prj.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import prj.dto.NoteDto;
import prj.model.Note;
import prj.model.User;
import prj.repository.NoteRepository;
import prj.repository.UserRepository;
import prj.security.CustomerUserDetails;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/notes")
public class NoteController {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteController(NoteRepository noteRepository, UserRepository userRepository) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String myNotes(Authentication authentication, Model model) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        User user = getCurrentUser(authentication);
        List<NoteDto> notes = noteRepository.findByAuthor(user)
                .stream()
                .map(NoteDto::new)
                .collect(Collectors.toList());

        model.addAttribute("notes", notes);
        return "notes";
    }

    @GetMapping("/public")
    public String publicNotes(Model model) {
        List<NoteDto> notes = noteRepository.findByIsPublicTrue()
                .stream()
                .map(NoteDto::new)
                .collect(Collectors.toList());

        model.addAttribute("notes", notes);
        return "public_notes";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("note", new Note());
        return "note_form";
    }

    @PostMapping("/create")
    public String createNote(@ModelAttribute Note note, Authentication authentication,
                             RedirectAttributes redirectAttributes) {
        note.setAuthor(getCurrentUser(authentication));
        noteRepository.save(note);
        redirectAttributes.addFlashAttribute("success", "Note created successfully");
        return "redirect:/notes";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable("id") Long id, Authentication authentication, Model model) {
        Note note = findAndValidateOwnership(id, authentication);
        if (note == null) {
            return "redirect:/notes";
        }
        model.addAttribute("note", note);
        return "note_form";
    }

    @PostMapping("/{id}/edit")
    public String updateNote(@PathVariable("id") Long id, @ModelAttribute Note updatedNote,
                             Authentication authentication, RedirectAttributes redirectAttributes) {
        Note existingNote = findAndValidateOwnership(id, authentication);
        if (existingNote == null) {
            return "redirect:/notes";
        }

        existingNote.setTitle(updatedNote.getTitle());
        existingNote.setContent(updatedNote.getContent());
        existingNote.setPublic(updatedNote.isPublic());
        noteRepository.save(existingNote);

        redirectAttributes.addFlashAttribute("success", "Note updated successfully");
        return "redirect:/notes";
    }

    @PostMapping("/{id}/delete")
    public String deleteNote(@PathVariable("id") Long id, Authentication authentication,
                             RedirectAttributes redirectAttributes) {
        Note note = findAndValidateOwnership(id, authentication);
        if (note == null) {
            return "redirect:/notes";
        }

        noteRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("success", "Note deleted successfully");
        return "redirect:/notes";
    }

    private User getCurrentUser(Authentication authentication) {
        CustomerUserDetails userDetails = (CustomerUserDetails) authentication.getPrincipal();
        return userRepository.findByName(userDetails.getUsername());
    }

    private Note findAndValidateOwnership(Long id, Authentication authentication) {
        Note note = noteRepository.findById(id).orElse(null);
        if (note == null) return null;

        User currentUser = getCurrentUser(authentication);
        return note.getAuthor().getId().equals(currentUser.getId()) ? note : null;
    }
}