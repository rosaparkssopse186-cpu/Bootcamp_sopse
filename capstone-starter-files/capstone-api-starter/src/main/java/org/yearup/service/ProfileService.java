
package org.yearup.service;

import org.springframework.stereotype.Service;
import org.yearup.models.Profile;
import org.yearup.repository.ProfileRepository;

@Service
public class ProfileService
{
    private final ProfileRepository profileRepository;

    public ProfileService(ProfileRepository profileRepository)
    {
        this.profileRepository = profileRepository;
    }

    // Creates a profile during user registration
    public Profile create(Profile profile)
    {
        return profileRepository.save(profile);
    }

    // Retrieves a profile using the user's ID
    public Profile getByUserId(int userId)
    {
        return profileRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));
    }

    // Updates an existing user's profile
    public Profile update(int userId, Profile profile)
    {
        Profile existingProfile = getByUserId(userId);

        existingProfile.setFirstName(profile.getFirstName());
        existingProfile.setLastName(profile.getLastName());
        existingProfile.setPhone(profile.getPhone());
        existingProfile.setEmail(profile.getEmail());
        existingProfile.setAddress(profile.getAddress());
        existingProfile.setCity(profile.getCity());
        existingProfile.setState(profile.getState());
        existingProfile.setZip(profile.getZip());

        return profileRepository.save(existingProfile);
    }
}
