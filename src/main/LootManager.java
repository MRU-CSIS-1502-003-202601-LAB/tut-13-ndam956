package main;

import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

/**
 * Manages the inventory of RPG Loot.
 */
public class LootManager {
    private ArrayList<Loot> inventory;

    private LootManager() {
        this.inventory = new ArrayList<>();
    }

    /**
     * Polymorphically displays all items in the inventory.
     */
    public void displayInventory() {
        System.out.println();
        System.out.println("--- Current Inventory ---");
        for (Loot item : inventory) {
            System.out.println(item.getName() + " [" + item.getRarity() + "] - " +
            item.getEffectDescription());
        }
        System.out.println("-------------------------");
        System.out.println();
    }

    public void add(Loot loot) {
        if (loot != null) {
            inventory.add(loot);          
        }
    }

    public static LootManager load(String filePath) throws FileNotFoundException {
        LootManager manager = new LootManager();

        Scanner lootScanner = new Scanner(new File(filePath));

        lootScanner.nextLine();

        while (lootScanner.hasNextLine()) {
            String[] lootParts = lootScanner.nextLine().split(",");

            Loot loot = LootFactory.create(lootParts);

            manager.add(loot);

        }

        lootScanner.close();

        return manager;
    }

    public void save(String filePath) throws FileNotFoundException {
        PrintWriter writer = new PrintWriter(new File(filePath));

        writer.println("TYPE,NAME,RARITY,SPECIAL_1");

        for (Loot currentLoot: inventory) {
            writer.println(currentLoot.asCsvRow());
        }

        writer.close();
    }
}