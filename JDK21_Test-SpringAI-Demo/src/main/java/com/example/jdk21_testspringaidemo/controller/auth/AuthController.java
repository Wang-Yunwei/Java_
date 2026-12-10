package com.example.jdk21_testspringaidemo.controller.auth;

import com.example.jdk21_testspringaidemo.controller.auth.dto.LoginInpDto;
import com.example.jdk21_testspringaidemo.controller.auth.utils.JwtUtil;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final JwtUtil jwtUtil;

  public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
    this.authenticationManager = authenticationManager;
    this.jwtUtil = jwtUtil;
  }

  @PostMapping("/login")
  public String login(@RequestBody LoginInpDto arg) {

    // 绕过 Spring Security 的标准认证流程
    // 1. 直接查用户
    // UserDetails userDetails = userDetailsService.loadUserByUsername(loginRequest.getUsername());
    // 2. 直接比对密码
    // if (!passwordEncoder.matches(arg.getPassword(), arg.getPassword())) {
    // throw new BadCredentialsException("用户名或密码错误");
    // }
    // 3. 验证通过，生成 Token return
    // jwtUtil.generateToken(userDetails.getUsername());

    // 触发 Spring Security 的认证流程
    Authentication authentication =
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(arg.getUsername(), arg.getPassword()));
    // 认证成功后生成 Token
    return jwtUtil.generateToken(authentication.getName());
  }
}
