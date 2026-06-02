package com.example.springjpa.config

import com.example.springjpa.adapter.out.mock.DishMockRepository
import com.example.springjpa.adapter.out.mock.UserMockRepository
import com.example.springjpa.application.port.DishRepositoryPort
import com.example.springjpa.application.port.UserRepositoryPort
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile

@Configuration
class AppConfig {

    @Bean
    @Profile("mock")
    fun userMockRepository(): UserRepositoryPort {
        return UserMockRepository()
    }

    @Bean
    @Profile("mock")
    fun dishMockRepository(): DishRepositoryPort {
        return DishMockRepository()
    }
}
