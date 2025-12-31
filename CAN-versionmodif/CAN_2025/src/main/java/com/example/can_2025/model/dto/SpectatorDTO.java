package com.example.can_2025.model.dto;

import java.time.LocalDateTime;

import com.example.can_2025.batch.config.LocalDateTimeAdapter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement(name = "spectatorEntry")
@XmlAccessorType(XmlAccessType.FIELD)
public class SpectatorDTO {

    private String spectatorId;
    private String matchId;

    @XmlJavaTypeAdapter(LocalDateTimeAdapter.class)
    private LocalDateTime entryTime;

    private String gate;
    private String ticketNumber;
    private Integer age;
    private String nationality;
    private String ticketType;
    private String tribune;
    private String bloc;
    private Integer rang;
    private Integer siege;
}