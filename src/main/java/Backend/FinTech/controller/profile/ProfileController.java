package Backend.FinTech.controller.profile;

import Backend.FinTech.dto.request.profile.PhoneNumberUpdateRequest;
import Backend.FinTech.dto.request.profile.ProfileUpdateRequest;
import Backend.FinTech.dto.response.profile.ProfileResponse;
import Backend.FinTech.service.Interface.profile.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<ProfileResponse> showProfile(Principal principal) {
        ProfileResponse profile = profileService.getProfileByUsername(principal.getName());
        return ResponseEntity.ok(profile);
    }

    @PatchMapping
    public ResponseEntity<ProfileResponse> updateProfile(
            Principal principal,
            @Valid @RequestBody ProfileUpdateRequest request) {
        ProfileResponse updated = profileService.updateProfile(principal.getName(), request);
        return ResponseEntity.ok(updated);
    }

    @PatchMapping("/phone-number")
    public ResponseEntity<Boolean> updatePhoneNumber(
            @Valid @RequestBody PhoneNumberUpdateRequest request) {
        boolean updated = profileService.updatePhoneNumber(request);
        return ResponseEntity.ok(updated);
    }
}