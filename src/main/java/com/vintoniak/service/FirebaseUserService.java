package com.vintoniak.service;


import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import com.vintoniak.dao.UserDao;
import com.vintoniak.model.User;
import com.vintoniak.utils.FirebaseConfig;
import com.vintoniak.utils.TransactionUtil;

import java.sql.Timestamp;
import java.util.Map;

public class FirebaseUserService {

    private final UserDao userDao = new UserDao(User.class, new TransactionUtil());

    public User authenticateAndSync(String idToken) {
        try {
            FirebaseConfig.init();
            FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(idToken);

            String uid = decodedToken.getUid();
            String email = decodedToken.getEmail();

            if (email == null) throw new IllegalArgumentException("Email is missing");

            User user = userDao.getBy(uid, "firebaseUid")
                    .or(() -> userDao.getBy(email, "email"))
                    .orElseGet(User::new);

            user.setFirebaseUid(uid);
            user.setEmail(email);

            if (user.getId() == null) {
                user.setRole("USER");
                user.setEnabled(true);
            }

            user.setDisplayName((String) decodedToken.getClaims().get("name"));
            user.setPhotoUrl((String) decodedToken.getClaims().get("picture"));
            user.setEmailVerified(decodedToken.isEmailVerified());
            user.setLastLoginAt(new Timestamp(System.currentTimeMillis()));
            user.setProvider(resolveProvider(decodedToken.getClaims()));

            splitDisplayName(user);

            userDao.save(user);

            return user;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Firebase Error: " + e.getMessage(), e);
        }
    }
    private String resolveProvider(Map<String, Object> claims) {
        Object firebaseClaim = claims.get("firebase");
        if (firebaseClaim instanceof Map<?, ?> firebaseMap) {
            Object signInProvider = firebaseMap.get("sign_in_provider");
            if (signInProvider != null) {
                return signInProvider.toString();
            }
        }
        return "unknown";
    }

    private void splitDisplayName(User user) {
        String displayName = user.getDisplayName();
        if (displayName == null || displayName.isBlank()) {
            return;
        }

        String[] parts = displayName.trim().split("\\s+", 2);
        user.setFirstName(parts[0]);
        user.setLastName(parts.length > 1 ? parts[1] : null);
    }
}