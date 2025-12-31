package com.example.can_2025.batch.reader;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.xml.builder.StaxEventItemReaderBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Component;

import com.example.can_2025.model.dto.SpectatorDTO;

@Component
public class XmlSpectatorReader {

    private final Jaxb2Marshaller marshaller;

    public XmlSpectatorReader() {
        this.marshaller = createMarshaller();
    }

    public ItemReader<SpectatorDTO> createReader() {
        return new StaxEventItemReaderBuilder<SpectatorDTO>()
                .name("xmlSpectatorReader")
                .resource(new ClassPathResource("data/spectators.xml"))
                .addFragmentRootElements("spectatorEntry")
                .unmarshaller(marshaller)
                .build();
    }

    private Jaxb2Marshaller createMarshaller() {
        Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setClassesToBeBound(SpectatorDTO.class);
        return jaxb2Marshaller;
    }
}