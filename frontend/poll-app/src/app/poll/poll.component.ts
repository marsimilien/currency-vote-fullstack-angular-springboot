import { Component, OnInit, signal } from '@angular/core';
import { PollService } from '../poll.service';
import { Poll } from '../poll.models';
import { FormsModule } from '@angular/forms';


@Component({
  selector: 'app-poll',
  styleUrl: './poll.css',
  templateUrl: './poll.html',
  imports: [ FormsModule]
})
export class PollComponent implements OnInit {
  //polls type is observable 
  polls: Poll[] = [];
  isLoading = signal(true);
  errorMessage = signal<string | null>(null);
  currencyAmount: number = 0;

  constructor(private pollService: PollService) { }


  ngOnInit(): void {
    this.loadPolls();
  }

  loadPolls(): void {
    this.isLoading.set(true);
    this.errorMessage.set(null);

    this.pollService.getPolls().subscribe({
      next: (polls) => {
        this.polls = polls;
        this.isLoading.set(false);
        console.log('Polls loaded successfully:', polls);
      },
      error: (error: unknown) => {
        console.error('Failed to load polls:', error);
        this.errorMessage.set('Unable to load polls. Check that the API server is running.');
        this.isLoading.set(false);
      },
    });
    
    
  }
  
  submitCurrency(): void {
    if (this.currencyAmount > 0) {
      this.pollService.postCurrency(this.currencyAmount).subscribe({
        next: (response) => {
          console.log('Currency posted successfully:', response);
          this.loadPolls(); // Reload polls after posting currency
        },
        error: (error: unknown) => {
          console.error('Failed to post currency:', error);
          this.errorMessage.set('Unable to post currency. Check that the API server is running.');
        },
      });
    } else {
      this.errorMessage.set('Please enter a valid amount of money.');
    }
  }
}
