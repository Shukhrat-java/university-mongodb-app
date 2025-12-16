package com.example.university.repository;

import com.example.university.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // Стандартные методы CRUD уже есть

    // Кастомные методы поиска
    List<User> findByName(String name);

    List<User> findByEmail(String email);

    List<User> findByAgeGreaterThan(int age);

    List<User> findByAgeBetween(int minAge, int maxAge);

    // Пример с кастомным запросом
    @Query("{ 'name' : { $regex: ?0, $options: 'i' } }")
    List<User> findByNameRegex(String regex);
}