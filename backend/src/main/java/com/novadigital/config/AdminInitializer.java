package com.novadigital.config;

import com.novadigital.entity.AdminUser;
import com.novadigital.repository.AdminUserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;

@Configuration
public class AdminInitializer {
 @Bean ApplicationRunner createAdmin(AdminUserRepository users,PasswordEncoder encoder,@Value("${app.admin.email}") String email,@Value("${app.admin.password}") String password){return args->{if(users.count()==0&&StringUtils.hasText(email)&&StringUtils.hasText(password)){if(password.length()<12)throw new IllegalStateException("ADMIN_PASSWORD must contain at least 12 characters");users.save(new AdminUser(email.toLowerCase(),encoder.encode(password)));}};}
}
