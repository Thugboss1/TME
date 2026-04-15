// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import com.rwtema.extrautils2.api.machine.XUMachineGenerators;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import stanhebben.zenscript.annotations.ZenGetter;
import com.rwtema.extrautils2.api.machine.XUMachineCrusher;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import com.rwtema.extrautils2.RunnableClient;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import java.util.function.Function;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.api.machine.Machine;
import stanhebben.zenscript.annotations.ZenMethod;
import java.util.List;
import javax.annotation.Nonnull;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("extrautilities2.Tweaker.IMachineRegistry")
public class IMachineRegistry
{
    @ZenMethod
    public static IMachine createNewMachine(@Nonnull final String name, final int energyBufferSize, final int energyTransferLimit, final List<IMachineSlot> inputSlots, final List<IMachineSlot> outputSlots, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive) {
        return createNewMachine(name, energyBufferSize, energyTransferLimit, inputSlots, outputSlots, frontTexture, frontTextureActive, 16777215);
    }
    
    @ZenMethod
    public static IMachine createNewMachine(@Nonnull final String name, final int energyBufferSize, final int energyTransferLimit, final List<IMachineSlot> inputSlots, final List<IMachineSlot> outputSlots, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive, final int color) {
        return createNewMachine(name, energyBufferSize, energyTransferLimit, inputSlots, outputSlots, frontTexture, frontTextureActive, color, null, null, null, null, Machine.EnergyMode.USES_ENERGY);
    }
    
    @ZenMethod
    public static IMachine createNewGenerator(@Nonnull final String name, final int energyBufferSize, final int energyTransferLimit, final List<IMachineSlot> inputSlots, final List<IMachineSlot> outputSlots, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive) {
        return createNewGenerator(name, energyBufferSize, energyTransferLimit, inputSlots, outputSlots, frontTexture, frontTextureActive, 16777215);
    }
    
    @ZenMethod
    public static IMachine createNewGenerator(@Nonnull final String name, final int energyBufferSize, final int energyTransferLimit, final List<IMachineSlot> inputSlots, final List<IMachineSlot> outputSlots, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive, final int color) {
        return createNewMachine(name, energyBufferSize, energyTransferLimit, inputSlots, outputSlots, frontTexture, frontTextureActive, color, null, null, null, null, Machine.EnergyMode.GENERATES_ENERGY);
    }
    
    public static IMachine createNewMachine(@Nonnull String name, final int energyBufferSize, final int energyTransferLimit, final List<IMachineSlot> inputSlots, final List<IMachineSlot> outputSlots, @Nonnull final String frontTexture, @Nonnull final String frontTextureActive, final int color, @Nullable final String textureTop, @Nullable final String textureBase, @Nullable final String textureBottom, @Nullable final String textureTopOverlay, final Machine.EnergyMode energyMode) {
        if (name.indexOf(58) == -1) {
            name = "crafttweaker:" + name;
        }
        final List<MachineSlotItem> itemInputs = inputSlots.stream().map((Function<? super Object, ?>)ObjWrapper::getInternal).filter(s -> s instanceof MachineSlotItem).map(s -> s).collect((Collector<? super Object, ?, List<MachineSlotItem>>)Collectors.toList());
        final List<MachineSlotFluid> fluidInputs = inputSlots.stream().map((Function<? super Object, ?>)ObjWrapper::getInternal).filter(s -> s instanceof MachineSlotFluid).map(s -> s).collect((Collector<? super Object, ?, List<MachineSlotFluid>>)Collectors.toList());
        final List<MachineSlotItem> itemOutputs = outputSlots.stream().map((Function<? super Object, ?>)ObjWrapper::getInternal).filter(s -> s instanceof MachineSlotItem).map(s -> s).collect((Collector<? super Object, ?, List<MachineSlotItem>>)Collectors.toList());
        final List<MachineSlotFluid> fluidOutputs = outputSlots.stream().map((Function<? super Object, ?>)ObjWrapper::getInternal).filter(s -> s instanceof MachineSlotFluid).map(s -> s).collect((Collector<? super Object, ?, List<MachineSlotFluid>>)Collectors.toList());
        final Machine machine = new Machine(name, energyBufferSize, energyTransferLimit, itemInputs, fluidInputs, itemOutputs, fluidOutputs, frontTexture, frontTextureActive, energyMode, color, textureTop, textureBase, textureBottom, textureTopOverlay);
        GenericAction.run(() -> MachineRegistry.register(machine), "Creating new machine: " + machine.name);
        new RunnableClient() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                Textures.register(frontTexture, frontTextureActive, textureBase, textureBottom, textureTopOverlay, textureTop);
            }
        }.run();
        return new IMachine(machine);
    }
    
    @ZenMethod
    public static IMachine getMachine(String name) {
        if (name.indexOf(58) == -1) {
            name = "crafttweaker:" + name;
        }
        final Machine machine = MachineRegistry.getMachine(name);
        if (machine == null) {
            return null;
        }
        return new IMachine(machine);
    }
    
    @ZenMethod
    public static List<IMachine> getRegisteredMachineNames() {
        return MachineRegistry.getMachineValues().stream().map((Function<? super Object, ?>)IMachine::new).collect((Collector<? super Object, ?, List<IMachine>>)Collectors.toList());
    }
    
    @ZenGetter("crusher")
    public static IMachine getCrusher() {
        return new IMachine(XUMachineCrusher.INSTANCE);
    }
    
    @ZenGetter("enchanter")
    public static IMachine getEnchanter() {
        return new IMachine(XUMachineEnchanter.INSTANCE);
    }
    
    @ZenGetter("generator_furnace")
    public static IMachine getFurnaceGenerator() {
        return new IMachine(XUMachineGenerators.FURNACE_GENERATOR);
    }
    
    @ZenGetter("generator_survivalist")
    public static IMachine getSurvivalistGenerator() {
        return new IMachine(XUMachineGenerators.SURVIVALIST_GENERATOR);
    }
    
    @ZenGetter("generator_culinary")
    public static IMachine getCulinaryGenerator() {
        return new IMachine(XUMachineGenerators.CULINARY_GENERATOR);
    }
    
    @ZenGetter("generator_potion")
    public static IMachine getPotionGenerator() {
        return new IMachine(XUMachineGenerators.POTION_GENERATOR);
    }
    
    @ZenGetter("generator_tnt")
    public static IMachine getTntGenerator() {
        return new IMachine(XUMachineGenerators.TNT_GENERATOR);
    }
    
    @ZenGetter("generator_lava")
    public static IMachine getLavaGenerator() {
        return new IMachine(XUMachineGenerators.LAVA_GENERATOR);
    }
    
    @ZenGetter("generator_pink")
    public static IMachine getPinkGenerator() {
        return new IMachine(XUMachineGenerators.PINK_GENERATOR);
    }
    
    @ZenGetter("generator_netherstar")
    public static IMachine getNetherstarGenerator() {
        return new IMachine(XUMachineGenerators.NETHERSTAR_GENERATOR);
    }
    
    @ZenGetter("generator_ender")
    public static IMachine getEnderGenerator() {
        return new IMachine(XUMachineGenerators.ENDER_GENERATOR);
    }
    
    @ZenGetter("generator_redstone")
    public static IMachine getRedstoneGenerator() {
        return new IMachine(XUMachineGenerators.REDSTONE_GENERATOR);
    }
    
    @ZenGetter("generator_overclock")
    public static IMachine getOverclockGenerator() {
        return new IMachine(XUMachineGenerators.OVERCLOCK_GENERATOR);
    }
    
    @ZenGetter("generator_dragon")
    public static IMachine getDragonGenerator() {
        return new IMachine(XUMachineGenerators.DRAGON_GENERATOR);
    }
    
    @ZenGetter("generator_ice")
    public static IMachine getIceGenerator() {
        return new IMachine(XUMachineGenerators.ICE_GENERATOR);
    }
    
    @ZenGetter("generator_death")
    public static IMachine getDeathGenerator() {
        return new IMachine(XUMachineGenerators.DEATH_GENERATOR);
    }
    
    @ZenGetter("generator_enchant")
    public static IMachine getEnchantGenerator() {
        return new IMachine(XUMachineGenerators.ENCHANT_GENERATOR);
    }
    
    @ZenGetter("generator_slime")
    public static IMachine getSlimeGenerator() {
        return new IMachine(XUMachineGenerators.SLIME_GENERATOR);
    }
}
