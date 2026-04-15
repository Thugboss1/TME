// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.apparatus;

import java.util.Iterator;
import net.minecraftforge.registries.IForgeRegistryEntry;
import me.paulf.wings.util.Util;
import java.util.Arrays;
import me.paulf.wings.server.config.WingsConfig;
import me.paulf.wings.util.HandlerSlot;
import me.paulf.wings.WingsMod;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.entity.EntityLivingBase;
import me.paulf.wings.util.CapabilityProviders;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import me.paulf.wings.util.CapabilityHolder;

public final class FlightApparatuses
{
    private static final CapabilityHolder<ItemStack, FlightApparatus, WingedState> HOLDER;
    
    private FlightApparatuses() {
    }
    
    public static boolean has(final ItemStack stack) {
        return ((CapabilityHolder.State<ItemStack, R>)FlightApparatuses.HOLDER.state()).has(stack, null);
    }
    
    @Nullable
    public static FlightApparatus get(final ItemStack stack) {
        return FlightApparatuses.HOLDER.state().get(stack, null);
    }
    
    public static <T extends FlightApparatus> CapabilityProviders.NonSerializingSingleBuilder<T> providerBuilder(final T instance) {
        return FlightApparatuses.HOLDER.state().providerBuilder(instance);
    }
    
    public static ItemStack find(final EntityLivingBase player) {
        return FlightApparatuses.HOLDER.state().find(player);
    }
    
    @CapabilityInject(FlightApparatus.class)
    static void inject(final Capability<FlightApparatus> capability) {
        FlightApparatuses.HOLDER.inject(capability);
    }
    
    static {
        HOLDER = CapabilityHolder.create(() -> new WingedAbsentState(), x$0 -> new WingedPresentState(x$0));
    }
    
    private static final class WingedAbsentState extends CapabilityHolder.AbsentState<ItemStack, FlightApparatus> implements WingedState
    {
        @Override
        public ItemStack find(final EntityLivingBase player) {
            return ItemStack.field_190927_a;
        }
    }
    
    private static final class WingedPresentState extends CapabilityHolder.PresentState<ItemStack, FlightApparatus> implements WingedState
    {
        private WingedPresentState(final Capability<FlightApparatus> capability) {
            super(capability);
        }
        
        @Override
        public ItemStack find(final EntityLivingBase player) {
            for (final HandlerSlot slot : WingsMod.instance().getWingsAccessor().enumerate(player)) {
                final ItemStack stack = slot.get();
                if (((CapabilityHolder.PresentState<ItemStack, R>)this).has(stack, null)) {
                    return stack;
                }
                if (!stack.func_190926_b() && Arrays.asList(WingsConfig.wearObstructions).contains(Util.getName((IForgeRegistryEntry<?>)stack.func_77973_b()).toString())) {
                    break;
                }
            }
            return ItemStack.field_190927_a;
        }
    }
    
    private interface WingedState extends CapabilityHolder.State<ItemStack, FlightApparatus>
    {
        ItemStack find(final EntityLivingBase p0);
    }
}
