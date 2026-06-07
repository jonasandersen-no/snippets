package no.jonasandersen.snippets;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.springframework.core.io.ClassPathResource;
import tools.jackson.databind.json.JsonMapper;

public class RestoreBackpacks {

  record Backpack(Integer Size, List<Item> Items) {

  }

  record Item(Integer count, Integer slot, String id) {

  }
  static JsonMapper mapper = JsonMapper.builder().build();


  static void main() throws IOException {
//    Backpack backpack1 = getBackpack("backpack1.json");
//    Backpack backpack2 = getBackpack("backpack2.json");
//    Backpack backpack3 = getBackpack("backpack3.json");

    Map<String, Integer> combined =new HashMap<>();
//
//    for (Item item : backpack1.Items) {
//      combined.merge(item.id, item.count, Integer::sum);
//    }
//
//    for (Item item : backpack2.Items) {
//      combined.merge(item.id, item.count, Integer::sum);
//    }
//
//    for (Item item : backpack3.Items) {
//      combined.merge(item.id, item.count, Integer::sum);
//    }

    Backpack julian = getBackpack("julianbackpack.json");
    for (Item item : julian.Items) {
      combined.merge(item.id, item.count, Integer::sum);
    }

    for (Entry<String, Integer> entry : combined.entrySet()) {
      System.out.println(entry.getKey() + ";" + entry.getValue());
    }
    readGiveCommands(combined);

  }

  private static Backpack getBackpack(String path) throws IOException {
    ClassPathResource resource = new ClassPathResource(path);
    return mapper.readValue(resource.getFile(), Backpack.class);
  }

  public static void readGiveCommands(Map<String, Integer> combined) throws IOException {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("target/commands.txt"))) {
      for (Entry<String, Integer> entry : combined.entrySet()) {
        writer.write("give BigmanJules %s %s".formatted(entry.getKey(), entry.getValue()));
        writer.newLine();
      }

    }

  }
}
