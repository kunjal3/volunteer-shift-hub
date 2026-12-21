package edu.sst.volunteershifthub.service;

import edu.sst.volunteershifthub.dto.*;
import edu.sst.volunteershifthub.entity.OrganizerProfile;
import edu.sst.volunteershifthub.repository.OrganizerProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class OrganizerProfileService {
    private final OrganizerProfileRepository repository;

    public OrganizerProfileService(OrganizerProfileRepository repository) {
        this.repository = repository;
    }

    public OrganizerProfileResponse create(OrganizerProfileCreateRequest request) {
        checkEmailAvailable(request.email(), null);

        OrganizerProfile profile = new OrganizerProfile();
        profile.setOrganizationName(request.organizationName());
        profile.setEmail(request.email());
        profile.setMission(request.mission());
        profile.setCauses(new HashSet<>(request.causes()));

        return convert(repository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<OrganizerProfileResponse> findAll() {
        return repository.findAll().stream().map(this::convert).toList();
    }

    @Transactional(readOnly = true)
    public OrganizerProfileResponse findById(Long id) {
        return convert(getProfile(id));
    }

    public OrganizerProfileResponse replace(Long id, OrganizerProfileReplaceRequest request) {
        OrganizerProfile profile = getProfile(id);
        checkEmailAvailable(request.email(), id);

        profile.setOrganizationName(request.organizationName());
        profile.setEmail(request.email());
        profile.setMission(request.mission());
        profile.setCauses(new HashSet<>(request.causes()));

        return convert(repository.save(profile));
    }

    public OrganizerProfileResponse patch(Long id, OrganizerProfilePatchRequest request) {
        OrganizerProfile profile = getProfile(id);

        if (request.isOrganizationNameSet()) {
            checkText(request.getOrganizationName(), "Organization name");
            profile.setOrganizationName(request.getOrganizationName());
        }

        if (request.isEmailSet()) {
            checkText(request.getEmail(), "Email");
            if (!request.getEmail().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid email");
            }
            checkEmailAvailable(request.getEmail(), id);
            profile.setEmail(request.getEmail());
        }

        if (request.isMissionSet()) {
            checkText(request.getMission(), "Mission");
            profile.setMission(request.getMission());
        }

        if (request.isCausesSet()) {
            checkCauses(request.getCauses());
            profile.setCauses(new HashSet<>(request.getCauses()));
        }

        return convert(repository.save(profile));
    }

    @Transactional(readOnly = true)
    public List<OrganizerProfileResponse> searchByTag(String tag) {
        checkText(tag, "Tag");
        return repository.findDistinctByTag(tag.trim()).stream()
                .map(this::convert).toList();
    }

    private OrganizerProfile getProfile(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Organizer profile not found"));
    }

    private void checkEmailAvailable(String email, Long currentId) {
        repository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getId().equals(currentId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
            }
        });
    }

    private void checkText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, field + " cannot be blank");
        }
    }

    private void checkCauses(Set<String> causes) {
        if (causes == null || causes.isEmpty() ||
                causes.stream().anyMatch(c -> c == null || c.isBlank())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Causes must not be empty or blank");
        }
    }

    private OrganizerProfileResponse convert(OrganizerProfile profile) {
        return new OrganizerProfileResponse(
                profile.getId(),
                profile.getOrganizationName(),
                profile.getEmail(),
                profile.getMission(),
                new HashSet<>(profile.getCauses())
        );
    }
}
