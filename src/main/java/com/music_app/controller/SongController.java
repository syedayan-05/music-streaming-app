package com.music_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/songs")
public class SongController {
    @GetMapping
    public String getAllSong(){
        return "List song of api --- under construction";
    }

    @GetMapping("/{id}")
    public String getSongById(@PathVariable Long id){
        return "song deatils for id:" +id;
    }

    @GetMapping("/{id}/stream")
    public String streamSong(@PathVariable Long id) {
        return "Streaming song with ID: " + id;
    }
}
