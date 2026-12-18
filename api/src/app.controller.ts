import { BadRequestException, Controller, Get, Param } from '@nestjs/common';
import { AppService } from './app.service.js';
import { HttpClient } from '@nestjs/http-client';

@Controller('/books')
export class AppController {
  constructor(
    private readonly appService: AppService,
    private readonly http: HttpClient,
  ) {}

  @Get(':id')
  async findById(@Param('id') id: string): Promise<any> {
    const response: any = await this.http.get(`/works/${id}.json`);

    if (response.status != 200) {
      throw new BadRequestException('A api externa deu um erro!');
    }

    return response.data;
  }
}
