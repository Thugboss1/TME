// 
// Decompiled by Procyon v0.6.0
// 

package appeng.facade;

import net.minecraft.block.state.IBlockState;
import appeng.api.util.AEPartLocation;
import net.minecraft.item.ItemStack;

public interface IFacadeItem
{
    FacadePart createPartFromItemStack(final ItemStack p0, final AEPartLocation p1);
    
    ItemStack getTextureItem(final ItemStack p0);
    
    IBlockState getTextureBlockState(final ItemStack p0);
}
