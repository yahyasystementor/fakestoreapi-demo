package systementor.fakestoreapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import systementor.fakestoreapi.model.Root;

@Repository
public interface ProductRepository extends JpaRepository<Root, Integer> {
}
