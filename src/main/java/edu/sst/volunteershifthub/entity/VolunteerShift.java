package edu.sst.volunteershifthub.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class VolunteerShift {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @ElementCollection
    private Set<String> causeTags = new HashSet<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id", nullable = false)
    private OrganizerProfile owner;

    public VolunteerShift() {}

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Set<String> getCauseTags() { return causeTags; }
    public void setCauseTags(Set<String> causeTags) { this.causeTags = causeTags; }
    public OrganizerProfile getOwner() { return owner; }
    public void setOwner(OrganizerProfile owner) { this.owner = owner; }
}
