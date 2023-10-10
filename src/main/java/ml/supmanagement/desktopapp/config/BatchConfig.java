package ml.supmanagement.desktopapp.config;

import javafx.application.Platform;
import ml.supmanagement.desktopapp.model.AppUtil;
import ml.supmanagement.desktopapp.model.Computer;
import ml.supmanagement.desktopapp.model.ComputerRepository;
import ml.supmanagement.desktopapp.model.ComputerService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.task.SimpleAsyncTaskExecutor;
import org.springframework.core.task.TaskExecutor;

import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Configuration
@EnableBatchProcessing
public class BatchConfig {
    @Autowired
    private JobBuilderFactory jobBuilderFactory;
    @Autowired
    private StepBuilderFactory stepBuilderFactory;
/*    @Autowired
    private ItemReader<Computer> computerReader;
    @Autowired
    private ItemProcessor<Computer, Computer> computerProcessor;*/
/*    @Autowired
    private ItemWriter<Computer> computerWriter;*/
//    @Autowired
    private final ComputerService computerService;
    /*@Autowired
    private ComputerRepository computerRepository;*/
/*    @Autowired
    private JobRepository jobRepository;*/

    @Autowired
    public BatchConfig(@Lazy ComputerService computerService) {
        this.computerService = computerService;
    }

    @Bean
    public Job computerJob(FlatFileItemReader<Computer> computerReader, ComputerProcessor computerProcessor) {
        Step step = stepBuilderFactory.get("computerStep")
                .<Computer, Computer>chunk(10)
                .reader(computerReader)
                .processor(computerProcessor)
                .writer(computerWriter())
//                .taskExecutor(taskExecutor())
                .build();
        return jobBuilderFactory.get("computerJob")
                .incrementer(new RunIdIncrementer())
                .listener(jobExecutionListener())
                .start(step)
                .build();
    }

    @Bean
    public JobExecutionListener jobExecutionListener() {
        return new JobExecutionListener() {
            @Autowired
            private ComputerProcessor computerProcessor;
            @Override
            public void beforeJob(JobExecution jobExecution) {
                System.out.println("Starting status: " + jobExecution.getStatus());
                Platform.runLater(() -> AppUtil.getStockController().getProgressSpinImport().setProgress(0));
            }

            @Override
            public void afterJob(JobExecution jobExecution) {
                int count = computerProcessor.getProcessedCount()+1000;
                for (int i = 0; i < count; i++) {
                    double progress = (i + 1d) / count;
                    Platform.runLater(() -> AppUtil.getStockController().getProgressSpinImport().setProgress(progress));
                }
                System.out.println("Ending status: " + jobExecution.getStatus());
            }
        };
    }

/*
    @Bean
    public Step step(@Value("#{jobParameters['fullPathFileName']}") String pathToFile) {
        return stepBuilderFactory.get("ETL-Computer-step")
                .<Computer, Computer>chunk(100)
                .reader(computerReader(pathToFile))
                .processor(computerProcessor())
                .writer(computerWriter())
                .build();
    }*/

    /*@Bean
    public ItemReader<Computer> computerItemReader() {
        return null;
    }*/

   /* @Bean
    public ItemProcessor<Computer, Computer> computerProcessor() {
        return new ItemProcessor<Computer, Computer>() {
            private AtomicInteger processedCount = new AtomicInteger(0);
//            private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            @Override
            public Computer process(Computer computer) throws Exception {
                computer.setSerialNumber(computer.getSerialNumber().trim());
                computer.setMark(computer.getMark().trim());
                computer.setPrice((long) computer.getPrice());
                processedCount.incrementAndGet();
                return computer;
            }

            public int getProcessedCount() {
                return processedCount.get();
            }
        };
    }*/

    @Bean
    public ItemWriter<Computer> computerWriter() {
        return new ItemWriter<Computer>() {
            @Override
            public void write(List<? extends Computer> list) throws Exception {
//                computerRepository.saveAll(list);
                computerService.addAllComputers(list);
            }
        };
    }

    @Bean
    @StepScope
    public FlatFileItemReader<Computer> computerReader(@Value("#{jobParameters['fullPathFileName']}") String pathToFile) {
        FlatFileItemReader<Computer> fileItemReader = new FlatFileItemReader<>();
        fileItemReader.setName("CSV-READER");
        fileItemReader.setLinesToSkip(1);
        fileItemReader.setResource(new FileSystemResource(new File(pathToFile)));
//        fileItemReader.setResource(new ClassPathResource("computers.csv"));
        fileItemReader.setLineMapper(lineMapper());
        return fileItemReader;
    }

    @Bean
    public LineMapper<Computer> lineMapper() {
        DefaultLineMapper<Computer> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
        lineTokenizer.setDelimiter(";");
        lineTokenizer.setStrict(false);
        lineTokenizer.setNames("serialNumber", "mark", "description", "price");
        lineMapper.setLineTokenizer(lineTokenizer);
        BeanWrapperFieldSetMapper<Computer> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(Computer.class);
        lineMapper.setFieldSetMapper(fieldSetMapper);
        return lineMapper;
    }

   /* @Bean
    public TaskExecutor taskExecutor() {
        SimpleAsyncTaskExecutor asyncTaskExecutor = new SimpleAsyncTaskExecutor();
        asyncTaskExecutor.setConcurrencyLimit(5);
        return taskExecutor();
    }*/
}
