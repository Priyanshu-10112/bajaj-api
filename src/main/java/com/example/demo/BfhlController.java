package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class BfhlController {

    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "ok");
        return response;
    }

    @PostMapping("/bfhl")
    public BfhlResponse processBfhl(@RequestBody BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialChars = new ArrayList<>();
        List<String> allAlphabets = new ArrayList<>();
        
        int sum = 0;
        
        for (String item : request.getData()) {
            if (isNumeric(item)) {
                int num = Integer.parseInt(item);
                sum += num;
                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabetic(item)) {
                alphabets.add(item.toUpperCase());
                allAlphabets.add(item);
            } else {
                specialChars.add(item);
            }
        }
        
        String concatString = buildConcatString(allAlphabets);
        
        BfhlResponse response = new BfhlResponse();
        response.setIs_success(true);
        response.setUser_id("priyanshu_sharma_10122005");
        response.setEmail("priyanshusharma231356@acropolis.in");
        response.setRoll_number("0827CY231054");
        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialChars);
        response.setSum(String.valueOf(sum));
        response.setConcat_string(concatString);
        
        return response;
    }
    
    private boolean isNumeric(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    private boolean isAlphabetic(String str) {
        if (str == null || str.isEmpty()) return false;
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }
    
    private String buildConcatString(List<String> alphabets) {
        StringBuilder allChars = new StringBuilder();
        for (String s : alphabets) {
            allChars.append(s);
        }
        
        String reversed = new StringBuilder(allChars).reverse().toString();
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        
        return result.toString();
    }
}
