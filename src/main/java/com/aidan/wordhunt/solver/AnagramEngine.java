package com.aidan.wordhunt.solver;

import java.util.HashSet;

public class AnagramEngine {

    public HashSet<String> findWords(String letters, Trie trie) {
        HashSet<String> results = new HashSet<>();
        boolean[] used = new boolean[letters.length()];
        dfs(letters.toLowerCase(), used, new StringBuilder(), trie, results);
        return results;
    }

    private void dfs(String letters, boolean[] used, StringBuilder current,
                     Trie trie, HashSet<String> results) {
        for (int i = 0; i < letters.length(); i++) {
            if (used[i]) continue;

            // choose
            used[i] = true;
            current.append(letters.charAt(i));

            // explore
            if (trie.containsPrefix(current.toString())) {
                if (current.length() >= 3 && trie.containsWord(current.toString())) {
                    results.add(current.toString());
                }
                dfs(letters, used, current, trie, results);
            }

            // undo
            current.deleteCharAt(current.length() - 1);
            used[i] = false;
        }
    }
}