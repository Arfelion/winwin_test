package travel.winwin.data_api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import travel.winwin.data_api.dto.TransformRequest;
import travel.winwin.data_api.dto.TransformResponse;
import travel.winwin.data_api.service.TransformService;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TransformController {

    private final TransformService transformService;

    @Value("${internal.token}")
    private String expectedToken;

    @PostMapping("/transform")
    public ResponseEntity<TransformResponse> transform(
            @RequestHeader(value = "X-Internal-Token", required = false) String incomingToken,
            @RequestBody TransformRequest request) {

        if (incomingToken == null || !incomingToken.equals(expectedToken)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        String result = transformService.transform(request.text());

        return ResponseEntity.ok(new TransformResponse(result));
    }
}