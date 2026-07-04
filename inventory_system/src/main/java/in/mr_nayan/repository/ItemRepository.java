package in.mr_nayan.repository;

import in.mr_nayan.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByQuantityLessThanEqual(Integer minimumStock);

}