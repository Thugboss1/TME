// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.energy.wires;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public interface IWireCoil
{
    WireType getWireType(final ItemStack p0);
    
    default boolean canConnectCable(final ItemStack stack, final TileEntity targetEntity) {
        return true;
    }
    
    default int getMaxLength(final ItemStack stack) {
        final WireType wire = this.getWireType(stack);
        return wire.getMaxLength();
    }
    
    default void consumeWire(final ItemStack stack, final int length) {
        stack.func_190918_g(1);
    }
}
