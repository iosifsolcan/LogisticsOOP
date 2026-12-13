import org.example.PackageLoader.PackageLoader;
import org.junit.jupiter.api.Test;
import org.example.Package.Package;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestingPackageData {
  @Test
  public void testPackageData() {

    PackageLoader loader = new PackageLoader();

    List<Package> packages = loader.loadPackages();

    Package first = packages.get(0);

    assertEquals("Apahida", first.getTargetLocation());
    assertEquals(15, first.getDistance());
    assertEquals(100, first.getValue());
    assertEquals(java.time.LocalDate.parse("2017-09-01"), first.getDeliveryDate());
  }
}
