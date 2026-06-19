@RestController
@RequestMapping("/api/reports")
public class ReportController {
  private final ReportRepository repo;
  public ReportController(ReportRepository repo){this.repo=repo;}

  @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
  public ResponseEntity<Report> create(@RequestParam String type,
                                       @RequestParam String title,
                                       @RequestParam String description,
                                       @RequestParam String location,
                                       @RequestParam(required=false) MultipartFile photo,
                                       Principal principal) throws IOException {
    // Save photo to object storage or file system, get URL
    String photoUrl = null;
    if(photo != null && !photo.isEmpty()){
      // store and set photoUrl
    }
    Report r = new Report();
    r.setType(type); r.setTitle(title); r.setDescription(description); r.setLocation(location);
    r.setPhotoUrl(photoUrl); r.setStatus("open"); r.setCreatedAt(Instant.now()); r.setUpdatedAt(Instant.now());
    // set reporter info from principal
    return ResponseEntity.ok(repo.save(r));
  }

  @GetMapping
  public List<Report> list(){ return repo.findAll(Sort.by(Sort.Direction.DESC,"createdAt")); }

  @PatchMapping("/{id}/status")
  public ResponseEntity<Report> updateStatus(@PathVariable Long id, @RequestBody Map<String,String> body){
    Report r = repo.findById(id).orElseThrow();
    r.setStatus(body.get("status")); r.setUpdatedAt(Instant.now());
    return ResponseEntity.ok(repo.save(r));
  }
}
