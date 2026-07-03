package org.example.urlshortener.repository;

import org.example.urlshortener.entity.Click;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickRepository extends JpaRepository<Click, Long> {
}