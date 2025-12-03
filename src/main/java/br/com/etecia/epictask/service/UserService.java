package br.com.etecia.epictask.service;

import br.com.etecia.epictask.model.User;
import br.com.etecia.epictask.repository.UserRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        register(oAuth2User);
        return oAuth2User;
    }

    public User register(OAuth2User oAuth2User) {

        // login do GitHub → "login"
        String username = oAuth2User.getAttribute("login");

        // Google → "email" (caso não exista login)
        if (username == null) {
            username = oAuth2User.getAttribute("email");
        }

        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {

            User newUser = new User();
            newUser.setUsername(username);
            newUser.setName(oAuth2User.getAttribute("name"));
            newUser.setAvatar(oAuth2User.getAttribute("avatar_url"));

            return userRepository.save(newUser);
        }

        return optionalUser.get();
    }
}
