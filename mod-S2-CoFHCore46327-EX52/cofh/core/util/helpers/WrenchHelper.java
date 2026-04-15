// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import cofh.api.item.IToolHammer;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;

public final class WrenchHelper
{
    private static boolean bcWrenchExists;
    
    private WrenchHelper() {
    }
    
    public static boolean isHoldingUsableWrench(final EntityPlayer player, final RayTraceResult traceResult) {
        if (player == null || traceResult == null) {
            return false;
        }
        EnumHand hand = EnumHand.MAIN_HAND;
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b()) {
            hand = EnumHand.OFF_HAND;
            stack = player.func_184586_b(hand);
        }
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() instanceof IToolHammer) {
            final BlockPos pos = traceResult.func_178782_a();
            return ((IToolHammer)stack.func_77973_b()).isUsable(stack, (EntityLivingBase)player, pos);
        }
        if (WrenchHelper.bcWrenchExists) {}
        return false;
    }
    
    public static void usedWrench(final EntityPlayer player, final RayTraceResult traceResult) {
        if (player == null || traceResult == null) {
            return;
        }
        EnumHand hand = EnumHand.MAIN_HAND;
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b()) {
            hand = EnumHand.OFF_HAND;
            stack = player.func_184586_b(hand);
        }
        if (stack.func_190926_b()) {
            return;
        }
        if (stack.func_77973_b() instanceof IToolHammer) {
            final BlockPos pos = traceResult.func_178782_a();
            ((IToolHammer)stack.func_77973_b()).toolUsed(stack, (EntityLivingBase)player, pos);
        }
        else if (WrenchHelper.bcWrenchExists) {}
    }
    
    static {
        WrenchHelper.bcWrenchExists = false;
        try {
            Class.forName("buildcraft.api.tools.IToolWrench");
            WrenchHelper.bcWrenchExists = true;
        }
        catch (final Throwable t) {}
    }
}
