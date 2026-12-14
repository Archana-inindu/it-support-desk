package lk.iit.itsupportdesk.model;

public class Note {

    private Long id;
    private Long requestId;
    private String message;

    // stores notes related to a support request


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRequestId() {
        return requestId;
    }

    public void setRequestId(Long requestId) {
        this.requestId = requestId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Note(Long id, Long requestId, String message) {
        this.id = id;
        this.requestId = requestId;
        this.message = message;


    }
}
