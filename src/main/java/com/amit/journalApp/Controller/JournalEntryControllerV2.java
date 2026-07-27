package com.amit.journalApp.Controller;

import com.amit.journalApp.entity.JournalEntry;
import com.amit.journalApp.entity.User;
import com.amit.journalApp.service.JournalEntryService;
import com.amit.journalApp.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/journal")
public class JournalEntryControllerV2 {

    @Autowired
    private JournalEntryService journalEntryService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String username) {
        User user = userService.findByUsername(username);
        List<JournalEntry> all = user.getJournalEntries();
        if(all != null && !all.isEmpty()) {
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @PostMapping("{userName}")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry, @PathVariable String username) {
        try {
            User user = userService.findByUsername(username);
            journalEntryService.saveEntry( myEntry ,username);
            return new ResponseEntity<>(myEntry,HttpStatus.CREATED);
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

    }

    @GetMapping("id/{myID}")
    public ResponseEntity<JournalEntry> getEntryById(@PathVariable ObjectId myID) {
        Optional<JournalEntry> journalEntry = journalEntryService.getEntryById(myID);
        if(journalEntry.isPresent()) {
            return new ResponseEntity<>(journalEntry.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("id/{id}")
    public boolean  deleteEntryById(@PathVariable ObjectId id) {
         journalEntryService.deleteById(id);
        return true;
    }

//    @PutMapping("id/{id}")
//    public JournalEntry updateEntry(@PathVariable ObjectId id,@RequestBody JournalEntry newEntry) {
//        JournalEntry old = journalEntryService.getEntryById(id).orElse(null);
//        if(old != null) {
//            old.setTitle(newEntry.getTitle() !=null && !newEntry.getTitle().equals("") ? newEntry.getTitle(): old.getTitle());
//            old.setContent(newEntry.getContent() !=null && !newEntry.getContent().equals("") ? newEntry.getContent(): old.getContent());
//        }
//        journalEntryService.saveEntry(old, user);
//        return old;
//    }
}
