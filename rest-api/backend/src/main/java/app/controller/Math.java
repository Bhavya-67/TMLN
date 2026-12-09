package app.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
// @RequestMapping("/api")
@CrossOrigin(origins = "*")
public class Math {

    @GetMapping("/api/sum")
    public static Map<Object, Object> m1(@RequestParam int n) {
        System.out.print("\n\t n : " + n);
        Map<Object, Object> res = new HashMap<>();

        res.put("msg", "welcome to maths api ");
        res.put("status", "200 ✅");
        res.put("n value ", n);
        res.put(" f(x) ", "sum of n");
        int r = 0;
        for (int i = 1; i <= n; i++) {
            r = r + i;
        }
        res.put("result", r);

        return res;
    }

    @PostMapping()
    String m2(@RequestParam int n) {
        System.out.print("\n\t n : " + n);

        return "under devlopment version 2";
    }

}
