package com.propertymithra.propertymithra_api.security;

import com.propertymithra.propertymithra_api.admin.entity.AdminUser;
import com.propertymithra.propertymithra_api.admin.repository.AdminUserRepository;
import com.propertymithra.propertymithra_api.agent.entity.Agent;
import com.propertymithra.propertymithra_api.agent.repository.AgentRepository;
import com.propertymithra.propertymithra_api.common.exception.ResourceNotFoundException;
import com.propertymithra.propertymithra_api.user.enums.UserRole;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AgentRepository agentRepository;
    private final AdminUserRepository adminUserRepository;

    public CustomUserDetailsService(AgentRepository agentRepository,
                                    AdminUserRepository adminUserRepository) {
        this.agentRepository = agentRepository;
        this.adminUserRepository = adminUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return loadPrincipalByUsername(username);
    }

    public AuthUserPrincipal loadPrincipalByUsername(String username) {
        String raw = "Admin@123";
        String hash = "$2a$10$Q3OsH/f4SeJammUSVuZDlOnVT3BkUTKwaWpSZ3rb1paDbDTTr2k4e";
        System.out.println(new BCryptPasswordEncoder().encode("Admin@123"));
        System.out.println(new BCryptPasswordEncoder().matches(raw, hash));
        return adminUserRepository.findByEmailAndActiveTrue(username.trim().toLowerCase())
                .map(this::mapAdminPrincipal)
                .orElseGet(() -> agentRepository.findByPhone(username.trim())
                        .filter(Agent::isApproved)
                        .map(this::mapAgentPrincipal)
                        .orElseThrow(() -> new ResourceNotFoundException("User not found or not approved")));
    }

    private AuthUserPrincipal mapAdminPrincipal(AdminUser adminUser) {
        return new AuthUserPrincipal(
                adminUser.getId(),
                adminUser.getEmail(),
                adminUser.getPasswordHash(),
                UserRole.ADMIN,
                adminUser.isActive(),
                adminUser.getFullName()
        );
    }

    private AuthUserPrincipal mapAgentPrincipal(Agent agent) {
        return new AuthUserPrincipal(
                agent.getId(),
                agent.getPhone(),
                agent.getPasswordHash(),
                UserRole.AGENT,
                agent.isApproved(),
                agent.getFullName()
        );
    }
}
