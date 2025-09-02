package com.frewall.Spring.Mongo.service;

import com.frewall.Spring.Mongo.entity.JournalEntry;
import com.frewall.Spring.Mongo.repository.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JournalEntryService {
    private final JournalEntryRepo journalEntryRepo;

    public JournalEntryService(JournalEntryRepo journalEntryRepo) {
        this.journalEntryRepo = journalEntryRepo;
    }

    public JournalEntry saveJournalEntry(JournalEntry journalEntry) {
        return journalEntryRepo.save(journalEntry);
    }


    public List<JournalEntry> getAllJournalEntries() {
        return journalEntryRepo.findAll();
    }

    public JournalEntry getJournalEntryById(ObjectId id) {
        return journalEntryRepo.findById(id).orElse(null);
    }

    public JournalEntry updateJournalEntry(ObjectId id, JournalEntry journalEntry) {
        JournalEntry existingJournalEntry = journalEntryRepo.findById(id).orElse(null);
        if (existingJournalEntry != null) {
            existingJournalEntry.setTitle(journalEntry.getTitle() != null && !journalEntry.getTitle().isEmpty() ? journalEntry.getTitle() : existingJournalEntry.getTitle());
            existingJournalEntry.setContent(journalEntry.getContent() != null && !journalEntry.getContent().isEmpty() ? journalEntry.getContent() : existingJournalEntry.getContent());
             journalEntryRepo.save(existingJournalEntry);
        }
        return existingJournalEntry;
    }

    public void deleteJournalEntry(ObjectId id) {
        journalEntryRepo.deleteById(id);
    }
}
