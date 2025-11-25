package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;

import java.util.List;


public interface AlbumRepo extends JpaRepository<Album,Integer>{
    Album findById(int id);
    List<Album> findByUser(AppUser user);
}
