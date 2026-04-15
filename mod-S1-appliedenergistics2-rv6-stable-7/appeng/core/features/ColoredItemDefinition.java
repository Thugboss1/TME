// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import appeng.api.util.AEColor;
import appeng.api.util.AEColoredItemDefinition;

public final class ColoredItemDefinition implements AEColoredItemDefinition
{
    private final ItemStackSrc[] colors;
    
    public ColoredItemDefinition() {
        this.colors = new ItemStackSrc[17];
    }
    
    public void add(final AEColor v, final ItemStackSrc is) {
        this.colors[v.ordinal()] = is;
    }
    
    @Override
    public Block block(final AEColor color) {
        return null;
    }
    
    @Override
    public Item item(final AEColor color) {
        final ItemStackSrc is = this.colors[color.ordinal()];
        if (is == null) {
            return null;
        }
        return is.getItem();
    }
    
    @Override
    public Class<? extends TileEntity> entity(final AEColor color) {
        return null;
    }
    
    @Override
    public ItemStack stack(final AEColor color, final int stackSize) {
        final ItemStackSrc is = this.colors[color.ordinal()];
        if (is == null) {
            return ItemStack.field_190927_a;
        }
        return is.stack(stackSize);
    }
    
    @Override
    public ItemStack[] allStacks(final int stackSize) {
        final ItemStack[] is = new ItemStack[this.colors.length];
        for (int x = 0; x < is.length; ++x) {
            is[x] = this.colors[x].stack(1);
        }
        return is;
    }
    
    @Override
    public boolean sameAs(final AEColor color, final ItemStack comparableItem) {
        final ItemStackSrc is = this.colors[color.ordinal()];
        return !comparableItem.func_190926_b() && is != null && comparableItem.func_77973_b() == is.getItem() && comparableItem.func_77952_i() == is.getDamage();
    }
}
