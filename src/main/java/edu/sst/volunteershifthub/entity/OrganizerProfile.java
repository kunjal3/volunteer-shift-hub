package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class OrganizerProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String organizationName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, length = 2000)
    private String mission;

    @ElementCollection
    private Set<String> causes = new HashSet<>();

    public OrganizerProfile() {}

    public Long getId() { return id; }
    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMission() { return mission; }
    public void setMission(String mission) { this.mission = mission; }
    public Set<String> getCauses() { return causes; }
    public void setCauses(Set<String> causes) { this.causes = causes; }
}
