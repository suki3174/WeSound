package wesound.wesound.Services;

import java.time.Duration;
import java.util.List;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.AppUser;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Track;
import wesound.wesound.Repositories.AlbumRepo;

@Service
public class AlbumService implements IServiceAlbum {

    @Autowired
    private AlbumRepo albumRepo;

    @Override
    public Album uploadAlbum(Album album) {
        return albumRepo.save(album);
    }

   

    @Override
    public void deleteAlbum(int id) {
        albumRepo.deleteById(id);
    }

    @Override
    public Album updateAlbum(int id, MetaData metaData, List<Track> tracks) {
       Album album = albumRepo.findById(id);
         album.setMetadata(metaData);
            album.setTracks(tracks);
        return albumRepo.save(album);
    }

    @Override
    public Album getAlbumById(int id) {
        return albumRepo.findById(id);
    }

    @Override
    public List<Album> getAlbums() {
        return albumRepo.findAll();
    }

    @Override
    public List<Album> getAlbumsByUser(AppUser user) {
        return albumRepo.findByUser(user);
    }

    @Override
    public void addTrack(int id, Track track) {
       Album album = albumRepo.findById(id);
        album.getTracks().add(track);
        albumRepo.save(album);}

    @Override
    public void removeTrack(int id, Track track) {
        Album album = albumRepo.findById(id);
        album.getTracks().remove(track);
        albumRepo.save(album);
    }


    @Override
    public Duration getDuration(int id) {
       Album album = albumRepo.findById(id);
        Duration duration = Duration.ZERO;
        for (Track track : album.getTracks()) {
            duration = duration.plus(track.getDuration());
        }
        album.setDuration(duration);
        return duration;
    }

}
