package prj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import prj.model.Note;
import prj.model.User;
import java.util.List;

public interface NoteRepository extends JpaRepository<Note, Long> {
    List<Note> findByAuthor(User author);

    @Query("SELECT n FROM Note n WHERE n.isPublic = true")
    List<Note> findByIsPublicTrue();

//    @Query("SELECT n FROM Note n WHERE n.isPublic = true OR n.author = :user")
//    List<Note> findAccessibleNotes(@Param("user") User user);
}