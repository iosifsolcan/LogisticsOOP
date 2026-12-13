import org.example.PackageLoader.PackageLoader;
import org.junit.jupiter.api.Test;
import org.example.Package.Package;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestingTotalPackageValue {
  @Test
  public void testTotalPackageValue() {

    PackageLoader loader = new PackageLoader();

    List<Package> packages = loader.loadPackages();

    int total = 0;

    for (Package p : packages) {
      total += p.getValue();
    }

    assertEquals(7481, total);
  }
}
