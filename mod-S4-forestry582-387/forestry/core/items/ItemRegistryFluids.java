// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

import java.util.EnumMap;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.item.ItemStack;
import forestry.core.fluids.Fluids;
import java.util.Map;

public class ItemRegistryFluids extends ItemRegistry
{
    public final ItemFluidContainerForestry canEmpty;
    public final ItemFluidContainerForestry waxCapsuleEmpty;
    public final ItemFluidContainerForestry refractoryEmpty;
    private final Map<EnumContainerType, ItemFluidContainerForestry> containers;
    
    public ItemStack getContainer(final EnumContainerType type, final Fluids fluid) {
        return this.getContainer(type, fluid.getFluid());
    }
    
    public ItemStack getContainer(final EnumContainerType type, final Fluid fluid) {
        final ItemStack container = new ItemStack((Item)this.containers.get(type));
        final IFluidHandler fluidHandler = (IFluidHandler)FluidUtil.getFluidHandler(container);
        if (fluidHandler != null) {
            fluidHandler.fill(new FluidStack(fluid, Integer.MAX_VALUE), true);
            return container;
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemRegistryFluids() {
        this.containers = new EnumMap<EnumContainerType, ItemFluidContainerForestry>(EnumContainerType.class);
        this.canEmpty = ItemRegistry.registerItem(new ItemFluidContainerForestry(EnumContainerType.CAN), "can");
        this.waxCapsuleEmpty = ItemRegistry.registerItem(new ItemFluidContainerForestry(EnumContainerType.CAPSULE), "capsule");
        this.refractoryEmpty = ItemRegistry.registerItem(new ItemFluidContainerForestry(EnumContainerType.REFRACTORY), "refractory");
        this.containers.put(EnumContainerType.CAN, this.canEmpty);
        this.containers.put(EnumContainerType.CAPSULE, this.waxCapsuleEmpty);
        this.containers.put(EnumContainerType.REFRACTORY, this.refractoryEmpty);
    }
}
