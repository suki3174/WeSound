package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.Playlist;
import wesound.wesound.Entities.Track;
import java.util.List;


public interface TrackRepo extends JpaRepository<Track,Integer> {
 
    Track findById(int id);
    List<Track> findByTitle(String title);
    List<Track> findByUser(AppUser user);
    List<Track> findByAlbum(Album album);
    List<Track> findByPlaylists(Playlist playlist);
   




}
