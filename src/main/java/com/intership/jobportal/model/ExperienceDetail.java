import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Experience Details")

@IdClass(MultiplePrimaryKey.class)
public class ExperienceDetail{
    //primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String candidateProfileID;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String jobTitle;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String companyName;

    private String candidateProfileID;
    private LocalDate startDate;
    private LocalDate endDate;
    private String jobLocationCity;
    private String jobLocationCountry;
    private String description;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Experience Details")
    private ExperienceDetail experienceDetails;
}
