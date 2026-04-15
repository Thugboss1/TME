// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.parts;

import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import appeng.api.util.AEPartLocation;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;

public interface IFacadePart
{
    ItemStack getItemStack();
    
    void getBoxes(final IPartCollisionHelper p0, final Entity p1);
    
    AEPartLocation getSide();
    
    Item getItem();
    
    int getItemDamage();
    
    boolean notAEFacade();
    
    boolean isTransparent();
    
    ItemStack getTextureItem();
    
    IBlockState getBlockState();
}
