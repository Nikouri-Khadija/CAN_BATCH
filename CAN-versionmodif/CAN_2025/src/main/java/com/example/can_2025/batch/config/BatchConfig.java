package com.example.can_2025.batch.config;

import com.example.can_2025.batch.factory.EntryReaderFactory;
import com.example.can_2025.batch.factory.SpectatorReaderFactory;
import com.example.can_2025.batch.processor.EntryProcessor;
import com.example.can_2025.batch.processor.SpectatorProcessor;
import com.example.can_2025.batch.processor.StatisticProcessor;
import com.example.can_2025.batch.reader.StatisticReader;
import com.example.can_2025.batch.writer.EntryWriter;
import com.example.can_2025.batch.writer.SpectatorWriter;
import com.example.can_2025.batch.writer.StatisticWriter;
import com.example.can_2025.model.dto.EntryDTO;
import com.example.can_2025.model.dto.SpectatorDTO;
import com.example.can_2025.model.dto.StatisticDTO;
import com.example.can_2025.model.entity.Entry;
import com.example.can_2025.model.entity.Spectator;
import com.example.can_2025.model.entity.Statistic;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.validator.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager transactionManager;

    // Factories
    @Autowired
    private SpectatorReaderFactory spectatorReaderFactory;

    @Autowired
    private EntryReaderFactory entryReaderFactory;

    // Readers
    @Autowired
    private StatisticReader statisticReader;

    // Processors
    @Autowired
    private SpectatorProcessor spectatorProcessor;

    @Autowired
    private EntryProcessor entryProcessor;

    @Autowired
    private StatisticProcessor statisticProcessor;

    // Writers
    @Autowired
    private SpectatorWriter spectatorWriter;

    @Autowired
    private EntryWriter entryWriter;

    @Autowired
    private StatisticWriter statisticWriter;

    public BatchConfig(JobRepository jobRepository,
                       PlatformTransactionManager transactionManager) {
        this.jobRepository = jobRepository;
        this.transactionManager = transactionManager;
    }

    //  SPECTATOR

    @Bean
    @StepScope
    public ItemReader<SpectatorDTO> spectatorReader(
            @Value("#{jobParameters['fileType'] ?: 'JSON'}") String fileType) {
        return spectatorReaderFactory.getReader(fileType);
    }

    @Bean
    public Step spectatorStep(ItemReader<SpectatorDTO> spectatorReader) {
        return new StepBuilder("spectatorStep", jobRepository)
                .<SpectatorDTO, Spectator>chunk(5, transactionManager)
                .reader(spectatorReader)
                .processor(spectatorProcessor)
                .writer(spectatorWriter)
                .faultTolerant()
                .retryLimit(3)
                .retry(ValidationException.class)
                .skipLimit(2)
                .skip(ValidationException.class)
                .build();
    }

    // ENTRY

    @Bean
    @StepScope
    public ItemReader<EntryDTO> entryReader(
            @Value("#{jobParameters['fileType'] ?: 'JSON'}") String fileType) {
        return entryReaderFactory.getReader(fileType);
    }

    @Bean
    public Step entryStep(ItemReader<EntryDTO> entryReader) {
        return new StepBuilder("entryStep", jobRepository)
                .<EntryDTO, Entry>chunk(5, transactionManager)
                .reader(entryReader)
                .processor(entryProcessor)
                .writer(entryWriter)
                .faultTolerant()
                .retryLimit(3)
                .retry(ValidationException.class)
                .skipLimit(2)
                .skip(ValidationException.class)
                .build();
    }



    @Bean
    public Step statisticStep() {
        return new StepBuilder("statisticStep", jobRepository)
                .<StatisticDTO, Statistic>chunk(5, transactionManager)
                .reader(statisticReader)
                .processor(statisticProcessor)
                .writer(statisticWriter)
                .faultTolerant()
                .retryLimit(3)
                .retry(ValidationException.class)
                .skipLimit(2)
                .skip(ValidationException.class)
                .build();
    }

    // ===================== JOB =====================

    @Bean
    public Job can2025Job(Step spectatorStep,
                          Step entryStep,
                          Step statisticStep) {
        return new JobBuilder("can2025Job", jobRepository)
                .start(spectatorStep)
                .next(entryStep)
                .next(statisticStep)
                .build();
    }
}
