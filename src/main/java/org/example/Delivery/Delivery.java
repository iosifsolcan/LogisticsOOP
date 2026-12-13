package org.example.Delivery;

import org.example.Package.Package;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Delivery {

  public void deliverPackages(List<Package> packages) {

    Map<String, List<Package>> groups = new HashMap<>();

    for (Package p : packages) {

      String key = p.getTargetLocation() + "_" + p.getDeliveryDate();

      if (!groups.containsKey(key)) {
        groups.put(key, new ArrayList<>());
      }

      List<Package> list = groups.get(key);
      list.add(p);
    }

    List<Thread> threads = new ArrayList<>();

    int totalValue = 0;
    int totalRevenue = 0;

    for (String key : groups.keySet()) {

      List<Package> group = groups.get(key);

      String location = group.get(0).getTargetLocation();
      int distance = group.get(0).getDistance();
      String date = group.get(0).getDeliveryDate().toString();

      int groupValue = 0;

      for (Package p : group) {
        groupValue += p.getValue();
      }

      int groupRevenue = distance;

      totalValue += groupValue;
      totalRevenue += groupRevenue;

      Thread thread =
          new Thread(
              () -> {
                System.out.println(
                    "[Delivering for <"
                        + location
                        + "> and date <"
                        + date
                        + "> in <"
                        + distance
                        + "> seconds]");

                try {
                  int seconds = distance;
                  long milliseconds = seconds * 1000;

                  Thread.sleep(milliseconds);
                } catch (InterruptedException e) {
                  System.out.println(e.getMessage());
                }

                System.out.println("Delivery completed for " + location + " on " + date);
              });

      threads.add(thread);
      thread.start();
    }

    for (Thread thread : threads) {
      try {
        thread.join();
      } catch (InterruptedException e) {
        System.out.println(e.getMessage());
      }
    }

    System.out.println("Total value of packages: " + totalValue);
    System.out.println("Total revenue: " + totalRevenue);
  }
}
