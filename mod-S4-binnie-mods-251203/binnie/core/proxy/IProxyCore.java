// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.core.AbstractMod;
import binnie.core.IInitializable;

public interface IProxyCore extends IInitializable
{
    void setMod(final AbstractMod p0);
    
    Item registerItem(final Item p0);
    
    Block registerBlock(final Block p0);
    
     <B extends Block> void registerBlock(final B p0, final ItemBlock p1);
    
    void registerModels();
    
    void registerItemAndBlockColors();
}
