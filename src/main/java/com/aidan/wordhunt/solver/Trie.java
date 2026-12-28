package com.aidan.wordhunt.solver;

public class Trie
{
    private TrieNode root;

    public Trie()
    {
        root = new TrieNode();
    }

    //must be a valid word everyhting breaks if not valid words
    public void insert(String word)
    {
     TrieNode current = root;

     for (char c : word.toCharArray())
        {
            int index = c - 'a';

            if(current.children[index] == null)
            {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
     current.isWord = true;
    }

    //check if the full word already exists
    public boolean containsWord(String word)
    {
        TrieNode current = root;

        for (char c : word.toCharArray())
        {
            int index = c - 'a';

            if ( current.children[index] == null)
                return false;
            current = current.children[index];
        }

        return current.isWord;
    }

    //checks if a prefix exists

    public boolean containsPrefix (String prefix)
    {
        TrieNode current = root;

        for (char c : prefix.toCharArray())
        {
            int index = c -'a';

            if (current.children[index] == null)
                return false;
            current = current.children[index];
        }

        return true;
    }
}

