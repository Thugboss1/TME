// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemMiningRing extends ItemBauble implements IManaUsingItem
{
    public ItemMiningRing() {
        super("miningRing");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player instanceof EntityPlayer && !player.field_70170_p.field_72995_K) {
            final int manaCost = 5;
            final boolean hasMana = ManaItemHandler.requestManaExact(stack, (EntityPlayer)player, manaCost, false);
            if (!hasMana) {
                this.onUnequipped(stack, player);
            }
            else {
                if (player.func_70660_b(MobEffects.field_76422_e) != null) {
                    player.func_184589_d(MobEffects.field_76422_e);
                }
                player.func_70690_d(new PotionEffect(MobEffects.field_76422_e, Integer.MAX_VALUE, 1, true, true));
            }
            if (player.field_70733_aJ == 0.25f) {
                ManaItemHandler.requestManaExact(stack, (EntityPlayer)player, manaCost, true);
            }
        }
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        final PotionEffect effect = player.func_70660_b(MobEffects.field_76422_e);
        if (effect != null && effect.func_76458_c() == 1) {
            player.func_184589_d(MobEffects.field_76422_e);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
}
