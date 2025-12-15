import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { TriviaComponent } from './app/trivia/trivia-component';

bootstrapApplication(TriviaComponent, appConfig)
  .catch((err) => console.error(err));
