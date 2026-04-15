// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.wrenches;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import cofh.api.item.IToolHammer;
import net.minecraft.item.ItemStack;
import mekanism.api.IMekWrench;

public class CofhProxy implements MekWrenchProxy, IMekWrench
{
    public static final String COFH_HAMMER_CLASS = "cofh.api.item.IToolHammer";
    
    @Override
    public IMekWrench get(final ItemStack stack) {
        return (stack.func_77973_b() instanceof IToolHammer) ? this : null;
    }
    
    @Override
    public boolean canUseWrench(final ItemStack stack, final EntityPlayer player, final BlockPos pos) {
        return stack.func_77973_b() instanceof IToolHammer && ((IToolHammer)stack.func_77973_b()).isUsable(stack, (EntityLivingBase)player, pos);
    }
    
    @Override
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        if (wrench.func_77973_b() instanceof IToolHammer) {
            ((IToolHammer)wrench.func_77973_b()).toolUsed(wrench, (EntityLivingBase)player, rayTrace.func_178782_a());
        }
    }
}
