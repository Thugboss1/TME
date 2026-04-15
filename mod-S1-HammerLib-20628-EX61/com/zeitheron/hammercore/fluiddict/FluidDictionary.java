// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.fluiddict;

import javax.annotation.Nonnull;
import com.google.common.collect.Maps;
import org.apache.logging.log4j.LogManager;
import java.util.ArrayList;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;

public class FluidDictionary
{
    public static final Logger log;
    private static boolean hasInit;
    private static final Map<String, List<String>> idToFn;
    private static final Map<String, String> fnToId;
    private static final Map<String, NonNullList<FluidStack>> fnToStack;
    
    private static void initVanillaEntries() {
        if (!FluidDictionary.hasInit) {
            registerFluid(FluidRegistry.WATER, "water");
            registerFluid(FluidRegistry.LAVA, "lava");
            FluidDictionary.hasInit = true;
        }
    }
    
    public static void registerFluid(final Fluid fluid, final String fname) {
        registerFluid(fluid, fname, null);
    }
    
    public static void registerFluid(final Fluid fluid, final String fname, final NBTTagCompound fluidTags) {
        registerFluid(new FluidStack(fluid, 1, fluidTags), fname);
    }
    
    public static void registerFluid(final FluidStack fluid, final String fname) {
        if (isEmpty(fluid)) {
            FluidDictionary.log.warn("Invalid registration attempt for a Fluid Dictionary fluid with name %s has occurred. The registration has been denied to prevent crashes. The mod responsible for the registration needs to correct this.", (Object)fname);
            return;
        }
        final String id = getFluidId(fluid);
        getNamesByFluidId(id).add(fname);
        FluidDictionary.fnToId.put(fname, id);
        getFluidsByName(fname).add((Object)fluid);
        MinecraftForge.EVENT_BUS.post((Event)new FluidRegisterEvent(fname, fluid));
    }
    
    public static List<String> getNamesByFluidId(final String id) {
        List<String> l = FluidDictionary.idToFn.get(id);
        if (l == null) {
            FluidDictionary.idToFn.put(id, l = new ArrayList<String>());
        }
        return l;
    }
    
    public static NonNullList<FluidStack> getFluidsByName(final String fname) {
        NonNullList<FluidStack> l = FluidDictionary.fnToStack.get(fname);
        if (l == null) {
            FluidDictionary.fnToStack.put(fname, l = (NonNullList<FluidStack>)NonNullList.func_191196_a());
        }
        return l;
    }
    
    public static String getFluidId(final FluidStack stack) {
        if (isEmpty(stack)) {
            return "";
        }
        return FluidRegistry.getFluidName(stack) + "^" + stack.tag;
    }
    
    public static String[] getFluidNames() {
        return FluidDictionary.fnToId.keySet().toArray(new String[0]);
    }
    
    public static boolean isEmpty(final FluidStack stack) {
        return stack == null || stack.amount < 1 || stack.getFluid() == null;
    }
    
    static {
        log = LogManager.getLogger("Fluid Dictionary");
        FluidDictionary.hasInit = false;
        idToFn = Maps.newHashMapWithExpectedSize(96);
        fnToId = Maps.newHashMapWithExpectedSize(96);
        fnToStack = Maps.newHashMapWithExpectedSize(96);
        initVanillaEntries();
    }
    
    public static class FluidRegisterEvent extends Event
    {
        private final String Name;
        private final FluidStack Fluid;
        
        public FluidRegisterEvent(final String name, @Nonnull final FluidStack fluid) {
            this.Name = name;
            this.Fluid = fluid;
        }
        
        public String getName() {
            return this.Name;
        }
        
        @Nonnull
        public FluidStack getFluid() {
            return this.Fluid;
        }
    }
}
