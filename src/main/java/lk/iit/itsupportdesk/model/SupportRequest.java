package lk.iit.itsupportdesk.model;
// common details for all support requests

public abstract class SupportRequest {
    private Long id;
    private String title;
    private String description;
    private String status;
    // used to find an agent with the right skill
    private String requiredSkill;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRequiredSkill() {
        return requiredSkill;
    }

    public void setRequiredSkill(String requiredSkill) {
        this.requiredSkill = requiredSkill;
    }

    public SupportRequest(Long id, String title, String description, String status, String requiredSkill) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.requiredSkill = requiredSkill;
    }
    // each request has its own type
    public abstract String getRequestType();

}
