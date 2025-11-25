package wesound.wesound.Entities;

import java.time.LocalDate;

import org.springframework.context.annotation.Lazy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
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
@Lazy
public class MetaData {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Lob
    @Column
    private byte[] cover;
    private String genre;
    private String description;
    private LocalDate releaseDate;
    @OneToOne(mappedBy = "metaData")
    private Track track;
    @OneToOne(mappedBy = "metadata")
    private Album album;
    

}
