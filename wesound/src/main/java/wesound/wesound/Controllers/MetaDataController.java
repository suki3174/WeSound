package wesound.wesound.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import wesound.wesound.Services.IServiceMetaData;
import wesound.wesound.Services.MetaDataService;
import wesound.wesound.Entities.MetaData;
import java.util.List;

@RestController
@RequestMapping("/api/metadata")
@CrossOrigin(origins = "http://localhost:4200")
public class MetaDataController {

    @Autowired
    private MetaDataService metaDataService;

    @PostMapping
    public ResponseEntity<MetaData> addMetaData(@RequestBody MetaData metaData) {
        return ResponseEntity.ok(metaDataService.addMetaData(metaData));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MetaData> updateMetaData(
            @PathVariable int id,
            @RequestParam(required = false) byte[] cover,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String description) {
        return ResponseEntity.ok(metaDataService.updateMetaData(id, cover, genre, description));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MetaData>> getByGenre(@PathVariable String genre) {
        return ResponseEntity.ok(metaDataService.getByGenre(genre));
    }
}
