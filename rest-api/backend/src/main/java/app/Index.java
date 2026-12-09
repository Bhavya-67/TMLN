package app;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

import app.dto.R;

@RestController
public class Index {

    @PostMapping("/")
    R m1() {
        return new R();
    }

}
