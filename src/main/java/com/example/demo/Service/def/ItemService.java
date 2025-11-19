package com.example.demo.Service.def;

import com.example.demo.dto.ItemDTO;
import com.example.demo.Model.Item;
import java.util.List;

public interface ItemService {
    Item createItem(ItemDTO itemDTO);
    List<Item> getAllItems();
    Item getItemById(Long id);
}
