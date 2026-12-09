package fr.simplon.domedespuys.services;

import fr.simplon.domedespuys.dto.User.UserPostDTO;
import fr.simplon.domedespuys.dto.User.UserPutDTO;
import fr.simplon.domedespuys.entity.Brand;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.interfaces.IUserService;
import fr.simplon.domedespuys.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService{

    private UserRepository userRepository;
    public BCryptPasswordEncoder passwordEncoder;

    @Override
    public User create(UserPostDTO dto) {
        User user = new User();

        user.setEmail(dto.email);
        user.setRoles("[\"ROLE_USER\"]");
        //user.setPassword(dto.password);
        user.setPassword(passwordEncoder.encode(dto.password));
        user.setFirstname(dto.firstname);
        user.setLastname(dto.lastname);
        user.setCreatedAt(LocalDateTime.now());
        
        userRepository.saveAndFlush(user);

        return user;
    }

    @Override
    public User getById(String id) {
        return userRepository
                .findById(Long.parseLong(id))
                .orElse(null);
    }

    @Override
    public User update(String id, UserPutDTO dto) {
        User user = getById(id);
        if (user != null) {

            user.setFirstname(dto.firstname);
            user.setLastname(dto.lastname);
            user.setPhone(dto.phone);

            userRepository.saveAndFlush(user);
        }
        return user;
    }

    @Override
    public boolean delete(String id) {
        try {
            userRepository.deleteById(Long.parseLong(id));
            return true;
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) throws UsernameNotFoundException {
        User user;
        try {
            Long id =  Long.valueOf(username);
            user = userRepository.findById(id)
                    .orElseThrow(() -> new UsernameNotFoundException(username));
        } catch (Exception e) {
            user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException(username));
        }
        return user;
    }
}
