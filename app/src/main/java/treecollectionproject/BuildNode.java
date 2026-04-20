package treecollectionproject;

import java.util.ArrayList;
import java.util.List;

public class BuildNode {

    private String itemName;
    private List<BuildNode> children;

    public BuildNode(String itemName) {
        this.itemName = itemName;
        this.children = new ArrayList<>();
    }

    public String getItemName() { 
        return itemName; 
    }
    public List<BuildNode> getChildren() {
        return children; 
    }

    public boolean isLeaf() { 
        return children.isEmpty(); 
    }

    public void addChild(BuildNode child) {
        children.add(child);
    }

    public boolean removeChild(String name) {
        return children.removeIf(c -> c.getItemName().equalsIgnoreCase(name));
    }

    @Override
    public String toString() { 
        return itemName; 
    }
}