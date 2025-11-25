package wesound.wesound.Entities;


import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AppUser {
    public AppUser(String username2, String password2, String email2) {
        //TODO Auto-generated constructor stub
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String username;
    private String email;
    private String password;
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] pfp;
    private String bio;
    
    @OneToMany(mappedBy = "user")
    private List<Track> tracks;

    @OneToMany(mappedBy = "user")
    private List<Playlist> playLists;

    @OneToMany(mappedBy = "user")
    private List<Album> albums;

    @OneToMany(mappedBy = "user")
    private List<Comment> comments;
    

}
