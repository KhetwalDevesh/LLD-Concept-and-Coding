package BookMyShow2.entities;

import java.util.List;

import BookMyShow2.entities.Screen;
import BookMyShow2.enums.City;

public class Theatre {
    private final String id;
    private final String name;
    private final City city;
    private List<Screen>screens;

    public Theatre(String id, String name, City city, List<Screen>screens){
        this.id = id;
        this.name = name;
        this.city = city;
        this.screens = screens;
    }

    public City getCity(){
        return city;
    }

    public String getName(){
        return name;
    }

    public List<Screen>getScreens(){
        return screens;
    }
}
