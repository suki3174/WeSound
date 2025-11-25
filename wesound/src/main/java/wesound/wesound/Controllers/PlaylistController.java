 package wesound.wesound.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import wesound.wesound.Services.IServicePlaylist;
import wesound.wesound.Services.PlaylistService;
import wesound.wesound.Entities.Playlist;
import java.util.List;

@RestController
@RequestMapping("/api/playlists")
@CrossOrigin(origins = "http://localhost:4200")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping
    public ResponseEntity<Playlist> createPlaylist(@RequestBody Playlist playlist) {
        return ResponseEntity.ok(playlistService.makePlaylist(playlist));
    }

    @GetMapping
    public ResponseEntity<List<Playlist>> getAllPlaylists() {
        return ResponseEntity.ok(playlistService.getPlaylists());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getPlaylist(@PathVariable int id) {
        return ResponseEntity.ok(playlistService.getPlaylistById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlaylist(@PathVariable int id) {
        playlistService.deletePlaylist(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/tracks/{trackId}")
    public ResponseEntity<Void> addTrackToPlaylist(@PathVariable int id, @PathVariable int trackId) {
        playlistService.addTrack(id, null); // Need to get track from track service
        return ResponseEntity.ok().build();
    }
}
