package fr.simplon.domedespuys.repository;

import fr.simplon.domedespuys.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    @Override
    Page<Order> findAll(Pageable pageable);

    Optional<Order> findByNumber(String number);
}
