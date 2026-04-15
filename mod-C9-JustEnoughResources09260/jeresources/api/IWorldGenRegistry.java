// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api;

import jeresources.api.drop.LootDrop;
import jeresources.api.restrictions.Restriction;
import jeresources.api.distributions.DistributionBase;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IWorldGenRegistry
{
    void register(@Nonnull final ItemStack p0, final DistributionBase p1, final Restriction p2, final boolean p3, final LootDrop... p4);
    
    void register(@Nonnull final ItemStack p0, final DistributionBase p1, final Restriction p2, final LootDrop... p3);
    
    void register(@Nonnull final ItemStack p0, final DistributionBase p1, final boolean p2, final LootDrop... p3);
    
    void register(@Nonnull final ItemStack p0, final DistributionBase p1, final LootDrop... p2);
    
    void registerDrops(@Nonnull final ItemStack p0, final LootDrop... p1);
}
