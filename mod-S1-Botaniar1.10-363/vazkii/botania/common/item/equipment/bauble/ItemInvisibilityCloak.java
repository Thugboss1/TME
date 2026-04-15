// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemInvisibilityCloak extends ItemBauble implements IManaUsingItem
{
    public ItemInvisibilityCloak() {
        super("invisibilityCloak");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.BODY;
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        final PotionEffect effect = player.func_70660_b(MobEffects.field_76441_p);
        if (effect != null && player instanceof EntityPlayer && effect.func_76458_c() == -42) {
            player.func_184589_d(MobEffects.field_76441_p);
        }
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer && !player.field_70170_p.field_72995_K) {
            final int manaCost = 2;
            final boolean hasMana = ManaItemHandler.requestManaExact(stack, (EntityPlayer)player, manaCost, false);
            if (!hasMana) {
                this.onUnequipped(stack, player);
            }
            else {
                if (player.func_70660_b(MobEffects.field_76441_p) != null) {
                    player.func_184589_d(MobEffects.field_76441_p);
                }
                player.func_70690_d(new PotionEffect(MobEffects.field_76441_p, Integer.MAX_VALUE, -42, true, true));
            }
        }
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
