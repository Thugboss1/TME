// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tweaker;

import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.stream.Collectors;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import java.util.List;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.api.liquid.WeightedLiquidStack;
import crafttweaker.api.item.WeightedItemStack;
import java.util.HashMap;
import crafttweaker.api.item.IIngredient;
import java.util.Map;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import com.rwtema.extrautils2.api.machine.Machine;

@ZenClass("extrautilities2.Tweaker.IMachine")
@ZenRegister
public class IMachine extends ObjWrapper<Machine>
{
    public IMachine(final Machine object) {
        super(object);
    }
    
    @ZenMethod
    public void addRecipe(final Map<String, IIngredient> inputs, final Map<String, Object> outputs, final int energy, final int time) {
        final HashMap<String, IIngredient> outMap = new HashMap<String, IIngredient>();
        final HashMap<String, Float> probMap = new HashMap<String, Float>();
        outputs.forEach((slot, obj) -> {
            if (obj instanceof WeightedItemStack) {
                probMap.put(slot, ((WeightedItemStack)obj).getChance());
                outMap.put(slot, ((WeightedItemStack)obj).getStack());
            }
            else if (obj instanceof WeightedLiquidStack) {
                probMap.put(slot, ((WeightedLiquidStack)obj).getChance());
                outMap.put(slot, ((WeightedLiquidStack)obj).getStack());
            }
            else if (obj instanceof IIngredient) {
                outMap.put(slot, obj);
            }
            return;
        });
        this.addRecipe(inputs, outMap, energy, time, probMap);
    }
    
    @ZenMethod
    public void addRecipe(final Map<String, IIngredient> inputs, final Map<String, IIngredient> outputs, final int energy, final int time, final Map<String, Float> probabilities) {
        final CrafttweakerMachineRecipe recipe = new CrafttweakerMachineRecipe(this.getInternal(), inputs, outputs, probabilities, energy, time);
        this.getInternal().recipes_registry.addRecipe(recipe);
    }
    
    @ZenMethod
    public void removeRecipe(final Map<String, IIngredient> inputs) {
        final Map<String, IItemStack> items = new HashMap<String, IItemStack>();
        final Map<String, ILiquidStack> fluids = new HashMap<String, ILiquidStack>();
        inputs.forEach((s, ingredient) -> {
            final List<ILiquidStack> liquids = ingredient.getLiquids();
            if (liquids != null && !liquids.isEmpty()) {
                fluids.put(s, liquids.iterator().next());
            }
            final List<IItemStack> items2 = ingredient.getItems();
            if (items2 != null && !items2.isEmpty()) {
                items.put(s, items2.iterator().next());
            }
            return;
        });
        this.removeRecipe(items, fluids);
    }
    
    @ZenMethod
    public void removeRecipe(final Map<String, IItemStack> items, final Map<String, ILiquidStack> fluids) {
        final Map<MachineSlotItem, ItemStack> itemMap = items.entrySet().stream().collect(Collectors.toMap(s -> ((Machine)this.object).itemInputs.stream().filter(t -> s.getKey().equals(t.name)).findFirst().orElse(null), s -> XUTweaker.createItemStack(s.getValue())));
        final Map<MachineSlotFluid, FluidStack> fluidMap = fluids.entrySet().stream().collect(Collectors.toMap(s -> ((Machine)this.object).fluidInputs.stream().filter(t -> s.getKey().equals(t.name)).findFirst().orElse(null), s -> XUTweaker.createFluidStack(s.getValue())));
        for (final IMachineRecipe recipe : ((Machine)this.object).recipes_registry) {
            if (recipe.matches(itemMap, fluidMap)) {
                ((Machine)this.object).recipes_registry.removeRecipe(recipe);
                break;
            }
        }
    }
    
    @ZenMethod
    public List<IMachineSlot> getInputSlots() {
        return Stream.concat((Stream<?>)((Machine)this.object).itemInputs.stream(), (Stream<?>)((Machine)this.object).fluidInputs.stream()).map((Function<? super Object, ?>)IMachineSlot::new).collect((Collector<? super Object, ?, List<IMachineSlot>>)Collectors.toList());
    }
    
    @ZenMethod
    public List<IMachineSlot> getOutputSlots() {
        return Stream.concat((Stream<?>)((Machine)this.object).itemOutputs.stream(), (Stream<?>)((Machine)this.object).fluidOutputs.stream()).map((Function<? super Object, ?>)IMachineSlot::new).collect((Collector<? super Object, ?, List<IMachineSlot>>)Collectors.toList());
    }
    
    @ZenMethod
    public IMachineSlot getSlot(final String slotName) {
        for (final MachineSlot slot : ((Machine)this.object).itemInputs) {
            if (slot.name.equals(slotName)) {
                return new IMachineSlot(slot);
            }
        }
        for (final MachineSlot slot : ((Machine)this.object).itemOutputs) {
            if (slot.name.equals(slotName)) {
                return new IMachineSlot(slot);
            }
        }
        for (final MachineSlot slot : ((Machine)this.object).fluidInputs) {
            if (slot.name.equals(slotName)) {
                return new IMachineSlot(slot);
            }
        }
        for (final MachineSlot slot : ((Machine)this.object).fluidOutputs) {
            if (slot.name.equals(slotName)) {
                return new IMachineSlot(slot);
            }
        }
        return null;
    }
}
