// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item.sigil;

import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.common.MinecraftForge;
import arcaratus.bloodarsenal.ConfigHandler;

public class ItemSigilSwimming extends ItemSigilBaseToggleable
{
    public ItemSigilSwimming() {
        super("swimming", ConfigHandler.values.sigilSwimmingCost);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (BloodArsenalUtils.isSigilInInvAndActive(player, (Item)this) && (player.func_70090_H() || player.func_70055_a(Material.field_151587_i))) {
                player.func_70050_g(300);
                if (player.func_130014_f_().field_72995_K) {
                    GlStateManager.func_179095_a(0.01f);
                }
                final EntityPlayer entityPlayer = player;
                entityPlayer.field_70159_w *= 1.2;
                if (player.field_70181_x > 0.0) {
                    final EntityPlayer entityPlayer2 = player;
                    entityPlayer2.field_70181_x *= 1.2;
                }
                final EntityPlayer entityPlayer3 = player;
                entityPlayer3.field_70179_y *= 1.2;
                final double maxSpeed = 0.2;
                if (player.field_70159_w > maxSpeed) {
                    player.field_70159_w = maxSpeed;
                }
                else if (player.field_70159_w < -maxSpeed) {
                    player.field_70159_w = -maxSpeed;
                }
                if (player.field_70181_x > maxSpeed) {
                    player.field_70181_x = maxSpeed;
                }
                if (player.field_70179_y > maxSpeed) {
                    player.field_70179_y = maxSpeed;
                }
                else if (player.field_70179_y < -maxSpeed) {
                    player.field_70179_y = -maxSpeed;
                }
            }
        }
    }
    
    @SubscribeEvent
    public void breakSpeed(final PlayerEvent.BreakSpeed event) {
        final EntityLivingBase entityLiving = event.getEntityLiving();
        if (entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            if (BloodArsenalUtils.isSigilInInvAndActive(player, (Item)this) && (entityLiving.func_70090_H() || entityLiving.func_70055_a(Material.field_151587_i))) {
                event.setNewSpeed(event.getOriginalSpeed() * 3.0f);
            }
        }
    }
}
