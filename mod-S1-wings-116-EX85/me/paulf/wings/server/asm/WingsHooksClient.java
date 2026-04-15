// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm;

import me.paulf.wings.util.Access;
import net.minecraft.client.renderer.ItemRenderer;
import java.lang.invoke.MethodHandle;
import net.minecraft.item.ItemMap;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

public final class WingsHooksClient
{
    private static int selectedItemSlot;
    
    private WingsHooksClient() {
    }
    
    public static void onTurn(final Entity entity, final float deltaYaw) {
        if (entity instanceof EntityLivingBase) {
            final EntityLivingBase living = (EntityLivingBase)entity;
            final float theta = MathHelper.func_76142_g(living.field_70177_z - living.field_70761_aq);
            final GetLivingHeadLimitEvent ev = GetLivingHeadLimitEvent.create(living);
            MinecraftForge.EVENT_BUS.post((Event)ev);
            final float limit = ev.getHardLimit();
            if (theta < -limit || theta > limit) {
                final EntityLivingBase entityLivingBase = living;
                entityLivingBase.field_70761_aq += deltaYaw;
                final EntityLivingBase entityLivingBase2 = living;
                entityLivingBase2.field_70760_ar += deltaYaw;
            }
        }
    }
    
    public static boolean onCheckRenderEmptyHand(final boolean isMainHand, final ItemStack itemStackMainHand) {
        return isMainHand || !isMap(itemStackMainHand);
    }
    
    public static boolean onCheckDoReequipAnimation(final ItemStack from, final ItemStack to, final int slot) {
        final boolean fromEmpty = from.func_190926_b();
        final boolean toEmpty = to.func_190926_b();
        final boolean isOffHand = slot == -1;
        if (toEmpty && isOffHand) {
            final Minecraft mc = Minecraft.func_71410_x();
            final EntityPlayerSP player = mc.field_71439_g;
            if (player == null) {
                return true;
            }
            final boolean fromMap = isMap(invoke(mc.func_175597_ag()));
            final boolean toMap = isMap(player.func_184614_ca());
            if (fromMap || toMap) {
                return fromMap != toMap;
            }
            if (fromEmpty) {
                final EmptyOffHandPresentEvent ev = new EmptyOffHandPresentEvent(player);
                MinecraftForge.EVENT_BUS.post((Event)ev);
                return ev.getResult() != Event.Result.ALLOW;
            }
        }
        if (fromEmpty || toEmpty) {
            return fromEmpty != toEmpty;
        }
        final boolean hasSlotChange = !isOffHand && WingsHooksClient.selectedItemSlot != (WingsHooksClient.selectedItemSlot = slot);
        return from.func_77973_b().shouldCauseReequipAnimation(from, to, hasSlotChange);
    }
    
    private static boolean isMap(final ItemStack stack) {
        return stack.func_77973_b() instanceof ItemMap;
    }
    
    static {
        WingsHooksClient.selectedItemSlot = 0;
    }
    
    private static final class GetItemStackMainHand
    {
        private static final MethodHandle MH;
        
        private static ItemStack invoke(final ItemRenderer instance) {
            try {
                return GetItemStackMainHand.MH.invokeExact(instance);
            }
            catch (final Throwable t) {
                throw Access.rethrow(t);
            }
        }
        
        static {
            MH = Access.getter(ItemRenderer.class).name("field_187467_d", "itemStackMainHand").type(ItemStack.class);
        }
    }
}
