package springbootrestapi.webapi_aop.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springbootrestapi.webapi_aop.service.ApplicationService;

@RestController
@RequestMapping("/api/v1/aop-services")
@RequiredArgsConstructor
public class MyController {
    private final ApplicationService applicationService;

    @GetMapping
    public ResponseEntity<String> doProcessing(){
        return new ResponseEntity<>(applicationService.method1()+"\n"+applicationService.method2(), HttpStatus.OK);
    }
}
