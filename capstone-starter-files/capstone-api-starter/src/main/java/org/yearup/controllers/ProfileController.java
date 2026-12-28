
package org.yearup.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/profile")
public class ProfileController
{
    private final ProfileService profileService;
    private final UserService userService;

    @Autowired
    public ProfileController(ProfileService profileService, UserService userService)
    {
        this.profileService = profileService;
        this.userService = userService;
    }

    // GET /profile - View the logged-in user's profile
    @GetMapping
    public Profile getProfile(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        return profileService.getByUserId(user.getId());
    }

    // PUT /profile - Update the logged-in user's profile
    @PutMapping
    public Profile updateProfile(Principal principal, @RequestBody Profile profile)
    {
        User user = userService.getByUserName(principal.getName());

        return profileService.update(user.getId(), profile);
    }
}