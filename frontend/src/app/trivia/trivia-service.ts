import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Question {
  question: string;
  answers: string[];
}

@Injectable({
  providedIn: 'root',
})
export class TriviaService {
  private api = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getQuestion(): Observable<Question> {
    return this.http.get<Question>(`${this.api}/question`);
  }

  checkAnswer(question: string, answer: string): Observable<boolean> {
    return this.http.post<boolean>(`${this.api}/checkanswers`, { question, answer });
  }
}
