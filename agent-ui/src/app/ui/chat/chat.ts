import { HttpClient, HttpDownloadProgressEvent, HttpEventType } from '@angular/common/http';
import { Component, signal, Signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { MarkdownModule } from 'ngx-markdown';

@Component({
  selector: 'app-chat',
  standalone: true,
  imports: [FormsModule, MarkdownModule],
  templateUrl: './chat.html',
  styleUrl: './chat.css',
})
export class Chat {
  query = signal('');
  response = signal<any | null>(null);
  progressBar: Boolean = false;

  constructor(private http: HttpClient) {}

  askAgent() {
    this.progressBar = true;
    this.response.set('');
    this.http
      .get('http://localhost:8083/askAgent?query=' + this.query(), {
        responseType: 'text',
        observe: 'events',
        reportProgress: true,
      })
      .subscribe({
        next: (evt) => {
          if (evt.type === HttpEventType.DownloadProgress)
            this.response.set((evt as HttpDownloadProgressEvent).partialText);
        },
        error: (err) => {
          console.log(err);
        },
        complete: () => {
          this.progressBar = false;
        },
      });
  }
}
