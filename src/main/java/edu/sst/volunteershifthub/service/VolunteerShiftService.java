package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.*;
import edu.sst.volunteershifthub.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class VolunteerShiftService {
    private final VolunteerShiftRepository shiftRepository;
    private final OrganizerProfileRepository profileRepository;

    public VolunteerShiftService(
            VolunteerShiftRepository shiftRepository,
            OrganizerProfileRepository profileRepository) {
        this.shiftRepository = shiftRepository;
        this.profileRepository = profileRepository;
    }

    public VolunteerShiftResponse create(VolunteerShiftCreateRequest request) {
        OrganizerProfile owner = getOwner(request.ownerId());

        VolunteerShift shift = new VolunteerShift();
        shift.setTitle(request.title());
        shift.setDescription(request.description());
        shift.setCauseTags(new HashSet<>(request.causeTags()));
        shift.setOwner(owner);

        return convert(shiftRepository.save(shift));
    }

    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> findAll() {
        return shiftRepository.findAll().stream().map(this::convert).toList();
    }

    @Transactional(readOnly = true)
    public VolunteerShiftResponse findById(Long id) {
        return convert(getShift(id));
    }

    public VolunteerShiftResponse replace(Long id, VolunteerShiftReplaceRequest request) {
        VolunteerShift shift = getShift(id);
        OrganizerProfile owner = getOwner(request.ownerId());

        shift.setTitle(request.title());
        shift.setDescription(request.description());
        shift.setCauseTags(new HashSet<>(request.causeTags()));
        shift.setOwner(owner);

        return convert(shiftRepository.save(shift));
    }

    public VolunteerShiftResponse patch(Long id, VolunteerShiftPatchRequest request) {
        VolunteerShift shift = getShift(id);

        if (request.isTitleSet()) {
            checkText(request.getTitle(), "Title");
            shift.setTitle(request.getTitle());
        }

        if (request.isDescriptionSet()) {
            checkText(request.getDescription(), "Description");
            shift.setDescription(request.getDescription());
        }

        if (request.isCauseTagsSet()) {
            checkTags(request.getCauseTags());
            shift.setCauseTags(new HashSet<>(request.getCauseTags()));
        }

        if (request.isOwnerIdSet()) {
            if (request.getOwnerId() == null || request.getOwnerId() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid owner ID");
            }
            shift.setOwner(getOwner(request.getOwnerId()));
        }

        return convert(shiftRepository.save(shift));
    }

    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> searchByTag(String tag) {
        checkText(tag, "Tag");
        return shiftRepository.findDistinctByTag(tag.trim()).stream()
                .map(this::convert).toList();
    }

    @Transactional(readOnly = true)
    public List<VolunteerShiftResponse> findByOwnerId(Long ownerId) {
        getOwner(ownerId);
        return shiftRepository.findByOwner_Id(ownerId).stream()
                .map(this::convert).toList();
    }

    private VolunteerShift getShift(Long id) {
        return shiftRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Volunteer shift not found"));
    }

    private OrganizerProfile getOwner(Long ownerId) {
        return profileRepository.findById(ownerId).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizer profile not found"));
    }

    private void checkText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " cannot be blank");
        }
    }

    private void checkTags(Set<String> tags) {
        if (tags == null || tags.isEmpty() ||
                tags.stream().anyMatch(t -> t == null || t.isBlank())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cause tags must not be empty or blank");
        }
    }

    private VolunteerShiftResponse convert(VolunteerShift shift) {
        return new VolunteerShiftResponse(
                shift.getId(),
                shift.getTitle(),
                shift.getDescription(),
                new HashSet<>(shift.getCauseTags()),
                shift.getOwner().getId()
        );
    }
}
