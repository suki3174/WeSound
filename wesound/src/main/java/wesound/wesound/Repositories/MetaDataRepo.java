package wesound.wesound.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import wesound.wesound.Entities.MetaData;
import java.util.List;
import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.Track;



public interface MetaDataRepo extends JpaRepository<MetaData,Integer>{
MetaData findById(int id);
List<MetaData> findByAlbum(Album album);
List<MetaData> findByTrack(Track track);
List<MetaData> findByGenre(String genre);
}
