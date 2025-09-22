package ru.zaharov.lab1SpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    private ArrayList<String> arrayList = null;
    private HashMap<Integer, String> hashMap = null;

    private int counter = 1;

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    @GetMapping("/update-array")
    public String updateArrayList(@RequestParam String s) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            arrayList.add(s);
            return "Элемент " + s + " добавлен в новый массив";
        } else {
            arrayList.add(s);
            return s + " добавлено в массив";
        }
    }

    @GetMapping("/show-array")
    public ArrayList<String> showArrayList() {
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    @GetMapping("/update-map")
    public  String updateHashMap(@RequestParam String s) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
            hashMap.put(counter, s);
            counter++;
            return "Элемент " + s + " добавлен в новый hashMap";
        } else {
            hashMap.put(counter, s);
            counter++;
            return "Элемент " + s + " доабвлен в hashMap";
        }
    }

    @GetMapping("/show-map")
    public Map<Integer, String> showHashMap() {
        return hashMap != null ? hashMap : new HashMap<>();
    }

    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        return "Кол-во элементов в hashMap " + hashMap.size() + "\nКол-во элементов в arrayList " + arrayList.size();
    }
}
