import { TestBed } from '@angular/core/testing';
import {Question, TriviaService} from './trivia-service';
import {HttpTestingController, provideHttpClientTesting} from '@angular/common/http/testing';
import {provideHttpClient} from '@angular/common/http';

describe('TriviaService', () => {
  let service: TriviaService;
  let httpMock: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        TriviaService,
        provideHttpClient(),
        provideHttpClientTesting()
      ],
    });

    service = TestBed.inject(TriviaService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  afterEach(() => {
    httpMock.verify();
  });

  it('should fetch a question', () => {
    const mockQuestion: Question = { question: 'What is 1 + 1?', answers: ['1', '2', '3', '4'] };

    service.getQuestion().subscribe(question => {
      expect(question).toEqual(mockQuestion);
    })

    const req = httpMock.expectOne('http://localhost:8080/api/question');
    expect(req.request.method).toBe('GET');

    req.flush(mockQuestion);
  });

  it('should send answer and return boolean', () => {
    const question = 'What is 1 + 1?';
    const selectedAnswer = '2';

    service.checkAnswer(question, selectedAnswer).subscribe(result => {
      expect(result).toBeTruthy()
    });

    const req = httpMock.expectOne('http://localhost:8080/api/checkanswers');
    expect(req.request.method).toBe('POST');
    expect(req.request.body).toEqual({ question, answer: selectedAnswer });

    req.flush(true);
  });
});
