package data;

import model.Item;

import java.util.List;

public interface Searchable {
    List<Item> searchByName(String keyword);
}
