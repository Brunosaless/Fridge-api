package de.java10x.Fridge.Service;

import de.java10x.Fridge.Repository.FoodRepository;
import de.java10x.Fridge.moodel.Food;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private  final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }
    // listar
    public List<Food> getAll() {return foodRepository.findAll();}

    //criar
    public Food save(Food food){ return foodRepository.save(food);}

    //deletar
    public  void delete(Long id){foodRepository.deleteById(id);}

}
