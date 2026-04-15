// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.wrenches;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import mekanism.api.IMekWrench;

public class IC2Proxy implements MekWrenchProxy, IMekWrench
{
    public static final String IC2_WRENCH_CLASS = "ic2.core.item.tool.ItemToolWrench";
    private final Class<?> wrenchClass;
    
    public IC2Proxy() {
        Class<?> w = null;
        try {
            w = Class.forName("ic2.core.item.tool.ItemToolWrench");
        }
        catch (final ClassNotFoundException ex) {}
        this.wrenchClass = w;
    }
    
    @Override
    public boolean canUseWrench(final ItemStack stack, final EntityPlayer player, final BlockPos pos) {
        return this.wrenchClass != null && this.wrenchClass.isInstance(stack.func_77973_b());
    }
    
    @Override
    public IMekWrench get(final ItemStack stack) {
        return (this.wrenchClass != null && this.wrenchClass.isInstance(stack.func_77973_b())) ? this : null;
    }
}
