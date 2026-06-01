package com.jspider.finecore_banking_app.servise;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.jspider.finecore_banking_app.dto.ApiResponse;
import com.jspider.finecore_banking_app.dto.LoginRequest;
import com.jspider.finecore_banking_app.dto.RegisterRequest;
import com.jspider.finecore_banking_app.entity.User;
import com.jspider.finecore_banking_app.repository.UserRepository;
import com.jspider.finecore_banking_app.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authManager;

    private final UserDetailsServiceImpl userDetailsServiceImpl;

	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	public ApiResponse<String> register(RegisterRequest req){
		if(userRepository.existsByEmail(req.getEmail())) {
			return ApiResponse.error("Email already registered");
		}
		User user = User.builder()
				.fullName(req.getFullName())
				.email(req.getEmail())
				.password(passwordEncoder.encode(req.getPassword()))
				.phone(req.getPhone())
				.role(User.Role.ROLE_CUSTOMER)
				.build();
		userRepository.save(user);
		return ApiResponse.success("User registered successfully", null);
	}

	public ApiResponse<String> login(LoginRequest req) {

        try {

            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getEmail(),
                            req.getPassword()
                    )
            );

            User user = userRepository.findByEmail(req.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String token = jwtUtil.generateToken(user.getEmail());

            return new ApiResponse<>(true, "Login Successful", token);

        } catch (BadCredentialsException e) {

            return new ApiResponse<>(false,
                    "Invalid Email or Password",
                    null);

        } catch (Exception e) {

            return new ApiResponse<>(false,
                    e.getMessage(),
                    null);
        }
    }
}
