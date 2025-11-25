package wesound.wesound.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import wesound.wesound.Services.IServiceUser;
import wesound.wesound.Services.UserService;
import wesound.wesound.Entities.AppUser;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AppUser> login(@RequestParam String username, @RequestParam String password) {
        AppUser user = userService.login(username, password);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @PostMapping("/register")
    public ResponseEntity<AppUser> register(@RequestBody AppUser user) {
        AppUser newUser = userService.register(user);
        return newUser != null ? ResponseEntity.ok(newUser) : ResponseEntity.badRequest().build();
    }

    @PutMapping("/profile/{id}")
    public ResponseEntity<AppUser> updateProfile(@PathVariable int id, @RequestBody AppUser user) {
        AppUser updatedUser = userService.updateProfile(id, user);
        return updatedUser != null ? ResponseEntity.ok(updatedUser) : ResponseEntity.notFound().build();
    }
}
