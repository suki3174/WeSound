package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.Playlist;
import java.util.List;



public interface PlaylistRepo  extends JpaRepository<Playlist,Integer>{
Playlist  findById(int id);
List<Playlist> findByUser(AppUser user);
}
