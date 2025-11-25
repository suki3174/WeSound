package wesound.wesound.Services;

import java.util.List;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Playlist;
import wesound.wesound.Entities.Track;

public interface IServiceTrack {
    Track uploadTrack(Track track);
    void deleteTrack(int id);
    Track updateTrack(int id, MetaData metaData,byte[] audioFile, String title);
    Track getTrackById(int id);
    List<Track> getTracks();
    List<Track> getTracksByUser(AppUser user);
    List<Track> getTracksByAlbum(Album album);
    List<Track> getTracksByPlaylist(Playlist playlist);
    void addLike(int id);
    void addPlay(int id);
    void removeLike(int id);
    
    

}
