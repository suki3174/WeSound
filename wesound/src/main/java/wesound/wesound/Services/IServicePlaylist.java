package wesound.wesound.Services;

import java.time.Duration;

import java.util.List;

import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.Playlist;
import wesound.wesound.Entities.Track;

public interface IServicePlaylist {
    Playlist makePlaylist(Playlist playlist);
    void deletePlaylist(int id);
    Playlist updatePlaylist(int id, String title, byte[] cover);
    List<Playlist> getByUser(AppUser user);
    void addTrack(int id, Track track);
    void removeTrack(int id, int trackId);
    List<Playlist> getPlaylists();
    Playlist getPlaylistById(int id);
    Duration getDuration(int id);

}
