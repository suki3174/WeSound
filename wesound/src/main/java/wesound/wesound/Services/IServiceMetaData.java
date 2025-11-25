package wesound.wesound.Services;

import java.util.List;


import wesound.wesound.Entities.Album;
import wesound.wesound.Entities.MetaData;
import wesound.wesound.Entities.Track;

public interface IServiceMetaData {
    MetaData addMetaData(MetaData metaData);
    MetaData updateMetaData(int id, byte[] cover, String genre, String description);
    void deleteMetaData(int id);
    List<MetaData> getByTrack(Track track);
    List<MetaData> getByAlbum(Album track );
    List<MetaData> getByGenre(String genre);



}
