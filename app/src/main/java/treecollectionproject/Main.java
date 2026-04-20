package treecollectionproject;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static void separator(String title) {
        System.out.println("\n══════════════════════════════════════════════════════");
        System.out.println("  " + title);
        System.out.println("══════════════════════════════════════════════════════");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String item_target = scanner.nextLine();
        scanner.close();

        BuildTree tree = new BuildTree();
        buildMLBBPhysicalTree(tree);

        separator("PRINT TREE");
        tree.printTree();

        separator("PRINT ALL COMPLETE BUILD PATH");
        tree.printAllCompleteBuildPath();

        separator("COUNT NODES");
        tree.countNodes();

        separator("COUNT LEAFS");
        tree.countLeafs();

        separator("HEIGHT");
        tree.height();

        separator("FIND PATH");

        tree.findPath("Blade of Despair");
        System.out.println();

        tree.findPath("Malefic Roar");
        System.out.println();

        tree.findPath("Rogue Meteor");
        System.out.println();

        tree.findPath("Javelin");
        System.out.println();

        List<String> path = tree.findPath("Corrosion Scythe");
        System.out.println("Jumlah step: " + (path.size() - 1));
        System.out.println("Item pertama dibeli: " + (path.size() > 1 ? path.get(1) : "-"));
        System.out.println();

        List<String> empty = tree.findPath("War Axe");
        System.out.println("Path kosong? " + empty.isEmpty());

        separator("ADD ITEM");
        tree.addItem("Dagger", "Ogre Tomahawk");
        tree.addItem("Ogre Tomahawk", "Endless Battle");
        tree.addItem("NonExistent", "Some Item");       

        separator("PRINT TREE SETELAH ADD");
        tree.printTree();

        separator("REMOVE ITEM");
        tree.removeItem("Ogre Tomahawk");               
        tree.removeItem("War Axe");                     
        tree.removeItem("Start Build");        

        separator("PRINT TREE SETELAH REMOVE");
        tree.printTree();

        separator("STATS AKHIR");
        tree.countNodes();
        tree.countLeafs();
        tree.height();

        separator("BERAPA BANYAK ITEM MUNCUL");
        tree.countItemOccurrences("Demon Hunter Sword");

        separator("ITEM TARGET SESUAI INPUT");
        tree.findPath(item_target);

        separator("Immortality Path");
        tree.findPathImmortal();
    }

    private static void buildMLBBPhysicalTree(BuildTree tree) {

        tree.addItem("Start Build", "Dagger");
        tree.addItem("Start Build", "Knife");
        tree.addItem("Start Build", "Javelin");
        tree.addItem("Start Build", "Vampire Mallet");
        tree.addItem("Start Build", "Iron Hunting Bow");
        tree.addItem("Start Build", "Expert Gloves");

        tree.addItem("Dagger", "Legion Sword");
        tree.addItem("Dagger", "Regular Spear");
        tree.addItem("Dagger", "Ogre Tomahawk");
        tree.addItem("Dagger", "Fury Hammer");
        tree.addItem("Dagger", "Magic Blade");

        tree.addItem("Knife", "Regular Spear");
        tree.addItem("Knife", "Rogue Meteor");
        tree.addItem("Knife", "Swift Crossbow");

        tree.addItem("Javelin", "Rogue Meteor");

        tree.addItem("Vampire Mallet", "Magic Blade");

        tree.addItem("Regular Spear", "Demon Hunter Sword");
        tree.addItem("Vampire Mallet", "Demon Hunter Sword");
        tree.addItem("Knife", "Demon Hunter Sword");

        tree.addItem("Regular Spear", "Corrosion Scythe");
        tree.addItem("Swift Crossbow", "Corrosion Scythe");

        tree.addItem("Regular Spear", "Golden Staff");
        tree.addItem("Dagger", "Golden Staff");

        tree.addItem("Regular Spear", "Wind of Nature");
        tree.addItem("Vampire Mallet", "Wind of Nature");

        tree.addItem("Ogre Tomahawk", "War Axe");
        tree.addItem("Iron Hunting Bow", "War Axe");

        tree.addItem("Legion Sword", "Malefic Roar");

        tree.addItem("Vampire Mallet", "Haas' Claws");
        tree.addItem("Rogue Meteor", "Haas' Claws");
        tree.addItem("Dagger", "Haas' Claws");

        tree.addItem("Legion Sword", "Berserker's Fury");
        tree.addItem("Javelin", "Berserker's Fury");

        tree.addItem("Iron Hunting Bow","Endless Battle");
        tree.addItem("Ogre Tomahawk","Endless Battle");

        tree.addItem("Rogue Meteor","Windtalker");
        tree.addItem("Knife", "Windtalker");

        tree.addItem("Fury Hammer","Blade of the Heptaseas");
        tree.addItem("Ogre Tomahawk","Blade of the Heptaseas");

        tree.addItem("Legion Sword","Blade of Despair");

        tree.addItem("Fury Hammer","Hunter Strike");
        tree.addItem("Iron Hunting Bow","Hunter Strike");
        tree.addItem("Dagger","Hunter Strike");

        tree.addItem("Magic Blade","Rose Gold Meteor");
        tree.addItem("Knife","Rose Gold Meteor");

        tree.addItem("Legion Sword","Sea Halberd");
        tree.addItem("Regular Spear","Sea Halberd");

        tree.addItem("Legion Sword","Great Dragon Spear");
        tree.addItem("Iron Hunting Bow","Great Dragon Spear");
        tree.addItem("Javelin","Great Dragon Spear");

        

        tree.addItem("Fury Hammer","Malefic Gun");
        tree.addItem("Knife","Malefic Gun");

        tree.addItem("Start Build", "Vitality Crystal");
        tree.addItem("Vitality Crystal", "Ares Belt");
        tree.addItem("Ares Belt", "Immortality");
        tree.addItem("Start Build", "Leather Jerkin");
        tree.addItem("Leather Jerkin", "Immortality");

    }
}