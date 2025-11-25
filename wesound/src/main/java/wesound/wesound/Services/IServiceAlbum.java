package wesound.wesound.Services;

import java.time.Duration;
import java.util.List;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Track;

public interface IServiceAlbum {

    Album uploadAlbum(Album album);
    void deleteAlbum(int id);
    Album updateAlbum(int id, MetaData metaData, List<Track> tracks);
    Album getAlbumById(int id);
    List<Album> getAlbums();
    List<Album> getAlbumsByUser(AppUser user);
    void addTrack(int id, Track track);
    void removeTrack(int id, Track track);
    Duration getDuration(int id);
}
