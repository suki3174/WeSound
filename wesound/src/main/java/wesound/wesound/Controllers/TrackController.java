package wesound.wesound.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import wesound.wesound.Services.IServiceTrack;
import wesound.wesound.Services.TrackService;
import wesound.wesound.Entities.Track;
import wesound.wesound.Entities.MetaData;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/tracks")
@CrossOrigin(origins = "http://localhost:4200")
public class TrackController {

    @Autowired
    private TrackService trackService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Track> uploadTrack(
            @RequestParam("title") String title,
            @RequestParam("audioFile") MultipartFile audioFile,
            @RequestParam("description") String description,
            @RequestParam("genre") String genre,
            @RequestParam(value = "cover", required = false) MultipartFile cover) throws IOException {
        
        Track track = new Track();
        track.setTitle(title);
        track.setAudioFile(audioFile.getBytes());
        
        MetaData metaData = new MetaData();
        metaData.setDescription(description);
        metaData.setGenre(genre);
        if (cover != null) {
            metaData.setCover(cover.getBytes());
        }
        track.setMetaData(metaData);

        return ResponseEntity.ok(trackService.uploadTrack(track));
    }

    @GetMapping
    public ResponseEntity<List<Track>> getAllTracks() {
        return ResponseEntity.ok(trackService.getTracks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Track> getTrack(@PathVariable int id) {
        return ResponseEntity.ok(trackService.getTrackById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrack(@PathVariable int id) {
        trackService.deleteTrack(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/like")
    public ResponseEntity<Void> likeTrack(@PathVariable int id) {
        trackService.addLike(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/play")
    public ResponseEntity<Void> playTrack(@PathVariable int id) {
        trackService.addPlay(id);
        return ResponseEntity.ok().build();
    }
}
