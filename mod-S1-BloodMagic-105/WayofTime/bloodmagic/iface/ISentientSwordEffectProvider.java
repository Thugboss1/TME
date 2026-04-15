// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.soul.EnumDemonWillType;

public interface ISentientSwordEffectProvider
{
    boolean applyOnHitEffect(final EnumDemonWillType p0, final ItemStack p1, final ItemStack p2, final EntityLivingBase p3, final EntityLivingBase p4);
    
    boolean providesEffectForWill(final EnumDemonWillType p0);
}
