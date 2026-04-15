// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public interface IArmorApiaristHelper
{
    boolean isArmorApiarist(final ItemStack p0, final EntityLivingBase p1, final String p2, final boolean p3);
    
    int wearsItems(final EntityLivingBase p0, final String p1, final boolean p2);
}
