// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.block.trait;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public interface IItemBlockProvider
{
    default ItemBlock createItemBlock() {
        return new ItemBlock((Block)this);
    }
}
