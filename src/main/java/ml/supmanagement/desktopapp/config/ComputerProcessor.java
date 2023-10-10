package ml.supmanagement.desktopapp.config;

import ml.supmanagement.desktopapp.model.Computer;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
public class ComputerProcessor implements ItemProcessor<Computer, Computer> {
    private final AtomicInteger processedCount = new AtomicInteger(0);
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
}
