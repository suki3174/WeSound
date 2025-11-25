package wesound.wesound.Services;

import java.time.Duration;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.Playlist;
import wesound.wesound.Entities.Track;
import wesound.wesound.Repositories.PlaylistRepo;

@Service
public class PlaylistService implements IServicePlaylist{

    @Autowired
    PlaylistRepo playlistRepo;

    @Override
    public Playlist makePlaylist(Playlist playlist) {
        return playlistRepo.save(playlist);
    }

    @Override
    public void deletePlaylist(int id) {
       playlistRepo.deleteById(id);
    }

    @Override
    public Playlist updatePlaylist(int id, String title, byte[] cover) {
        Playlist playlist = playlistRepo.findById(id);
        playlist.setTitle(title);
        playlist.setCover(cover);
        return playlistRepo.save(playlist);
    }

    @Override
    public List<Playlist> getByUser(AppUser user) {
      return playlistRepo.findByUser(user);
    }

    @Override
    public void addTrack(int id, Track track) {
        Playlist playlist = playlistRepo.findById(id);
        playlist.getTracks().add(track);
        playlist.setNbTracks(playlist.getNbTracks() + 1);
        playlistRepo.save(playlist);
    }

    @Override
    public void removeTrack(int id, int trackId) {
        Playlist playlist = playlistRepo.findById(id);
        playlist.getTracks().remove(trackId);
        playlist.setNbTracks(playlist.getNbTracks() - 1);
        playlistRepo.save(playlist);
    }

    @Override
    public List<Playlist> getPlaylists() {
        return playlistRepo.findAll();
    }

    @Override
    public Playlist getPlaylistById(int id) {
        return playlistRepo.findById(id);
    }

    @Override
    public Duration getDuration(int id) {
        Playlist playlist = playlistRepo.findById(id);
        Duration duration = Duration.ZERO;
        for (Track track : playlist.getTracks()) {
            duration = duration.plus(track.getDuration());
        }
        playlist.setDuration(duration);
        return duration;
    }

   

}
