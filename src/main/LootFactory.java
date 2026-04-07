package main;

public class LootFactory {

    public static Loot create(String[] csvRecord) {

        String lootType = csvRecord[0];
        String name = csvRecord[1];
        String rarity = csvRecord[2];

        switch (lootType) {
            case "Weapon":
                int damage = Integer.parseInt(csvRecord[3]);
                return new Weapon(name, rarity, damage);
            case "Consumable":
                int restoreAmount = Integer.parseInt(csvRecord[3]);
                return new Consumable(name, rarity, restoreAmount);
            default:
                System.out.printf("Skipping unknown loot item %s%n", lootType);
                return null;
        }


    }

}
