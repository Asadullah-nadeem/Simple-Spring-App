package org.example.springbootrandomquotes.service;


import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class QuoteService {
    private final List<String> quotes = List.of(
            "Success is not final, failure is not fatal: It is the courage to continue that counts.",
            "Do it now. Sometimes 'later' becomes 'never'.",
            "Dream big. Work hard. Stay humble.",
            "Don't watch the clock; do what it does. Keep going.",
            "The best way to get started is to quit talking and begin doing.",
            "Opportunities don't happen. You create them.",
            "Great things never come from comfort zones.",
            "Push yourself, because no one else is going to do it for you.",
            "Failure is not the opposite of success; it's part of success.",
            "Small progress is still progress.",
            "Code is like humor. When you have to explain it, it’s bad.",
            "First, solve the problem. Then, write the code.",
            "Experience is the name everyone gives to their mistakes.",
            "Sometimes it pays to stay in bed on Monday, rather than spending the rest of the week debugging Monday’s code.",
            "Talk is cheap. Show me the code. – Linus Torvalds",
            "Any fool can write code that a computer can understand. Good programmers write code that humans can understand. – Martin Fowler",
            "Simplicity is the soul of efficiency.",
            "Before software can be reusable it first has to be usable.",
            "I'm not lazy, I'm just on energy-saving mode.",
            "I would love to change the world, but they won’t give me the source code.",
            "There are only 10 types of people in the world: those who understand binary and those who don’t.",
            "A user interface is like a joke. If you have to explain it, it’s not that good.",
            "I don’t always test my code, but when I do, I do it in production."
    );
    private  final Random random = new Random();
    public String getRandomQute(){
        return quotes.get(random.nextInt(quotes.size()));
    }
}