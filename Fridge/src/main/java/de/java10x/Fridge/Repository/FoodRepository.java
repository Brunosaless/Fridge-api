package de.java10x.Fridge.Repository;

import de.java10x.Fridge.moodel.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoodRepository extends JpaRepository<Food, Long > {






}
