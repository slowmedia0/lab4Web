package web;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/second-page")
@RequiredArgsConstructor
@Validated
public class SecondPageController {
    // GET pageNumber и pageSize
    // POST x, y, r
}



