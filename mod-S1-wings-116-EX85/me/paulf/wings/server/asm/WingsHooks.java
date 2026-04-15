// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm;

import net.minecraft.item.ItemElytra;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;

public final class WingsHooks
{
    private WingsHooks() {
    }
    
    public static boolean onFlightCheck(final EntityPlayer player, final boolean defaultValue) {
        final PlayerFlightCheckEvent ev = new PlayerFlightCheckEvent(player);
        MinecraftForge.EVENT_BUS.post((Event)ev);
        return ev.getResult() == Event.Result.ALLOW || (ev.getResult() == Event.Result.DEFAULT && defaultValue);
    }
    
    public static float onGetCameraEyeHeight(final Entity entity, final float delta) {
        final GetCameraEyeHeightEvent ev = GetCameraEyeHeightEvent.create(entity, delta);
        MinecraftForge.EVENT_BUS.post((Event)ev);
        return ev.getValue();
    }
    
    public static void onUpdateBodyRotation(final EntityLivingBase living, final float movementYaw) {
        living.field_70761_aq += MathHelper.func_76142_g(movementYaw - living.field_70761_aq) * 0.3f;
        final GetLivingHeadLimitEvent ev = GetLivingHeadLimitEvent.create(living);
        MinecraftForge.EVENT_BUS.post((Event)ev);
        final float hLimit = ev.getHardLimit();
        final float sLimit = ev.getSoftLimit();
        final float theta = MathHelper.func_76131_a(MathHelper.func_76142_g(living.field_70177_z - living.field_70761_aq), -hLimit, hLimit);
        living.field_70761_aq = living.field_70177_z - theta;
        if (theta * theta > sLimit * sLimit) {
            living.field_70761_aq += theta * 0.2f;
        }
    }
    
    public static void onAddFlown(final EntityPlayer player, final double x, final double y, final double z) {
        MinecraftForge.EVENT_BUS.post((Event)new PlayerFlownEvent(player, new Vec3d(x, y, z)));
    }
    
    public static boolean onReplaceItemSlotCheck(final Item item, final ItemStack stack) {
        return item instanceof ItemElytra || item.getEquipmentSlot(stack) != null;
    }
}
