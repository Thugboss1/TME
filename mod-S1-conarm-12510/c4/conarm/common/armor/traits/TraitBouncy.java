// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.SlimeBounceHandler;
import net.minecraft.init.SoundEvents;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import c4.conarm.common.network.ArmorBouncedPacket;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.EntityLiving;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitBouncy extends AbstractArmorTrait
{
    private static final float BOUNCE_STR = 1.5f;
    
    public TraitBouncy() {
        super("bouncy", 12386238);
    }
    
    @Override
    public void onKnockback(final ItemStack armor, final EntityPlayer player, final LivingKnockBackEvent evt) {
        evt.setStrength(evt.getStrength() * 1.5f);
    }
    
    @Override
    public void onFalling(final ItemStack armor, final EntityPlayer player, final LivingFallEvent evt) {
        if (EntityLiving.func_184640_d(armor) != EntityEquipmentSlot.FEET) {
            return;
        }
        final boolean isClient = player.func_130014_f_().field_72995_K;
        if (!player.func_70093_af() && evt.getDistance() > 2.0f) {
            evt.setDamageMultiplier(0.0f);
            player.field_70143_R = 0.0f;
            if (isClient) {
                final double motionY = player.field_70181_x;
                player.field_70181_x *= -0.9;
                player.field_70160_al = true;
                player.field_70122_E = false;
                final double f = 0.9500000000000001;
                player.field_70159_w /= f;
                player.field_70179_y /= f;
                TinkerNetwork.sendToServer((AbstractPacket)new ArmorBouncedPacket(Math.abs(motionY)));
            }
            else {
                evt.setCanceled(true);
            }
            player.func_184185_a(SoundEvents.field_187886_fs, 1.0f, 1.0f);
            SlimeBounceHandler.addBounceHandler((EntityLivingBase)player, player.field_70181_x);
        }
        else if (!isClient && player.func_70093_af()) {
            evt.setDamageMultiplier(0.2f);
        }
    }
}
