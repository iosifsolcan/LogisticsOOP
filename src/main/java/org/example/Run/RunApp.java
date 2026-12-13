package org.example.Run;

import org.example.Delivery.Delivery;
import org.example.Package.Package;
import org.example.PackageLoader.PackageLoader;

import java.util.List;

public class RunApp {
  private List<Package> packages;

  public void runApp() {
    PackageLoader loader = new PackageLoader();
    packages = loader.loadPackages();
    Delivery delivery = new Delivery();
    delivery.deliverPackages(packages);
  }
}
