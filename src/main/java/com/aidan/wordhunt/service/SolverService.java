package com.aidan.wordhunt.service;

import com.aidan.wordhunt.solver.AnagramEngine;
import com.aidan.wordhunt.solver.GOAT_Engine;
import com.aidan.wordhunt.solver.Trie;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
public class SolverService  {
    private final Trie trie = new Trie();
    private final GOAT_Engine engine = new GOAT_Engine();
    private final AnagramEngine anagramEngine = new AnagramEngine();

    public SolverService() throws IOException {
        var file = new ClassPathResource("Collins Scrabble Words (2019).txt");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String word;
            while ((word = reader.readLine()) != null) {
                word = word.trim().toLowerCase();
                if(!word.matches("[a-z]{2,}")) continue;
                trie.insert(word);
            }
        }
    }
    public List<String> solve(String letters) {
        if (letters == null || !letters.matches("[a-zA-Z]{16}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter exactly 16 letters");
        }
        char[][] grid = new char[4][4];
        letters = letters.toLowerCase();
        char [] letter = letters.toCharArray();
        int index = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j <grid[i].length ; j++) {
                grid[i][j] = letter[index];
                index++;
            }
        }
        return sortWords(engine.findWords(grid, trie));
    }

    public List<String> anagrams(String letters) {
        if (letters == null || !letters.matches("[a-zA-Z]{6,7}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter 6 or 7 letters");
        }
        return sortWords(anagramEngine.findWords(letters, trie));
    }

    private List<String> sortWords(HashSet<String> words) {
        ArrayList<String> list = new ArrayList<>(words);
        list.sort((a, b) -> a.length() != b.length()
                ? a.length() - b.length()
                : a.compareTo(b));
        return list;
    }



}

