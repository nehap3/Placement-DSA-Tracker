package com.neha.tracker.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/striver")
@CrossOrigin
public class StriverController {

    @GetMapping
    public List<Map<String,String>> topics(){
        return List.of(
                Map.of("name","Arrays","link","https://takeuforward.org/arrays/strivers-sde-sheet-arrays/"),
                Map.of("name","Strings","link","https://takeuforward.org/data-structure/string-in-java/"),
                Map.of("name","Binary Search","link","https://takeuforward.org/data-structure/binary-search/"),
                Map.of("name","Recursion","link","https://takeuforward.org/data-structure/recursion/"),
                Map.of("name","Linked List","link","https://takeuforward.org/data-structure/linked-list/"),
                Map.of("name","Stack & Queue","link","https://takeuforward.org/data-structure/stack-queue/"),
                Map.of("name","Binary Tree","link","https://takeuforward.org/data-structure/binary-tree/"),
                Map.of("name","BST","link","https://takeuforward.org/data-structure/binary-search-tree/"),
                Map.of("name","Graph","link","https://takeuforward.org/graph/striver-graph-series/"),
                Map.of("name","Dynamic Programming","link","https://takeuforward.org/dynamic-programming/striver-dp-series/")
        );
    }
}