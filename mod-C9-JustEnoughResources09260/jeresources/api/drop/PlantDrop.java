// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.drop;

import net.minecraft.item.ItemStack;

public class PlantDrop
{
    private ItemStack drop;
    private int itemWeight;
    private int minDrop;
    private int maxDrop;
    private float chance;
    private DropKind dropKind;
    
    public PlantDrop(final ItemStack drop, final int itemWeight) {
        this.drop = drop;
        this.itemWeight = itemWeight;
        this.dropKind = DropKind.weight;
    }
    
    public PlantDrop(final ItemStack drop, final float chance) {
        this.drop = drop;
        this.chance = chance;
        this.dropKind = DropKind.chance;
    }
    
    public PlantDrop(final ItemStack drop, final int minDrop, final int maxDrop) {
        this.drop = drop;
        this.minDrop = minDrop;
        this.maxDrop = maxDrop;
        this.dropKind = DropKind.minMax;
    }
    
    public ItemStack getDrop() {
        return this.drop;
    }
    
    public int getWeight() {
        return this.itemWeight;
    }
    
    public int getMinDrop() {
        return this.minDrop;
    }
    
    public int getMaxDrop() {
        return this.maxDrop;
    }
    
    public float getChance() {
        return this.chance;
    }
    
    public DropKind getDropKind() {
        return this.dropKind;
    }
    
    public enum DropKind
    {
        chance, 
        weight, 
        minMax;
    }
}
