package Backend.FinTech.service.implementation.profile;

import Backend.FinTech.dto.request.profile.PhoneNumberUpdateRequest;
import Backend.FinTech.dto.response.profile.ProfileResponse;
import Backend.FinTech.entity.Users;
import Backend.FinTech.repository.UserRepository;
import Backend.FinTech.service.Interface.profile.ProfileService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileServiceImp implements ProfileService {

    private final UserRepository userRepository;

    public ProfileServiceImp(UserRepository userRepository) {
        this.userRepository = userRepository;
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
    @Transactional(readOnly = true)
    public ProfileResponse getProfileByUsername(String emailOrUsername) {
        Users user = userRepository.findByEmail(emailOrUsername)
                .orElseThrow(() -> new EntityNotFoundException("User not found: " + emailOrUsername));

        String memberSince = user.getCreatedAt() != null
                ? user.getCreatedAt().toLocalDate().toString()
                : null;

        return new ProfileResponse(
                user.getEmail(),
                user.getPhoneNumber(),
                memberSince
        );
    }
    }