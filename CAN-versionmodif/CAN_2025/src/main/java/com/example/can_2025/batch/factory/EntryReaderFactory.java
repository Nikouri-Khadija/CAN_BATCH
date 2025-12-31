package com.example.can_2025.batch.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.can_2025.batch.reader.JsonEntryReader;
import com.example.can_2025.batch.reader.XmlEntryReader;
import com.example.can_2025.model.dto.EntryDTO;
import org.springframework.batch.item.ItemReader;

@Component
public class EntryReaderFactory {

    @Autowired
    private JsonEntryReader jsonReader;

    @Autowired
    private XmlEntryReader xmlReader;

    public ItemReader<EntryDTO> getReader(String type) {
        if ("JSON".equalsIgnoreCase(type))
            return jsonReader;

        if ("XML".equalsIgnoreCase(type))
            return xmlReader.createReader();

        throw new IllegalArgumentException("Format non supporté : " + type);
    }
}
