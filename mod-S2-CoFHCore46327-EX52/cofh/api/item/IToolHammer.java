// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public interface IToolHammer
{
    boolean isUsable(final ItemStack p0, final EntityLivingBase p1, final BlockPos p2);
    
    boolean isUsable(final ItemStack p0, final EntityLivingBase p1, final Entity p2);
    
    void toolUsed(final ItemStack p0, final EntityLivingBase p1, final BlockPos p2);
    
    void toolUsed(final ItemStack p0, final EntityLivingBase p1, final Entity p2);
}
