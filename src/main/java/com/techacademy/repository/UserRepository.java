package com.techacademy.repository;
//データベースにアクセスするクラス（MYSQL
import org.springframework.data.jpa.repository.JpaRepository;

import com.techacademy.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}