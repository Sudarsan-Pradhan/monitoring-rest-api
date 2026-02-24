package controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping
@Slf4j
public class MonitorController {
    @GetMapping("/status")
    public Map<String, String> getStatus() {
        log.info("Status check requested by terminal");
        return Map.of("status", "UP", "message", "Server is running smoothly");
    }
}
