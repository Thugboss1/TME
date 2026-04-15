// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.capability.impl;

import javax.annotation.Nonnull;
import java.util.function.Supplier;
import io.github.phantamanta44.libnine.component.reservoir.FluidReservoir;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.data.ISerializable;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;

public class L9AspectFluidHandlerItem extends L9AspectFluidHandler implements IFluidHandlerItem, ISerializable
{
    private final ItemStack container;
    
    public L9AspectFluidHandlerItem(final ItemStack container, final boolean overflowProtection, final FluidReservoir... tanks) {
        super(overflowProtection, tanks);
        this.container = container;
    }
    
    public L9AspectFluidHandlerItem(final ItemStack container, final boolean overflowProtection, final int tankCount, final Supplier<FluidReservoir> tankFactory) {
        super(overflowProtection, tankCount, tankFactory);
        this.container = container;
    }
    
    @Nonnull
    public ItemStack getContainer() {
        return this.container;
    }
}
