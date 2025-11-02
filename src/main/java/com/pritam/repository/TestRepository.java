package com.pritam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pritam.entity.TestEntity;

public interface TestRepository extends JpaRepository<TestEntity, Long>{

}
