// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.item;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemMetaBlock extends ItemBlock
{
    private final boolean customName;
    
    public ItemMetaBlock(final Block block, final boolean register) {
        super(block);
        this.customName = (block instanceof IMetaItemName);
        this.func_77627_a(true);
        if (register) {
            this.setRegistryName(block.getRegistryName());
        }
    }
    
    public ItemMetaBlock(final Block block) {
        this(block, true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        if (this.customName) {
            final String name = ((IMetaItemName)this.field_150939_a).getItemstackName(stack);
            return super.func_77667_c(stack) + "." + name;
        }
        return super.func_77667_c(stack);
    }
    
    public interface IMetaItemName
    {
        String getItemstackName(final ItemStack p0);
    }
}
