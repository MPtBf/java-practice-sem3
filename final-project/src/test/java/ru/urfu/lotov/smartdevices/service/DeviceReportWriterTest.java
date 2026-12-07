package ru.urfu.lotov.smartdevices.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ru.urfu.lotov.smartdevices.exception.ReportSaveException;
import ru.urfu.lotov.smartdevices.model.SmartDevice;
import ru.urfu.lotov.smartdevices.model.SmartKettle;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DeviceReportWriterTest {
    @TempDir
    Path directory;

    @Test
    void savesReportInUtf8() throws Exception {
        SmartDevice kettle = new SmartKettle(42, 1, 10, 1, "Bosch", LocalDate.of(2023, 6, 1));
        Path report = directory.resolve("report.txt");
        DeviceReportWriter.save(List.of(kettle), report);
        String content = Files.readString(report, StandardCharsets.UTF_8);
        assertTrue(content.contains("Отчёт об устройствах"));
        assertTrue(content.contains("serialNumber=42"));
        assertTrue(content.contains("Bosch"));
        assertTrue(content.contains("2023-06-01"));
    }

    @Test
    void wrapsIOExceptionWhenPathIsDirectory(){
        ReportSaveException exception = assertThrows(ReportSaveException.class,
                () -> DeviceReportWriter.save(List.of(), directory));
        assertInstanceOf(IOException.class, exception.getCause());
        assertTrue(exception.getMessage().contains(directory.toString()));
    }

    @Test
    void doesNotOverwriteExistingReport() throws IOException {
        Path report = directory.resolve("report.txt");
        Files.writeString(report, "existing", StandardCharsets.UTF_8);
        assertThrows(ReportSaveException.class, () -> DeviceReportWriter.save(List.of(), report));
        assertEquals("existing", Files.readString(report, StandardCharsets.UTF_8));
    }

    @Test
    void wrapsIOExceptionWhenParentDoesNotExist(){
        Path report = directory.resolve("missing").resolve("report.txt");
        ReportSaveException exception = assertThrows(ReportSaveException.class,
                () -> DeviceReportWriter.save(List.of(), report));
        assertInstanceOf(IOException.class, exception.getCause());
    }
}
