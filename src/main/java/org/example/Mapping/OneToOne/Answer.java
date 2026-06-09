package org.example.Mapping.OneToOne;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Answer {
    @Id
    private int answer_id;
    String answer;
    @OneToOne(mappedBy="answer")
    private Question question;
    public Answer(int answer_id, String answer,Question question) {
        this.answer_id = answer_id;
        this.answer = answer;
        this.question=question;
    }

    public Answer() {
    }

    public int getAnswer_id() {
        return answer_id;
    }

    public void setAnswer_id(int answer_id) {
        this.answer_id = answer_id;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public Question getQuestion() {
        return question;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    @Override
    public String toString() {
        return "Ans: "+this.answer;
    }
}
