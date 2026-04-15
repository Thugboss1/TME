// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.soul;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;

public interface IDemonWillWeapon
{
    List<ItemStack> getRandomDemonWillDrop(final EntityLivingBase p0, final EntityLivingBase p1, final ItemStack p2, final int p3);
}
