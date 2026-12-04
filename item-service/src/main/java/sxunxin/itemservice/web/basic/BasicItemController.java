package sxunxin.itemservice.web.basic;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import sxunxin.itemservice.domain.item.Item;
import sxunxin.itemservice.domain.item.ItemRepository;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
@RequestMapping("/basic/items")
@RequiredArgsConstructor 
public class BasicItemController {
    
    private final ItemRepository itemRepository;

    @GetMapping
    public String items(Model model) {
        List<Item> items = itemRepository.findAll();
        model.addAttribute("items", items);
        return "basic/items";
    }
    
    /**
     * 테스트용 데이터 추가 
     */
    @PostConstruct 
    public void init() {
        itemRepository.save(new Item("itemA", 10000, 10));
        itemRepository.save(new Item("itemB", 20000, 20));
    }

}
