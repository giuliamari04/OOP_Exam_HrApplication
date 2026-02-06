package model;

public class CandidateBuilder {

    private String name;
    private String surname;
    private String email;
    private JobLevel jobLevel;
    private JobPosition position;

    public CandidateBuilder name(String name) {
        this.name = name;
        return this;
    }

    public CandidateBuilder surname(String surname) {
        this.surname = surname;
        return this;
    }

    public CandidateBuilder email(String email) {
        this.email = email;
        return this;
    }

    public CandidateBuilder jobLevel(JobLevel jobLevel) {
        this.jobLevel = jobLevel;
        return this;
    }

    public CandidateBuilder position(JobPosition position) {
        this.position = position;
        return this;
    }

    public Candidate build() {
        Candidate c = new Candidate();
        c.setName(name);
        c.setSurname(surname);
        c.setEmail(email);
        c.setJobLevel(jobLevel);
        c.setPosition(position);
        c.setCurrentStatus(ApplicationStatus.APPLIED);
        c.setId();
        return c;
    }
}
