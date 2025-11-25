package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import wesound.wesound.Entities.AppUser;

public interface UserRepo extends JpaRepository<AppUser, Integer> {
    AppUser findById(int id);
    AppUser findByEmail(String email);
    AppUser findByEmailAndPassword(String email, String password);
}
