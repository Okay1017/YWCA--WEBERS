@Entity
public class Report {
  @Id @GeneratedValue private Long id;
  private Long reporterId;
  private String reporterName;
  private String type;
  private String title;
  @Column(length=4000) private String description;
  private String location;
  private String photoUrl;
  private String status;
  private Instant createdAt;
  private Instant updatedAt;
  // getters/setters
}
public interface ReportRepository extends JpaRepository<Report, Long> {
  List<Report> findByTypeContainingIgnoreCase(String type);
}
