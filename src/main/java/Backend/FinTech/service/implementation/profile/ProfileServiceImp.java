package Backend.FinTech.service.implementation.profile;

import Backend.FinTech.dto.request.profile.PhoneNumberUpdateRequest;
import Backend.FinTech.dto.request.profile.ProfileUpdateRequest;
import Backend.FinTech.dto.response.profile.ProfileResponse;
import Backend.FinTech.entity.Profile;
import Backend.FinTech.entity.Users;
import Backend.FinTech.repository.ProfileRepository;
import Backend.FinTech.repository.UserRepository;
import Backend.FinTech.service.Interface.profile.ProfileService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileServiceImp implements ProfileService {

    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;

    public ProfileServiceImp(UserRepository userRepository, ProfileRepository profileRepository) {
        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
    }

    @Override
    @Transactional
    public boolean updatePhoneNumber(PhoneNumberUpdateRequest request) {
        Users user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + request.getEmail()));

        user.setPhoneNumber(request.getPhoneNumber());
        userRepository.save(user);
        return true;
    }

    @Override
    @Transactional
    public ProfileResponse updateProfile(String emailOrUsername, ProfileUpdateRequest request) {
        Users user = userRepository.findByEmail(emailOrUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + emailOrUsername));

        Profile profile = profileRepository.findByUser(user)
                .orElseGet(() -> {
                    Profile newProfile = new Profile();
                    newProfile.setUser(user);
                    return newProfile;
                });

        profile.setUserName(request.getUserName());
        profile.setCity(request.getCity());
        profile.setState(request.getState());
        Profile savedProfile = profileRepository.save(profile);

        return mapToProfileResponse(user, savedProfile);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponse getProfileByUsername(String emailOrUsername) {
        Users user = userRepository.findByEmail(emailOrUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + emailOrUsername));

        Profile profile = profileRepository.findByUser(user).orElse(null);

        return mapToProfileResponse(user, profile);
    }

    private ProfileResponse mapToProfileResponse(Users user, Profile profile) {
        String memberSince = user.getCreatedAt() != null
                ? user.getCreatedAt().toLocalDate().toString()
                : null;

        String userName = profile != null ? profile.getUserName() : null;
        String city = profile != null ? profile.getCity() : null;
        String state = profile != null ? profile.getState() : null;

        return new ProfileResponse(
                user.getEmail(),
                user.getPhoneNumber(),
                memberSince,
                userName,
                city,
                state
        );
    }
}