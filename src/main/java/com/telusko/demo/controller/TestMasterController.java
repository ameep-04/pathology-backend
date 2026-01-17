import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequestMapping("/api/tests")
@RequiredArgsConstructor
public class TestMasterController {
    private final TestMasterRepository repo;

    @PostMapping
    public TestMaster addTest(@RequestBody TestMaster test) {
        return repo.save(test);
    }

    @GetMapping
    public List<TestMaster> getTests(@RequestParam(required = false) String name) {
        if(name != null) return repo.findByNameContaining(name);
        return repo.findAll();
    }
}
