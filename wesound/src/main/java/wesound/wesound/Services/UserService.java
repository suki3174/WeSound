package wesound.wesound.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Repositories.UserRepo;

@Service
public class UserService implements IServiceUser {

    @Autowired
    private UserRepo userRepo;

    @Override
    public AppUser register(AppUser user) {
        // Check if user already exists
        if (userRepo.findByEmail(user.getEmail()) != null) {
            return null;
        }
        return userRepo.save(user);
    }

    @Override
    public AppUser login(String email, String password) {
        return userRepo.findByEmailAndPassword(email, password);
    }

    @Override
    public AppUser getUser(int id) {
        return userRepo.findById(id);
    }

    @Override
    public AppUser updateProfile(int id, AppUser user) {
        AppUser existingUser = userRepo.findById(id);
        if (existingUser != null) {
            existingUser.setUsername(user.getUsername());
            existingUser.setEmail(user.getEmail());
            existingUser.setPassword(user.getPassword());
            existingUser.setPfp(user.getPfp());
            existingUser.setBio(user.getBio());
            return userRepo.save(existingUser);
        }
        return null;
    }
}
