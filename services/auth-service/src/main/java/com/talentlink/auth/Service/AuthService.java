package com.talentlink.auth.Service;

import com.talentlink.auth.DTO.CompanyDTO;
import com.talentlink.auth.DTO.SignupRequest;
import com.talentlink.auth.Entity.User;
import com.talentlink.auth.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyServiceClient companyClient;

    public String registerUser(SignupRequest request) {
        Optional<User> existingUser = userRepository.findByEmail(request.getEmail());
        if (existingUser.isPresent()) {
            return "Error: Email is already registered!";
        }

        String role;
        String companyName = null;

        if (request.getCompanyCode() != null) {
            CompanyDTO company = companyClient.getCompanyByCode(request.getCompanyCode());
            if (company != null) {
                role = "RECRUITER";
                companyName = company.getName();
            } else {
                return "Error: Invalid company code!";
            }
        } else {
            role = "CANDIDATE";
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = User.builder()
                .email(request.getEmail())
                .passwordHash(encodedPassword)
                .role(role)
                .enabled(true)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .mobileNumber(request.getMobileNumber())
                .profileCompleted(false)
                .organization(companyName)
                .build();

        userRepository.save(user);

        return role.equals("RECRUITER") ?
                "Recruiter registered successfully!" :
                "Candidate registered successfully!";

    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPasswordHash(),
                user.isEnabled(),
                true, // accountNonExpired
                true, // credentialsNonExpired
                true, // accountNonLocked
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }



}
