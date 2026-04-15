// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import baubles.api.BaubleType;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemWaterRing extends ItemBauble implements IManaUsingItem
{
    private static final double SPEED_MULT = 1.2;
    private static final double MAX_SPEED = 1.3;
    
    public ItemWaterRing() {
        super("waterRing");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase player) {
        super.onWornTick(stack, player);
        if (player.func_70055_a(Material.field_151586_h)) {
            if (player instanceof EntityPlayer) {
                final ItemStack firstRing = BaublesApi.getBaublesHandler((EntityPlayer)player).getStackInSlot(1);
                if (!firstRing.func_190926_b() && firstRing.func_77973_b() instanceof ItemWaterRing && firstRing != stack) {
                    return;
                }
            }
            final double motionX = player.field_70159_w * 1.2;
            final double motionY = player.field_70181_x * 1.2;
            final double motionZ = player.field_70179_y * 1.2;
            final boolean flying = player instanceof EntityPlayer && ((EntityPlayer)player).field_71075_bZ.field_75100_b;
            if (Math.abs(motionX) < 1.3 && !flying) {
                player.field_70159_w = motionX;
            }
            if (Math.abs(motionY) < 1.3 && !flying) {
                player.field_70181_x = motionY;
            }
            if (Math.abs(motionZ) < 1.3 && !flying) {
                player.field_70179_y = motionZ;
            }
            final PotionEffect effect = player.func_70660_b(MobEffects.field_76439_r);
            if (effect == null) {
                final PotionEffect neweffect = new PotionEffect(MobEffects.field_76439_r, Integer.MAX_VALUE, -42, true, true);
                player.func_70690_d(neweffect);
            }
            if (player.func_70086_ai() <= 1 && player instanceof EntityPlayer) {
                final int mana = ManaItemHandler.requestMana(stack, (EntityPlayer)player, 300, true);
                if (mana > 0) {
                    player.func_70050_g(mana);
                }
            }
        }
        else {
            this.onUnequipped(stack, player);
        }
    }
    
    @Override
    public void onUnequipped(final ItemStack stack, final EntityLivingBase player) {
        final PotionEffect effect = player.func_70660_b(MobEffects.field_76439_r);
        if (effect != null && effect.func_76458_c() == -42) {
            player.func_184589_d(MobEffects.field_76439_r);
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
