import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class TestOrderController {
    private final TestOrderRepository repo;
    private final TestMasterRepository testRepo;

    @PostMapping
    public TestOrder createOrder(@RequestBody TestOrder order) {
        order.setOrderDate(LocalDate.now());
        order.setOrderNumber("ORD-" + System.currentTimeMillis());
        return repo.save(order);
    }

    @GetMapping("/today")
    public List<TestOrder> todaysOrders() {
        return repo.findByOrderDate(LocalDate.now());
    }

    @PostMapping("/complete/{id}")
    public TestOrder completeOrder(@PathVariable Long id, @RequestBody TestOrder updated) {
        TestOrder order = repo.findById(id).orElseThrow();
        order.setResultValue(updated.getResultValue());
        order.setTechnicianNotes(updated.getTechnicianNotes());
        order.setCompleted(true);
        return repo.save(order);
    }
}
