package travel.winwin.data_api.service;

import org.springframework.stereotype.Service;

@Service
public class TransformService {

    public String transform(String input) {
        if (input == null || input.isBlank()) {
            return "EMPTY_INPUT";
        }

        // Reverse + UpperCase
        return new StringBuilder(input)
                .reverse()
                .toString()
                .toUpperCase();
    }
}