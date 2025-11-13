package org.example.service;

import org.example.dao.ProfileDAO;
import org.example.model.Profile;

public class ProfileService {
    private ProfileDAO dao = new ProfileDAO();

    public void create(int userId, String bio, String location, String website) {
        Profile p = new Profile();
        p.setUserId(userId);
        p.setBio(bio);
        p.setLocation(location);
        p.setWebsite(website);
        dao.save(p);
    }

    public void view(int userId) {
        Profile p = dao.getByUser(userId);
        if (p != null)
            System.out.println("Bio: " + p.getBio() + ", Location: " + p.getLocation());
        else
            System.out.println("No profile found.");
    }
}
