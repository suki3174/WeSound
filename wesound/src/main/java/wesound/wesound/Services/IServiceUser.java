package wesound.wesound.Services;

import wesound.wesound.Entities.AppUser;

public interface IServiceUser {
    AppUser register(AppUser user);
    AppUser login(String email, String password);
    AppUser getUser(int id);
    AppUser updateProfile(int id, AppUser user);
}
