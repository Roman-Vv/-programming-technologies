package ru.vasiliev.myfirsttestappspringboot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class HelloController {

    //Пустые коллекции
    private ArrayList<String> list = new ArrayList<>();
    private HashMap<Integer, String> map = new HashMap<>();

    //Счетчик для ключей в HashMap
    private int id = 0;


    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    //Добавление в ArrayList
    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam(value = "s") String s) {
        list.add(s);
        return "Добавлено: " + s + ". Теперь элементов: " + list.size();
    }

    //Показ ArrayList
    @GetMapping("/show-array")
    public String showArrayList() {
        return "Содержимое ArrayList: " + list.toString();
    }

    //Добавление в HashMap
    @GetMapping("/update-map")
    public String updateHashMap(@RequestParam(value = "s") String s) {
        map.put(id, s); // Кладем по ключу id
        id = id + 1;    // Увеличиваем ключ для следующего раза
        return "Добавлено в Map: " + s + " с ключом " + (id - 1) + ". Всего элементов: " + map.size();
    }

    //Показ HashMap
    @GetMapping("/show-map")
    public String showHashMap() {
        String result = "Содержимое HashMap:\n";
        for (Integer key : map.keySet()) {
            result = result + "Ключ: " + key + " -> Значение: " + map.get(key) + "\n";
        }
        return result;
    }

    //Показ количества
    @GetMapping("/show-all-lenght")
    public String showAllLength() {
        return "В ArrayList элементов: " + list.size() + ", в HashMap элементов: " + map.size();
    }
}