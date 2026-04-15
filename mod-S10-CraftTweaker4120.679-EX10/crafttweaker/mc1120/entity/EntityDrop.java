// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.util.IntegerRange;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.entity.IEntityDrop;

public class EntityDrop implements IEntityDrop
{
    private final IItemStack itemStack;
    private final IntegerRange range;
    private final float chance;
    private final boolean playerOnly;
    
    public EntityDrop(final IItemStack itemStack, final int min, final int max, final float chance, final boolean playerOnly) {
        this.itemStack = itemStack;
        this.range = new IntegerRange(min, max);
        this.chance = chance;
        this.playerOnly = playerOnly;
    }
    
    public EntityDrop(final IItemStack itemStack, final int min, final int max, final float chance) {
        this(itemStack, min, max, chance, false);
    }
    
    @Override
    public IItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Override
    public int getMin() {
        return this.range.getMin();
    }
    
    @Override
    public int getMax() {
        return this.range.getMax();
    }
    
    @Override
    public IntegerRange getRange() {
        return this.range;
    }
    
    @Override
    public float getChance() {
        return this.chance;
    }
    
    @Override
    public boolean isPlayerOnly() {
        return this.playerOnly;
    }
}
