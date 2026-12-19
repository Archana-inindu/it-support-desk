package lk.iit.itsupportdesk.repository;

import lk.iit.itsupportdesk.model.SupportRequest;

import java.util.List;
import java.util.Optional;

public interface SupportRequestRepository {
    // A new request can start without an ID.
    SupportRequest save(SupportRequest request);

    Optional<SupportRequest> findById(Long id);

    List<SupportRequest> findAll();

    void deleteById(Long id);
}
