package com.example.can_2025.batch.reader;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.EntryDTO;

@Component
public class XmlEntryReader {

    private final Jaxb2Marshaller marshaller;

    public XmlEntryReader() {
        this.marshaller = createMarshaller();
    }

    public ItemReader<EntryDTO> createReader() {
        return new StaxEventItemReaderBuilder<EntryDTO>()
                .name("xmlEntryReader")
                .resource(new ClassPathResource("data/entries.xml"))
                .addFragmentRootElements("spectatorEntry")
                .unmarshaller(marshaller)
                .build();
    }

    private Jaxb2Marshaller createMarshaller() {
        Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setClassesToBeBound(EntryDTO.class);
        return jaxb2Marshaller;
    }
}
