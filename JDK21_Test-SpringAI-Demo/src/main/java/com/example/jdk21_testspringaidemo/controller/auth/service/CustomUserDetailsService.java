package com.example.jdk21_testspringaidemo.controller.auth.service;

import com.example.jdk21_testspringaidemo.controller.auth.dto.LoginInpDto;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

  private final PasswordEncoder passwordEncoder;

  public CustomUserDetailsService(PasswordEncoder passwordEncoder) {
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
    // 从数据库查询用户并返回 UserDetails 对象
    // User user = userMapper.selectByUserName(s);
    // if(user == null){ throw BusinessException("未知用户!")}
    // List<>
    // return new UserDetails()
    return User.withUsername("admin")
        .password("{noop}123456") // {noop}表示不加密，实际应使用BCrypt
        .roles("ADMIN") // 拥有管理员角色
        .authorities("user:read", "log:export") // 拥有具体的细粒度权限
        .build();
  }

  public void addUser(LoginInpDto dto) {
    // 对密码加密后存库
    dto.setPassword(passwordEncoder.encode(dto.getPassword()));
  }
}
