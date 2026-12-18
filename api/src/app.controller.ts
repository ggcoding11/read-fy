import { Controller, Get } from '@nestjs/common';
import { AppService } from './app.service.js';
import { HttpClient } from '@nestjs/http-client';

@Controller('/books')
export class AppController {
  constructor(
    private readonly appService: AppService,
    private readonly http: HttpClient,
  ) {}

  @Get()
  async getHello(): Promise<string> {
    const { data } = await this.http.get('/works/OL45804W.json');

    console.log(data);

    return this.appService.getHello();
  }
}
