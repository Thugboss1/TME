// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.client.apparatus;

import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import me.paulf.wings.util.CapabilityProviders;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import me.paulf.wings.util.CapabilityHolder;

public final class FlightApparatusViews
{
    private static final CapabilityHolder<ItemStack, FlightApparatusView, CapabilityHolder.State<ItemStack, FlightApparatusView>> HOLDER;
    
    private FlightApparatusViews() {
    }
    
    public static FlightApparatusView create(final WingForm<?> form) {
        return () -> form;
    }
    
    public static boolean has(final ItemStack stack) {
        return FlightApparatusViews.HOLDER.state().has(stack, null);
    }
    
    @Nullable
    public static FlightApparatusView get(final ItemStack stack) {
        return FlightApparatusViews.HOLDER.state().get(stack, null);
    }
    
    public static <T extends FlightApparatusView> CapabilityProviders.NonSerializingSingleBuilder<T> providerBuilder(final T instance) {
        return FlightApparatusViews.HOLDER.state().providerBuilder(instance);
    }
    
    @CapabilityInject(FlightApparatusView.class)
    static void inject(final Capability<FlightApparatusView> capability) {
        FlightApparatusViews.HOLDER.inject(capability);
    }
    
    static {
        HOLDER = CapabilityHolder.create();
    }
}
