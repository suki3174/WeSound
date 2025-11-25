package wesound.wesound.Entities;

import java.time.Duration;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
     private int id;
    private String title;
    private int nbTracks;
    private Duration duration;
    // @Lob
    // @Column
    // private byte[] cover;
    @OneToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name="id_metaData")
    private MetaData metadata;

    @OneToMany(mappedBy = "album")
    private List<Track> tracks;
    
    @ManyToOne
    @JoinColumn(name = "id_user")
    private AppUser user;

    
}
