package org.example.PackageLoader;

import org.example.Package.Package;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PackageLoader {

  public List<Package> loadPackages() {

    List<Package> packages = new ArrayList<>();

    InputStream input = getClass().getClassLoader().getResourceAsStream("packages.csv");

    if (input == null) {
      throw new RuntimeException("File not found!");
    }

    try (BufferedReader reader = new BufferedReader(new InputStreamReader(input))) {

      String line;

      while ((line = reader.readLine()) != null) {

        if (!line.isBlank()) {
          String[] data = line.split(",");

          String location = data[0];
          int distance = Integer.parseInt(data[1]);
          int value = Integer.parseInt(data[2]);
          LocalDate date = LocalDate.parse(data[3]);

          Package p = new Package(location, distance, value, date);

          packages.add(p);
        }
      }

    } catch (IOException e) {
      System.out.println(e.getMessage());
    }

    return packages;
  }
}
