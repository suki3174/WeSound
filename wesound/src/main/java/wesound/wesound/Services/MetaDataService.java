package wesound.wesound.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Track;
import wesound.wesound.Repositories.MetaDataRepo;

@Service
public class MetaDataService implements IServiceMetaData {

    @Autowired
    MetaDataRepo metaDataRepo;
    
    @Override
    public MetaData addMetaData(MetaData metaData) {
       return metaDataRepo.save(metaData);
    }

    @Override
    public MetaData updateMetaData(int id, byte[] cover, String genre, String description) {
        MetaData metaData = metaDataRepo.findById(id);
        metaData.setCover(cover);
        metaData.setGenre(genre);
        metaData.setDescription(description);
        return metaDataRepo.save(metaData);
    }

    @Override
    public void deleteMetaData(int id) {
        metaDataRepo.deleteById(id);
    }

    @Override
    public List<MetaData> getByTrack(Track track) {
       return metaDataRepo.findByTrack(track);
    }

    @Override
    public List<MetaData> getByAlbum(Album album) {
       return metaDataRepo.findByAlbum(album);
    }

    @Override
    public List<MetaData> getByGenre(String genre) {
        return metaDataRepo.findByGenre(genre);
    }

}
