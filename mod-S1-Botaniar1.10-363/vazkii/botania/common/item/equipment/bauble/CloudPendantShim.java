// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public abstract class CloudPendantShim extends ItemBauble
{
    public CloudPendantShim(final String name) {
        super(name);
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        this.clientWornTick(stack, player);
    }
    
    public void clientWornTick(final ItemStack stack, final EntityLivingBase player) {
    }
    
    public int getMaxAllowedJumps() {
        return 2;
    }
}
