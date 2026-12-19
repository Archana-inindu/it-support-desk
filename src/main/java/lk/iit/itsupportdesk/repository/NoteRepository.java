package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteRepository {
    Note save(Note note);

    Optional<Note> findById(Long id);

    List<Note> findAll();

    // One support request can have several notes.
    List<Note> findByRequestId(Long requestId);

    void deleteById(Long id);
}
