package com.group.libraryapp.domain.user;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByName(String name);

    // By 앞에 find(Optional), findAll(List<object>), exist(boolean), count(long) 등 사용 가능
    // By 뒤에 GreaterThan, GreaterThanEqual, LessThan, LessThanEqual, Between, StartWith, EndWith
    // And 나 Or로 조합 가능  ex) findAllByNameAndAge

    // List<User> findAllByAgeBetween(int startAge, int endAge);

}
