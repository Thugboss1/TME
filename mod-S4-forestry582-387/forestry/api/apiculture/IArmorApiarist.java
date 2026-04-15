// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;

public interface IArmorApiarist
{
    boolean protectEntity(final EntityLivingBase p0, final ItemStack p1, @Nullable final String p2, final boolean p3);
}
