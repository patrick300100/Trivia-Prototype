import {Component, OnInit, signal} from '@angular/core';
import { TriviaService } from './trivia-service';

@Component({
  selector: 'app-trivia',
  templateUrl: './trivia.html',
  styleUrl: './trivia.css',
})
export class TriviaComponent implements OnInit {
  question = signal('')
  answers = signal<string[]>([]);
  selectedAnswer: string | null = null;
  resultMessage = signal('');

  constructor(private triviaService: TriviaService) {}

  ngOnInit() {
    this.loadQuestion();
  }

  loadQuestion() {
    this.resultMessage.set('')
    this.selectedAnswer = null;

    this.triviaService.getQuestion().subscribe(data => {
      this.question.set(data.question)
      this.answers.set(data.answers)
    });
  }

  selectAnswer(answer: string) {
    this.selectedAnswer = answer;
  }

  check() {
    this.triviaService.checkAnswer(this.question(), this.selectedAnswer!).subscribe(isCorrect => {
        this.resultMessage.set(isCorrect ? 'Correct!' : 'Wrong!');
    });
  }
}
