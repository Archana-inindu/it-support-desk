package lk.iit.itsupportdesk.model;

public class ChangeRequest extends SupportRequest {

    public ChangeRequest(Long id, String title, String description, String status, String requiredSkill) {
        super(id, title, description, status, requiredSkill);
    }

    @Override
    public String getRequestType() {
        return "CHANGE_REQUEST";
    }
}