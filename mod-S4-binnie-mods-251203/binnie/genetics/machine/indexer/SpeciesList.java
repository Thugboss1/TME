// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.indexer;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class SpeciesList
{
    private final List<Integer> drones;
    private final List<Integer> queens;
    private final List<Integer> princesses;
    private final List<ItemStack> bees;
    
    SpeciesList() {
        this.drones = new ArrayList<Integer>();
        this.queens = new ArrayList<Integer>();
        this.princesses = new ArrayList<Integer>();
        this.bees = new ArrayList<ItemStack>();
    }
    
    public void add(final ItemStack stack) {
        this.bees.add(stack);
    }
    
    public List<Integer> getDrones() {
        return this.drones;
    }
    
    public List<Integer> getQueens() {
        return this.queens;
    }
    
    public List<Integer> getPrincesses() {
        return this.princesses;
    }
    
    public List<ItemStack> getBees() {
        return this.bees;
    }
}
