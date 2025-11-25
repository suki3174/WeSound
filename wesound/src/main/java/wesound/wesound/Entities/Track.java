package wesound.wesound.Entities;

import java.time.Duration;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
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
public class Track {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String title;
    private int plays;
    private int likes;
    private Duration duration;
    @Lob
    @Column
    private byte[] audioFile;

    @OneToOne(cascade = {CascadeType.ALL})
    @JoinColumn(name="id_MetaData")
    private MetaData metaData;

    @ManyToMany
    @JoinTable(
        name="track_playlist",
        joinColumns = {
            @JoinColumn(name="id_track")
        },
        inverseJoinColumns = {
            @JoinColumn(name="id_playlist")
        }
    )
    private List<Playlist> playlists;

    @ManyToOne
    @JoinColumn(name = "id_album")
    private Album album;

    @ManyToOne
    @JoinColumn(name="id_user")
    private AppUser user;

    @OneToMany(mappedBy = "track")
    private List<Comment> comments;




}
