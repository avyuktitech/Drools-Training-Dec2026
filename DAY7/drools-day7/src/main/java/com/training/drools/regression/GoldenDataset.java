package com.training.drools.regression;

import com.training.drools.model.LoanApplication;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class GoldenDataset {

    public record Golden(int id, int age, double income, int creditScore, double amount,
                         boolean employed, String decision, String reason, double rate) {
        public LoanApplication toApplication() {
            return new LoanApplication(id, age, income, creditScore, amount, employed);
        }
    }

    public static List<Golden> load(Path csv) {
        try (var lines = Files.lines(csv)) {
            return lines.skip(1).filter(l -> !l.isBlank()).map(GoldenDataset::parse).toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private static Golden parse(String line) {
        String[] c = line.split(",");
        return new Golden(Integer.parseInt(c[0]), Integer.parseInt(c[1]),
                Double.parseDouble(c[2]), Integer.parseInt(c[3]), Double.parseDouble(c[4]),
                Boolean.parseBoolean(c[5]), c[6], c[7], Double.parseDouble(c[8]));
    }

    private GoldenDataset() {}
}