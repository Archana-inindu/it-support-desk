package lk.iit.itsupportdesk.model;

public class ServiceRequest extends SupportRequest {

    public ServiceRequest(Long id, String title, String description, String status, String requiredSkill) {
        super(id, title, description, status, requiredSkill);
    }

    @Override
    public String getRequestType() {
        return "SERVICE_REQUEST";
    }
}
