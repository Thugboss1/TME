// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaGivingItem;

public class ItemAuraRing extends ItemBauble implements IManaGivingItem
{
    public ItemAuraRing(final String name) {
        super(name);
    }
    
    public ItemAuraRing() {
        this("auraRing");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer && player.field_70173_aa % this.getDelay() == 0) {
            ManaItemHandler.dispatchManaExact(stack, (EntityPlayer)player, 1, true);
        }
    }
    
    int getDelay() {
        return 10;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.RING;
    }
}
