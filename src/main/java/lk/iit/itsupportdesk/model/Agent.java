package lk.iit.itsupportdesk.model;

public class Agent {

    private Long id;
    private String name;
    private String skill;
    private boolean available;
    // stores agent details and availability

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Agent(Long id, String name, String skill, boolean available) {
        this.id = id;
        this.name = name;
        this.skill = skill;
        this.available = available;


    }
}
