package wesound.wesound.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import wesound.wesound.Services.AlbumService;
import wesound.wesound.Entities.Album;
import java.util.List;

@RestController
@RequestMapping("/api/albums")
@CrossOrigin(origins = "http://localhost:4200")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<Album> createAlbum(
            @RequestParam("title") String title
            ) {
        
        Album album = new Album();
        album.setTitle(title);
        
        return ResponseEntity.ok(albumService.uploadAlbum(album));
    }

    @GetMapping
    public ResponseEntity<List<Album>> getAllAlbums() {
        return ResponseEntity.ok(albumService.getAlbums());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Album> getAlbum(@PathVariable int id) {
        return ResponseEntity.ok(albumService.getAlbumById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAlbum(@PathVariable int id) {
        albumService.deleteAlbum(id);
        return ResponseEntity.ok().build();
    }
}
