package Backend.FinTech.service.Interface.profile;

import Backend.FinTech.dto.request.profile.PhoneNumberUpdateRequest;
import Backend.FinTech.dto.response.profile.ProfileResponse;


public interface ProfileService {

    boolean updatePhoneNumber(PhoneNumberUpdateRequest request);
    ProfileResponse getProfileByUsername(String username);
}
