import { Module } from '@nestjs/common';
import { AppController } from './app.controller.js';
import { AppService } from './app.service.js';
import { ConfigModule } from '@nestjs/config';
import { HttpClientModule } from '@nestjs/http-client';

@Module({
  imports: [
    ConfigModule.forRoot(),
    HttpClientModule.register({
      baseUrl: process.env.API_URL,
      timeout: '5s',
    }),
  ],
  controllers: [AppController],
  providers: [AppService],
})
export class AppModule {}
