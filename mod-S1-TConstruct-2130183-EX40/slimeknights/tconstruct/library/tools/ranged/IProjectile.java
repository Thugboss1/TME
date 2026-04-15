// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools.ranged;

import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;

public interface IProjectile
{
    boolean dealDamageRanged(final ItemStack p0, final Entity p1, final EntityLivingBase p2, final Entity p3, final float p4);
    
    Multimap<String, AttributeModifier> getProjectileAttributeModifier(final ItemStack p0);
}
