// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.wrenches;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import buildcraft.api.tools.IToolWrench;
import net.minecraft.item.ItemStack;
import mekanism.api.IMekWrench;

public class BuildCraftProxy implements MekWrenchProxy, IMekWrench
{
    public static final String BUILDCRAFT_WRENCH_CLASS = "buildcraft.api.tools.IToolWrench";
    
    @Override
    public IMekWrench get(final ItemStack stack) {
        return (stack.func_77973_b() instanceof IToolWrench) ? this : null;
    }
    
    @Override
    public boolean canUseWrench(final ItemStack stack, final EntityPlayer player, final BlockPos pos) {
        return false;
    }
    
    @Override
    public boolean canUseWrench(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final RayTraceResult rayTrace) {
        return stack.func_77973_b() instanceof IToolWrench && ((IToolWrench)stack.func_77973_b()).canWrench(player, hand, stack, rayTrace);
    }
    
    @Override
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack stack, final RayTraceResult rayTrace) {
        if (stack.func_77973_b() instanceof IToolWrench) {
            ((IToolWrench)stack.func_77973_b()).wrenchUsed(player, hand, stack, rayTrace);
        }
    }
}
