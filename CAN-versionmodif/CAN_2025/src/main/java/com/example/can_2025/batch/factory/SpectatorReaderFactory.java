package com.example.can_2025.batch.factory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.can_2025.batch.reader.JsonSpectatorReader;
import com.example.can_2025.batch.reader.XmlSpectatorReader;

import com.example.can_2025.model.dto.SpectatorDTO;
import org.springframework.batch.item.ItemReader;

@Component
public class SpectatorReaderFactory {

    @Autowired
    private JsonSpectatorReader jsonReader;

    @Autowired
    private XmlSpectatorReader xmlReader;

    public ItemReader<SpectatorDTO> getReader(String type) {

        if ("JSON".equalsIgnoreCase(type))
            return jsonReader;  // JSONReader déjà un ItemReader

        if ("XML".equalsIgnoreCase(type))
            return xmlReader.createReader();  // XMLReader doit créer son reader

        throw new IllegalArgumentException("Format non supporté : " + type);
    }
}
