package wesound.wesound.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Playlist;
import wesound.wesound.Entities.Track;
import wesound.wesound.Repositories.TrackRepo;

@Service
public class TrackService  implements IServiceTrack{

    @Autowired
    TrackRepo trackRepo;

    @Override
    public Track uploadTrack(Track track) {
        return trackRepo.save(track);
    }

    @Override
    public void deleteTrack(int id) {
        trackRepo.deleteById(id);
    }

    @Override
    public Track updateTrack(int id, MetaData metaData, byte[] audioFile, String title) {
        Track track = trackRepo.findById(id);
        track.setMetaData(metaData);
        track.setAudioFile(audioFile);
        track.setTitle(title);
       return trackRepo.save(track);
    }

    @Override
    public Track getTrackById(int id) {
        return trackRepo.findById(id);
    }

    @Override
    public List<Track> getTracks() {
       return trackRepo.findAll();
    }

    @Override
    public List<Track> getTracksByUser(AppUser user) {
        return trackRepo.findByUser(user);
    }

    @Override
    public List<Track>  getTracksByAlbum(Album album) {
                return trackRepo.findByAlbum(album);
            }

    @Override
    public List<Track>  getTracksByPlaylist(Playlist playlist) {
       return trackRepo.findByPlaylists(playlist);
    }

    @Override
    public void addLike(int id) {
       Track track= trackRepo.findById(id);
         track.setLikes(track.getLikes()+1);
    }

    @Override
    public void addPlay(int id) {
       Track track= trackRepo.findById(id);
         track.setPlays(track.getPlays()+1);    
    }

    @Override
    public void removeLike(int id) {
        Track track= trackRepo.findById(id);
        track.setLikes(track.getLikes()-1);
    }

 

}
