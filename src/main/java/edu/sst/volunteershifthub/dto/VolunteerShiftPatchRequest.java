package edu.sst.volunteershifthub.dto;

import java.util.Set;

public class VolunteerShiftPatchRequest {

    private String title;
    private String description;
    private Set<String> causeTags;
    private Long ownerId;

    private boolean titleSet;
    private boolean descriptionSet;
    private boolean causeTagsSet;
    private boolean ownerIdSet;

    public String getTitle() { return title; }
    public void setTitle(String v) {
        title = v;
        titleSet = true;
    }

    public String getDescription() { return description; }
    public void setDescription(String v) {
        description = v;
        descriptionSet = true;
    }

    public Set<String> getCauseTags() { return causeTags; }
    public void setCauseTags(Set<String> v) {
        causeTags = v;
        causeTagsSet = true;
    }

    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long v) {
        ownerId = v;
        ownerIdSet = true;
    }

    public boolean isTitleSet() { return titleSet; }
    public boolean isDescriptionSet() { return descriptionSet; }
    public boolean isCauseTagsSet() { return causeTagsSet; }
    public boolean isOwnerIdSet() { return ownerIdSet; }
}