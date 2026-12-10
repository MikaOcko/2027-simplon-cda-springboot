package fr.simplon.domedespuys.repository;

import fr.simplon.domedespuys.entity.Brand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {

    @Override
    Page<Brand> findAll(Pageable pageable);

    // SELECT b.* FROM brand WHERE b.slug = ?
    Optional<Brand> findBySlug(String slug);
}

