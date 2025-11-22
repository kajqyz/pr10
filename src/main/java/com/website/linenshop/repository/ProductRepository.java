package com.website.linenshop.repository;

import com.website.linenshop.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
    @EntityGraph(attributePaths = {"brand", "category"})
    List<ProductEntity> findByProductTitleContainingIgnoreCase(String title);

    @Override
    @EntityGraph(attributePaths = {"brand", "category"})
    List<ProductEntity> findAll();

    @Override
    @EntityGraph(attributePaths = {"brand", "category"})
    Optional<ProductEntity> findById(Integer integer);

    @EntityGraph(attributePaths = {"brand", "category"})
    List<ProductEntity> findByCategory_NameIgnoreCase(String name);

    @Override
    @EntityGraph(attributePaths = {"brand", "category"})
    Page<ProductEntity> findAll(Pageable pageable);
}
