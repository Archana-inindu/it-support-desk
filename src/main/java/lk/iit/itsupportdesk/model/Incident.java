package lk.iit.itsupportdesk.model;

public class Incident extends SupportRequest{
    public Incident(Long id, String title, String description, String status, String requiredSkill) {
        super(id, title, description, status, requiredSkill);
    }

    @Override
    public String getRequestType() {
        return "INCIDENT";
    }
}
