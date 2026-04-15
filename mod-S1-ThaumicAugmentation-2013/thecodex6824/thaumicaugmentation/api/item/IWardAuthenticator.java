// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.ward.tile.IWardedTile;

public interface IWardAuthenticator
{
    boolean permitsUsage(final IWardedTile p0, final ItemStack p1, final EntityLivingBase p2);
}
