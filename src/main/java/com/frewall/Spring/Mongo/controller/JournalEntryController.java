package com.frewall.Spring.Mongo.controller;

import com.frewall.Spring.Mongo.entity.JournalEntry;
import com.frewall.Spring.Mongo.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {
    private final JournalEntryService journalEntryService;

    public JournalEntryController(JournalEntryService journalEntryService) {
        this.journalEntryService = journalEntryService;
    }

    @PostMapping
    public ResponseEntity<JournalEntry> saveJournalEntry(@RequestBody JournalEntry journalEntry) {
        journalEntry.setCreatedAt(LocalDateTime.now());
       return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(journalEntryService.saveJournalEntry(journalEntry));
    }

    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAllJournalEntries() {
        return ResponseEntity.ok(journalEntryService.getAllJournalEntries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JournalEntry> getJournalEntryById(@PathVariable ObjectId id) {
        return ResponseEntity.ok(journalEntryService.getJournalEntryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JournalEntry> updateJournalEntry(@PathVariable ObjectId id, @RequestBody JournalEntry journalEntry) {
        return ResponseEntity.ok(journalEntryService.updateJournalEntry(id, journalEntry));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJournalEntry(@PathVariable ObjectId id) {
        journalEntryService.deleteJournalEntry(id);
        return ResponseEntity.ok().build();
    }


}
