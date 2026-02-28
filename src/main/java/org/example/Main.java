package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Question> history = new ArrayList<>();

        history.add(new Question("Who was the first Emperor of the Maurya Empire?", new String[]{"Ashoka", "Chandragupta Maurya", "Bindusara", "Harsha"}, 1));
        history.add(new Question("In which year did the First War of Indian Independence take place?", new String[]{"1857", "1757", "1947", "1885"}, 0));
        history.add(new Question("Who was known as the 'Iron Man of India'?", new String[]{"Bhagat Singh", "Jawaharlal Nehru", "Sardar Vallabhbhai Patel", "Subhas Chandra Bose"}, 2));
        history.add(new Question("The Indus Valley Civilization flourished around which river?", new String[]{"Ganga", "Yamuna", "Indus", "Brahmaputra"}, 2));
        history.add(new Question("Who was the founder of the Mughal Empire in India?", new String[]{"Akbar", "Humayun", "Babur", "Shah Jahan"}, 2));
        history.add(new Question("Which movement was started by Mahatma Gandhi in 1942?", new String[]{"Non-Cooperation", "Civil Disobedience", "Quit India Movement", "Khilafat Movement"}, 2));
        history.add(new Question("Who was the first woman ruler of the Delhi Sultanate?", new String[]{"Rani Laxmibai", "Razia Sultana", "Nur Jahan", "Chand Bibi"}, 1));
        history.add(new Question("The famous 'Dandi March' was related to which issue?", new String[]{"Land tax", "Salt tax", "Indigo farming", "Textile mills"}, 1));
        history.add(new Question("Which king is famous for the Kalinga War and adopting Buddhism?", new String[]{"Samudragupta", "Ashoka", "Kanishka", "Raja Raja Chola"}, 1));
        history.add(new Question("Who wrote the 'Discovery of India'?", new String[]{"Mahatma Gandhi", "Bal Gangadhar Tilak", "Jawaharlal Nehru", "Dr. B.R. Ambedkar"}, 2));

        Quiz myQuiz = new Quiz(history);
        myQuiz.start();
    }
}