package edu.sst.volunteershifthub.dto;

import java.util.Set;

public class OrganizerProfilePatchRequest {

    private String organizationName;
    private String email;
    private String mission;
    private Set<String> causes;

    private boolean organizationNameSet;
    private boolean emailSet;
    private boolean missionSet;
    private boolean causesSet;

    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String v) {
        organizationName = v;
        organizationNameSet = true;
    }

    public String getEmail() { return email; }
    public void setEmail(String v) {
        email = v;
        emailSet = true;
    }

    public String getMission() { return mission; }
    public void setMission(String v) {
        mission = v;
        missionSet = true;
    }

    public Set<String> getCauses() { return causes; }
    public void setCauses(Set<String> v) {
        causes = v;
        causesSet = true;
    }

    public boolean isOrganizationNameSet() { return organizationNameSet; }
    public boolean isEmailSet() { return emailSet; }
    public boolean isMissionSet() { return missionSet; }
    public boolean isCausesSet() { return causesSet; }
}