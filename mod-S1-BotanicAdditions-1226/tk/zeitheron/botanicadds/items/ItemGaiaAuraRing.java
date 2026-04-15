// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.items;

import baubles.api.BaubleType;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaGivingItem;
import baubles.api.IBauble;
import net.minecraft.item.Item;

public class ItemGaiaAuraRing extends Item implements IBauble, IManaGivingItem
{
    public ItemGaiaAuraRing() {
        this.func_77655_b("ring_aura_gaia");
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (player instanceof EntityPlayer) {
            ManaItemHandler.dispatchManaExact(stack, (EntityPlayer)player, 1, true);
        }
    }
    
    @Deprecated
    public int getDelay() {
        return 1;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.RING;
    }
}
