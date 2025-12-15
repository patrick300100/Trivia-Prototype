import { ComponentFixture, TestBed } from '@angular/core/testing';
import { TriviaComponent } from './trivia-component';
import {TriviaService} from './trivia-service';
import { of } from 'rxjs';
import { vi } from 'vitest';

describe('TriviaComponent', () => {
  let component: TriviaComponent;
  let fixture: ComponentFixture<TriviaComponent>;

  const triviaServiceMock = { getQuestion: vi.fn(), checkAnswer: vi.fn() };

  beforeEach(async () => {
    triviaServiceMock.getQuestion.mockReturnValue(of({ question: 'What is 1 + 1?', answers: ['1', '2', '3', '4'] }));

    await TestBed.configureTestingModule({
      imports: [TriviaComponent],
      providers: [{ provide: TriviaService, useValue: triviaServiceMock }]
    }).compileComponents();

    fixture = TestBed.createComponent(TriviaComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should load question on init', () => {
    component.ngOnInit();

    expect(triviaServiceMock.getQuestion).toHaveBeenCalled();
    expect(component.question()).toBe('What is 1 + 1?');
    expect(component.answers()).toEqual(['1', '2', '3', '4']);
  });

  it('should reset state when loading next question', () => {
    //First, we mock behavior that user selected an answer
    component.selectedAnswer = '2';
    component.resultMessage.set('Correct!');

    //Mocking the next question
    triviaServiceMock.getQuestion.mockReturnValue(of({ question: 'What is 2 + 2?', answers: ['4', '6', '8', '-4'] }));

    component.loadQuestion();

    expect(component.selectedAnswer).toBeNull();
    expect(component.resultMessage()).toBe('');
    expect(component.question()).toBe('What is 2 + 2?');
    expect(component.answers()).toEqual(['4', '6', '8', '-4']);
  });

  it('should set selected answer', () => {
    component.selectAnswer('2');

    expect(component.selectedAnswer).toBe('2');
  });

  it('should show "Correct!" when answer is correct', () => {
    triviaServiceMock.checkAnswer.mockReturnValue(of(true))

    component.selectedAnswer = '2';
    component.check();

    expect(triviaServiceMock.checkAnswer).toHaveBeenCalledWith('What is 1 + 1?', '2');
    expect(component.resultMessage()).toBe('Correct!');
  });

  it('should show "Wrong!" when answer is incorrect', () => {
    triviaServiceMock.checkAnswer.mockReturnValue(of(false));

    component.selectedAnswer = '3';
    component.check();

    expect(triviaServiceMock.checkAnswer).toHaveBeenCalledWith('What is 1 + 1?', '3');
    expect(component.resultMessage()).toBe('Wrong!');
  });
});
