package com.payflow.service;

import com.payflow.dao.DAOException;
import com.payflow.dao.UserDAO;
import com.payflow.model.User;
import com.payflow.util.PasswordUtil;
import com.payflow.util.ValidationUtil;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Service layer handling Authentication and Customer Registration business logic.
 */
public class AuthService {

    private static final Logger LOGGER = Logger.getLogger(AuthService.class.getName());
    private final UserDAO userDAO;

    public AuthService() {
        this.userDAO = new UserDAO();
    }

    public AuthService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    /**
     * Custom exception for authentication and registration failures.
     */
    public static class AuthException extends Exception {
        public AuthException(String message) {
            super(message);
        }
    }

    /**
     * Validates input parameters and registers a new customer.
     *
     * @param fullName        customer full name
     * @param email           customer email address
     * @param password        plain text password
     * @param confirmPassword plain text password confirmation
     * @param phone           phone number
     * @return registered User entity
     * @throws AuthException if validation fails or registration cannot be completed
     */
    public User registerCustomer(String fullName, String email, String password, String confirmPassword, String phone)
            throws AuthException {

        // 1. Input sanitization & validation
        if (ValidationUtil.isEmpty(fullName) || fullName.trim().length() < 2) {
            throw new AuthException("Full name must be at least 2 characters long.");
        }

        if (ValidationUtil.isEmpty(email) || !ValidationUtil.isValidEmail(email)) {
            throw new AuthException("Please enter a valid email address.");
        }

        if (ValidationUtil.isEmpty(password) || password.length() < 6) {
            throw new AuthException("Password must be at least 6 characters long.");
        }

        if (!password.equals(confirmPassword)) {
            throw new AuthException("Passwords do not match.");
        }

        String sanitizedFullName = ValidationUtil.sanitizeInput(fullName);
        String cleanEmail = email.trim().toLowerCase();
        String cleanPhone = phone != null ? phone.trim() : "";

        try {
            // 2. Email uniqueness check
            if (userDAO.emailExists(cleanEmail)) {
                throw new AuthException("An account with email '" + cleanEmail + "' already exists.");
            }

            // 3. Hash password via PasswordUtil (PBKDF2)
            String hashedPassword = PasswordUtil.hashPassword(password);

            // 4. Construct user model
            User user = new User();
            user.setFullName(sanitizedFullName);
            user.setEmail(cleanEmail);
            user.setPasswordHash(hashedPassword);
            user.setPhone(cleanPhone);
            user.setRole(User.Role.CUSTOMER);
            user.setStatus(User.Status.ACTIVE);

            // 5. Execute registration in DAO
            boolean success = userDAO.registerCustomer(user);
            if (!success) {
                throw new AuthException("Failed to complete registration. Please try again.");
            }

            LOGGER.info("Customer registered successfully: " + cleanEmail);
            return user;

        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Database exception during registration of " + cleanEmail, e);
            throw new AuthException("A system error occurred during registration. Please try again later.");
        }
    }

    /**
     * Authenticates user by email and password, verifying password hash and account status.
     *
     * @param email    user email
     * @param password plain text password
     * @return authenticated User entity
     * @throws AuthException if credentials are invalid or account is blocked
     */
    public User authenticateUser(String email, String password) throws AuthException {

        if (ValidationUtil.isEmpty(email) || ValidationUtil.isEmpty(password)) {
            throw new AuthException("Email and password are required.");
        }

        String cleanEmail = email.trim().toLowerCase();

        try {
            User user = userDAO.findByEmail(cleanEmail);

            if (user == null) {
                LOGGER.info("Authentication failed: User email not found -> " + cleanEmail);
                throw new AuthException("Invalid email address or password.");
            }

            // Verify password using PBKDF2
            boolean passwordValid = PasswordUtil.verifyPassword(password, user.getPasswordHash());
            if (!passwordValid) {
                LOGGER.info("Authentication failed: Invalid password for -> " + cleanEmail);
                throw new AuthException("Invalid email address or password.");
            }

            // Verify user status is ACTIVE
            if (user.getStatus() == User.Status.BLOCKED) {
                LOGGER.warning("Authentication blocked for user -> " + cleanEmail);
                throw new AuthException("Your account has been blocked. Please contact system support.");
            }

            LOGGER.info("User authenticated successfully: " + cleanEmail + " [Role: " + user.getRole() + "]");
            return user;

        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Database error during authentication of " + cleanEmail, e);
            throw new AuthException("A system error occurred during login. Please try again later.");
        }
    }

    /**
     * Changes user password after verifying current password and enforcing security constraints.
     */
    public void changePassword(Long userId, String currentPassword, String newPassword, String confirmPassword)
            throws AuthException {

        if (ValidationUtil.isEmpty(currentPassword) || ValidationUtil.isEmpty(newPassword) || ValidationUtil.isEmpty(confirmPassword)) {
            throw new AuthException("All fields are required.");
        }

        String curPwd = currentPassword.trim();
        String newPwd = newPassword.trim();
        String confPwd = confirmPassword.trim();

        if (newPwd.length() < 6) {
            throw new AuthException("Password must be at least 6 characters long.");
        }

        if (curPwd.equals(newPwd)) {
            throw new AuthException("New password cannot be the same as current password.");
        }

        if (!newPwd.equals(confPwd)) {
            throw new AuthException("Passwords do not match.");
        }

        try {
            User user = userDAO.findById(userId);
            if (user == null) {
                throw new AuthException("User account not found.");
            }

            boolean currentValid = PasswordUtil.verifyPassword(curPwd, user.getPasswordHash());
            if (!currentValid) {
                throw new AuthException("Incorrect current password.");
            }

            String newHash = PasswordUtil.hashPassword(newPwd);
            boolean updated = userDAO.updatePassword(userId, newHash);
            if (!updated) {
                throw new AuthException("Unable to update password.");
            }

            LOGGER.info("Password changed successfully for user_id: " + userId);

        } catch (DAOException e) {
            LOGGER.log(Level.SEVERE, "Error changing password for user_id: " + userId, e);
            throw new AuthException("Unable to update password.");
        }
    }
}
