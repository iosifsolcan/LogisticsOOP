import org.example.PackageLoader.PackageLoader;
import org.junit.jupiter.api.Test;
import org.example.Package.Package;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class PackageLoaderTest {

  @Test
  public void testLoadPackages() {

    PackageLoader loader = new PackageLoader();

    List<Package> packages = loader.loadPackages();

    assertNotNull(packages);
    assertEquals(27, packages.size());
  }
    }