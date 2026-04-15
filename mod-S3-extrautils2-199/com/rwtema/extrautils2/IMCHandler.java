// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2;

import net.minecraft.item.ItemStack;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.recipes.GenericMachineRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTBase;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.List;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import com.rwtema.extrautils2.utils.helpers.NBTHelper;
import com.rwtema.extrautils2.api.machine.Machine;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.event.FMLInterModComms;

public class IMCHandler
{
    public static void handle(final FMLInterModComms.IMCMessage message) {
        try {
            final ModContainer modContainer = Loader.instance().getIndexedModList().get(message.getSender());
            final String key = message.key;
            switch (key) {
                case "addMachineRecipe": {
                    addMachineRecipe(message.getNBTValue(), modContainer);
                    break;
                }
                case "addMachine": {
                    addMachine(message.getNBTValue(), modContainer);
                    break;
                }
            }
        }
        catch (final Throwable err) {
            final CrashReport report = new CrashReport("Error while processing IMC message from sender " + message.getSender(), err);
            report.func_85058_a("Sender").func_71507_a("ModID", (Object)message.getSender());
            final CrashReportCategory category = report.func_85058_a("IMC Message");
            category.func_71507_a("Message Key", (Object)message.key);
            category.func_71507_a("Message Type", (Object)message.getMessageType().toString());
            category.func_189529_a("Message", () -> {
                if (message.isStringMessage()) {
                    return message.getStringValue();
                }
                if (message.isItemStackMessage()) {
                    return message.getItemStackValue().toString();
                }
                if (message.isNBTMessage()) {
                    return message.getNBTValue().toString();
                }
                if (message.isResourceLocationMessage()) {
                    return message.getResourceLocationValue().toString();
                }
                if (message.isFunctionMessage()) {
                    return "Function:[" + message.getMessageType() + "]";
                }
                throw new IllegalArgumentException(message + " is not supported");
            });
            throw new ReportedException(report);
        }
    }
    
    public static void addMachine(final NBTTagCompound tag, final ModContainer modContainer) {
        final String machine = tag.func_74779_i("machine");
        final String energy_mode = tag.func_74779_i(tag.func_74779_i("energy_mode")).toUpperCase();
        final Machine.EnergyMode energyMode = Machine.EnergyMode.valueOf(energy_mode);
        final int energyBufferSize = tag.func_74762_e("energy_buffer");
        final int energyTransferLimit = tag.func_74762_e("energy_transfer");
        final int color = tag.func_74764_b("color") ? tag.func_74762_e("color") : 16777215;
        final String textureTop = NBTHelper.getStringOrNull(tag, "texture_top");
        final String textureTopOverlay = NBTHelper.getStringOrNull(tag, "texture_top_overlay");
        final String textureBase = NBTHelper.getStringOrNull(tag, "texture_base");
        final String textureBottom = NBTHelper.getStringOrNull(tag, "texture_bottom");
        final String frontTexture = tag.func_74779_i("texture_front_off");
        final String frontTextureActive = tag.func_74779_i("texture_front_on");
        final List<MachineSlotItem> itemInputs = NBTHelper.processList(NBTHelper.getTagListAnyType(tag, "item_inputs"), IMCHandler::getItemSlot);
        final List<MachineSlotItem> itemOutputs = NBTHelper.processList(NBTHelper.getTagListAnyType(tag, "item_outputs"), IMCHandler::getItemSlot);
        final List<MachineSlotFluid> fluidInputs = NBTHelper.processList(NBTHelper.getTagListAnyType(tag, "fluid_inputs"), IMCHandler::getFluidSlot);
        final List<MachineSlotFluid> fluidOutputs = NBTHelper.processList(NBTHelper.getTagListAnyType(tag, "fluid_outputs"), IMCHandler::getFluidSlot);
        final Machine actualMachine = new Machine(machine, energyBufferSize, energyTransferLimit, itemInputs, fluidInputs, itemOutputs, fluidOutputs, frontTexture, frontTextureActive, energyMode, color, textureTop, textureBase, textureBottom, textureTopOverlay);
        if (tag.func_150297_b("default_energy", 99)) {
            actualMachine.defaultEnergy = tag.func_74762_e("default_energy");
        }
        if (tag.func_150297_b("default_time", 99)) {
            actualMachine.defaultProcessingTime = tag.func_74762_e("default_time");
        }
        MachineRegistry.register(actualMachine, modContainer);
    }
    
    public static MachineSlotItem getItemSlot(final NBTBase base) {
        if (base.func_74732_a() == 8) {
            return new MachineSlotItem(((NBTTagString)base).func_150285_a_());
        }
        final NBTTagCompound nbt = (NBTTagCompound)base;
        final String name = nbt.func_74779_i("name");
        final boolean optional = nbt.func_74767_n("optional");
        final int capacity = nbt.func_74764_b("capacity") ? nbt.func_74762_e("capacity") : 64;
        final int col = nbt.func_74764_b("color") ? nbt.func_74762_e("color") : -1;
        final String texture = NBTHelper.getStringOrNull(nbt, "background_texture");
        return new MachineSlotItem(name, col, optional, texture, capacity);
    }
    
    public static MachineSlotFluid getFluidSlot(final NBTBase base) {
        if (base.func_74732_a() == 8) {
            return new MachineSlotFluid(((NBTTagString)base).func_150285_a_());
        }
        final NBTTagCompound nbt = (NBTTagCompound)base;
        final String name = nbt.func_74779_i("name");
        final boolean optional = nbt.func_74767_n("optional");
        final int capacity = nbt.func_74764_b("capacity") ? nbt.func_74762_e("capacity") : 64;
        final int col = nbt.func_74764_b("color") ? nbt.func_74762_e("color") : -1;
        final FluidStack filterstack = nbt.func_74764_b("fluid_filter") ? FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid_filter")) : null;
        return new MachineSlotFluid(name, capacity, col, optional, filterstack);
    }
    
    public static void addMachineRecipe(final NBTTagCompound tag, final ModContainer modContainer) {
        final String machineKey = tag.func_74779_i("machine");
        final Machine machine = MachineRegistry.getMachine(machineKey);
        if (machine == null) {
            return;
        }
        final GenericMachineRecipe.Builder builder = new GenericMachineRecipe.Builder(machine);
        final boolean hasEnergy = tag.func_150297_b("energy", 99);
        final boolean hasRF = tag.func_150297_b("rf_rate", 99);
        final boolean hasProcessingTime = tag.func_150297_b("time", 99);
        final int energy = tag.func_74762_e("energy");
        final float rf = tag.func_74760_g("rf_rate");
        final int time = tag.func_74762_e("time");
        if (hasEnergy && hasProcessingTime) {
            builder.setEnergy(energy).setProcessingTime(time);
        }
        else if (hasEnergy && hasRF) {
            builder.setRFRate(energy, rf);
        }
        else if (hasProcessingTime && hasRF) {
            builder.setEnergy((int)Math.ceil(time * rf));
            builder.setProcessingTime(time);
        }
        else {
            if (hasEnergy) {
                builder.setEnergy(energy);
            }
            if (hasProcessingTime) {
                builder.setProcessingTime(time);
            }
        }
        final Iterable<MachineSlot<?>> allSlots = Iterables.concat((Iterable)machine.itemInputs, (Iterable)machine.itemOutputs, (Iterable)machine.fluidInputs, (Iterable)machine.fluidOutputs);
        for (final MachineSlot<?> slot : allSlots) {
            if (!slot.optional && !tag.func_74764_b(slot.name)) {
                throw new IllegalArgumentException("Missing slot " + slot.name + " in tag " + tag.toString());
            }
            if (!tag.func_74764_b(slot.name + "_probability")) {
                continue;
            }
            builder.setProbability(slot, tag.func_74760_g(slot.name + "_probability"));
        }
        for (final MachineSlotItem slot2 : machine.itemInputs) {
            final String name = slot2.name;
            if (!tag.func_74764_b(name)) {
                continue;
            }
            int amount = -1;
            if (tag.func_150297_b(name + "_amount", 99)) {
                amount = tag.func_74762_e(name + "_amount");
            }
            final NBTBase base = tag.func_74781_a(name);
            if (base.func_74732_a() == 8) {
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setItemInput(slot2, ((NBTTagString)base).func_150285_a_(), amount);
            }
            else if (base.func_74732_a() == 10) {
                final ItemStack stack = StackHelper.loadFromNBT((NBTTagCompound)base);
                if (amount == -1) {
                    amount = StackHelper.getStacksize(stack);
                }
                builder.setItemInput(slot2, stack, amount);
            }
            else {
                if (base.func_74732_a() != 9) {
                    throw new IllegalArgumentException("Unable to process Item Input " + base);
                }
                final List<ItemStack> list = NBTHelper.getItemStackRecipeEntry(base);
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setItemInput(slot2, list, amount);
            }
        }
        for (final MachineSlotItem slot2 : machine.itemOutputs) {
            final String name = slot2.name;
            if (!tag.func_74764_b(name)) {
                continue;
            }
            int amount = -1;
            if (tag.func_150297_b(name + "_amount", 99)) {
                amount = tag.func_74762_e(name + "_amount");
            }
            final NBTBase base = tag.func_74781_a(name);
            if (base.func_74732_a() == 8) {
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setItemOutput(slot2, ((NBTTagString)base).func_150285_a_(), amount);
            }
            else if (base.func_74732_a() == 10) {
                final ItemStack stack = StackHelper.loadFromNBT((NBTTagCompound)base);
                if (amount == -1) {
                    amount = StackHelper.getStacksize(stack);
                }
                builder.setItemOutput(slot2, stack, amount);
            }
            else {
                if (base.func_74732_a() != 9) {
                    throw new IllegalArgumentException("Unable to process Item Output " + base);
                }
                final List<ItemStack> list = NBTHelper.getItemStackRecipeEntry(base);
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setItemOutput(slot2, list, amount);
            }
        }
        for (final MachineSlotFluid slot3 : machine.fluidInputs) {
            final String name = slot3.name;
            if (!tag.func_74764_b(name)) {
                continue;
            }
            int amount = -1;
            if (tag.func_150297_b(name + "_amount", 99)) {
                amount = tag.func_74762_e(name + "_amount");
            }
            final NBTBase base = tag.func_74781_a(name);
            if (base.func_74732_a() == 8) {
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setFluidInputFluidName(slot3, ((NBTTagString)base).func_150285_a_(), amount);
            }
            else if (base.func_74732_a() == 10) {
                final FluidStack stack2 = FluidStack.loadFluidStackFromNBT((NBTTagCompound)base);
                if (amount == -1) {
                    amount = stack2.amount;
                }
                builder.setFluidInputFluidStack(slot3, stack2, amount);
            }
            else {
                if (base.func_74732_a() != 9) {
                    throw new IllegalArgumentException("Unable to process Fluid Input " + base);
                }
                final List<String> list2 = NBTHelper.getFluidStackRecipeEntry(base);
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setFluidInputFluidNameList(slot3, list2, amount);
            }
        }
        for (final MachineSlotFluid slot3 : machine.fluidOutputs) {
            final String name = slot3.name;
            if (!tag.func_74764_b(name)) {
                continue;
            }
            int amount = -1;
            if (tag.func_150297_b(name + "_amount", 99)) {
                amount = tag.func_74762_e(name + "_amount");
            }
            final NBTBase base = tag.func_74781_a(name);
            if (base.func_74732_a() == 8) {
                if (amount == -1) {
                    throw new IllegalArgumentException("Unspecified amount");
                }
                builder.setFluidOutput(slot3, ((NBTTagString)base).func_150285_a_(), amount);
            }
            else {
                if (base.func_74732_a() != 10) {
                    throw new IllegalArgumentException("Unable to process Fluid Output " + base);
                }
                final FluidStack stack2 = FluidStack.loadFluidStackFromNBT((NBTTagCompound)base);
                if (amount == -1) {
                    amount = stack2.amount;
                }
                builder.setFluidOutput(slot3, stack2, amount);
            }
        }
        machine.recipes_registry.addRecipe(builder.build(), modContainer);
    }
}
