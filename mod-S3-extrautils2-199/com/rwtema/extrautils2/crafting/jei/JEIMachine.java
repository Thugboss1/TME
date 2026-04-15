// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import java.util.Collections;
import gnu.trove.map.TObjectFloatMap;
import com.google.common.collect.Iterables;
import java.awt.Color;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.google.common.collect.ImmutableMap;
import com.rwtema.extrautils2.api.machine.MachineSlot;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.ArrayList;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.recipe.BlankRecipeWrapper;
import java.util.Map;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.recipe.IRecipeWrapper;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.HashMap;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import com.google.common.collect.UnmodifiableIterator;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.machine.BlockMachine;
import javax.annotation.Nonnull;
import mezz.jei.api.IGuiHelper;
import com.rwtema.extrautils2.gui.backend.WidgetFluidBase;
import com.rwtema.extrautils2.gui.backend.DynamicGui;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IDrawableAnimated;
import com.rwtema.extrautils2.api.machine.Machine;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.ingredients.IIngredientRenderer;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.BlankRecipeCategory;

public class JEIMachine extends BlankRecipeCategory<JEIMachineRecipe.Wrapper> implements IRecipeCategory<JEIMachineRecipe.Wrapper>
{
    public static final int height;
    public static final int sloty;
    public static final int texty;
    public static final int padding;
    public static final int arrowy;
    static IIngredientHelper<ItemStack> helper;
    static IIngredientRenderer<ItemStack> renderer;
    public final int width;
    public final IDrawableStatic arrowBack;
    final Machine machine;
    private final IDrawableAnimated arrow;
    IDrawable slotDrawable;
    IDrawable background;
    IDrawable fluidTank;
    IDrawable fluidTankTicks;
    
    public JEIMachine(final Machine machine) {
        this.slotDrawable = (IDrawable)XUJEIPlugin.jeiHelpers.getGuiHelper().getSlotDrawable();
        this.machine = machine;
        this.width = (machine.itemInputs.size() + machine.fluidInputs.size() + machine.itemOutputs.size() + machine.fluidOutputs.size()) * 22 + 4 + 22;
        final IGuiHelper guiHelper = XUJEIPlugin.jeiHelpers.getGuiHelper();
        this.background = (IDrawable)guiHelper.createBlankDrawable(this.width, JEIMachine.height);
        this.arrowBack = guiHelper.createDrawable(DynamicGui.texWidgets, 98, 0, 22, 16);
        final IDrawableStatic arrowDrawable = guiHelper.createDrawable(DynamicGui.texWidgets, 98, 16, 22, 16);
        this.arrow = guiHelper.createAnimatedDrawable(arrowDrawable, 200, IDrawableAnimated.StartDirection.LEFT, false);
        final int i = 0;
        this.fluidTank = (IDrawable)guiHelper.createDrawable(DynamicGui.texWidgets, WidgetFluidBase.ux[i], WidgetFluidBase.uy[i], WidgetFluidBase.uw[i], WidgetFluidBase.uh[i]);
        this.fluidTankTicks = (IDrawable)new DrawableConcat().add((IDrawable)guiHelper.createDrawable(DynamicGui.texWidgets, WidgetFluidBase.ux2[i], WidgetFluidBase.uy2[i], WidgetFluidBase.uw2[i], WidgetFluidBase.uh[i] - 2), 0, 0).add((IDrawable)guiHelper.createDrawable(DynamicGui.texWidgets, WidgetFluidBase.ux2[i] + WidgetFluidBase.uw2[i], WidgetFluidBase.uy2[i], WidgetFluidBase.uw2[i], WidgetFluidBase.uh[i] - 2), WidgetFluidBase.uw[i] - 2 - WidgetFluidBase.uw2[i], 0);
    }
    
    @Nonnull
    public static String getString(final Machine machine) {
        return "xu2_machine_" + machine.name;
    }
    
    @Nonnull
    public String getUid() {
        return getString(this.machine);
    }
    
    @Nonnull
    public String getTitle() {
        return BlockMachine.getDisplayName(this.machine);
    }
    
    @Nonnull
    public String getModName() {
        return "extrautils2";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
        int x = 0;
        for (final MachineSlotFluid ignored : this.machine.fluidInputs) {
            this.fluidTank.draw(minecraft, x, JEIMachine.sloty + 9 - WidgetFluidBase.uh[0] / 2);
            x += 4 + this.fluidTank.getWidth();
        }
        for (final MachineSlotItem ignored2 : this.machine.itemInputs) {
            this.slotDrawable.draw(minecraft, x, JEIMachine.sloty);
            x += 22;
        }
        this.arrowBack.draw(minecraft, x, JEIMachine.arrowy);
        x += 26;
        for (final MachineSlotItem ignored2 : this.machine.itemOutputs) {
            this.slotDrawable.draw(minecraft, x, JEIMachine.sloty);
            x += 22;
        }
        for (final MachineSlotFluid ignored : this.machine.fluidOutputs) {
            this.fluidTank.draw(minecraft, x, JEIMachine.sloty + 9 - WidgetFluidBase.uh[0] / 2);
            x += 4 + this.fluidTank.getWidth();
        }
        this.arrow.draw(minecraft, this.machine.fluidInputs.size() * (4 + this.fluidTank.getWidth()) + this.machine.itemInputs.size() * 22, JEIMachine.arrowy);
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final JEIMachineRecipe.Wrapper recipeWrapper, @Nonnull final IIngredients ingredients) {
        final JEIMachineRecipe recipe = recipeWrapper.parentRecipe;
        final IGuiFluidStackGroup fluidStackGroup = recipeLayout.getFluidStacks();
        final IGuiItemStackGroup itemStackGroup = recipeLayout.getItemStacks();
        int x = 0;
        int itemIndex = 0;
        int fluidIndex = 0;
        final HashMap<MachineSlotFluid, IGuiIngredient<FluidStack>> fluidinputStackGuiSlots = new HashMap<MachineSlotFluid, IGuiIngredient<FluidStack>>();
        for (final MachineSlotFluid fluidInput : this.machine.fluidInputs) {
            this.addFluidSlot(fluidStackGroup, x, fluidIndex, fluidInput);
            final IGuiIngredient<FluidStack> iGuiIngredient = (IGuiIngredient<FluidStack>)fluidStackGroup.getGuiIngredients().get(fluidIndex);
            fluidinputStackGuiSlots.put(fluidInput, iGuiIngredient);
            fluidStackGroup.set(fluidIndex, (List)recipe.fluids.get(fluidInput));
            x += 22;
            ++fluidIndex;
        }
        final HashMap<MachineSlotItem, IGuiIngredient<ItemStack>> inputStackGuiSlots = new HashMap<MachineSlotItem, IGuiIngredient<ItemStack>>();
        final List<MachineSlotItem> itemInputs = (List<MachineSlotItem>)this.machine.itemInputs;
        for (final MachineSlotItem slot : itemInputs) {
            itemStackGroup.init(itemIndex, true, x, JEIMachine.sloty);
            final IGuiIngredient<ItemStack> iGuiIngredient2 = (IGuiIngredient<ItemStack>)itemStackGroup.getGuiIngredients().get(itemIndex);
            inputStackGuiSlots.put(slot, iGuiIngredient2);
            itemStackGroup.set(itemIndex, (List)recipe.inputs.get(slot));
            x += 22;
            ++itemIndex;
        }
        x += 26;
        final HashMap<MachineSlotItem, Integer> itemOutputStacks = new HashMap<MachineSlotItem, Integer>();
        for (final MachineSlotItem slot2 : this.machine.itemOutputs) {
            itemStackGroup.init(itemIndex, false, x, JEIMachine.sloty);
            itemStackGroup.set(itemIndex, (List)ImmutableList.of());
            itemOutputStacks.put(slot2, itemIndex);
            ++itemIndex;
            x += 22;
        }
        final HashMap<MachineSlotFluid, Integer> fluidOutputStacks = new HashMap<MachineSlotFluid, Integer>();
        for (final MachineSlotFluid slot3 : this.machine.fluidOutputs) {
            this.addFluidSlot(fluidStackGroup, x, fluidIndex, slot3);
            fluidStackGroup.set(fluidIndex, (List)ImmutableList.of());
            fluidOutputStacks.put(slot3, fluidIndex);
            ++fluidIndex;
            x += 22;
        }
        recipeWrapper.localFluidInputSlots = fluidinputStackGuiSlots;
        recipeWrapper.localFluidOutputSlots = fluidOutputStacks;
        recipeWrapper.fluidGroupSlots = (IGuiIngredientGroup<FluidStack>)fluidStackGroup;
        recipeWrapper.localItemInputSlots = inputStackGuiSlots;
        recipeWrapper.localItemOutputSlots = itemOutputStacks;
        recipeWrapper.itemGroupSlots = (IGuiIngredientGroup<ItemStack>)itemStackGroup;
    }
    
    private void addFluidSlot(final IGuiFluidStackGroup fluidStacks, final int x, final int itemIndex, final MachineSlotFluid slot) {
        fluidStacks.init(itemIndex, false, x + 1, JEIMachine.sloty + 1 + 9 - WidgetFluidBase.uh[0] / 2, this.fluidTank.getWidth() - 2, this.fluidTank.getHeight() - 2, slot.stackCapacity, true, this.fluidTankTicks);
    }
    
    static {
        padding = 4;
        height = JEIMachine.padding + 18 + 4 + 9 + 9 + JEIMachine.padding;
        sloty = JEIMachine.padding;
        texty = JEIMachine.padding + 18 + 4;
        arrowy = JEIMachine.sloty;
    }
    
    public static class Handler implements IRecipeHandler<JEIMachineRecipe>
    {
        static Handler INSTANCE;
        
        @Nonnull
        public Class<JEIMachineRecipe> getRecipeClass() {
            return JEIMachineRecipe.class;
        }
        
        @Nonnull
        public String getRecipeCategoryUid() {
            throw new IllegalStateException();
        }
        
        @Nonnull
        public String getRecipeCategoryUid(@Nonnull final JEIMachineRecipe recipe) {
            return JEIMachine.getString(recipe.machine);
        }
        
        @Nonnull
        public IRecipeWrapper getRecipeWrapper(@Nonnull final JEIMachineRecipe recipe) {
            return (IRecipeWrapper)recipe.createWrapper();
        }
        
        public boolean isRecipeValid(@Nonnull final JEIMachineRecipe recipe) {
            return true;
        }
        
        static {
            Handler.INSTANCE = new Handler();
        }
    }
    
    public static class JEIMachineRecipe
    {
        public Machine machine;
        public IMachineRecipe recipe;
        public Map<MachineSlotItem, List<ItemStack>> inputs;
        public Map<MachineSlotFluid, List<FluidStack>> fluids;
        
        public JEIMachineRecipe(final Machine machine, final IMachineRecipe recipe, final Map<MachineSlotItem, List<ItemStack>> inputs, final Map<MachineSlotFluid, List<FluidStack>> fluids) {
            this.machine = machine;
            this.recipe = recipe;
            this.inputs = inputs;
            this.fluids = fluids;
        }
        
        public Wrapper createWrapper() {
            return new Wrapper(this);
        }
        
        public static class Wrapper extends BlankRecipeWrapper implements IRecipeWrapper
        {
            public final JEIMachineRecipe parentRecipe;
            public HashMap<MachineSlotFluid, IGuiIngredient<FluidStack>> localFluidInputSlots;
            public HashMap<MachineSlotFluid, Integer> localFluidOutputSlots;
            public IGuiIngredientGroup<FluidStack> fluidGroupSlots;
            public HashMap<MachineSlotItem, IGuiIngredient<ItemStack>> localItemInputSlots;
            public HashMap<MachineSlotItem, Integer> localItemOutputSlots;
            public IGuiIngredientGroup<ItemStack> itemGroupSlots;
            
            public Wrapper(final JEIMachineRecipe parentRecipe) {
                this.parentRecipe = parentRecipe;
            }
            
            public void getIngredients(@Nonnull final IIngredients ingredients) {
                final ArrayList<List<ItemStack>> objects = new ArrayList<List<ItemStack>>();
                for (final MachineSlotItem slot : this.parentRecipe.machine.itemInputs) {
                    final List<ItemStack> stacks = this.parentRecipe.inputs.get(slot);
                    if (stacks != null) {
                        objects.add(stacks);
                    }
                }
                ingredients.setInputLists((Class)ItemStack.class, (List)objects);
                final ArrayList<List<FluidStack>> fluidObjects = new ArrayList<List<FluidStack>>();
                for (final MachineSlotFluid slot2 : this.parentRecipe.machine.fluidInputs) {
                    final List<FluidStack> list = this.parentRecipe.fluids.get(slot2);
                    if (list != null) {
                        fluidObjects.add(list);
                    }
                }
                ingredients.setInputLists((Class)FluidStack.class, (List)fluidObjects);
                final Map<MachineSlotItem, ItemStack> items = this.buildMap((List<MachineSlotItem>)this.parentRecipe.machine.itemInputs, this.parentRecipe.inputs);
                final Map<MachineSlotFluid, FluidStack> fluids = this.buildMap((List<MachineSlotFluid>)this.parentRecipe.machine.fluidInputs, this.parentRecipe.fluids);
                final Map<MachineSlotItem, ItemStack> itemOutputs = this.parentRecipe.recipe.getItemOutputs(items, fluids);
                final List<ItemStack> collect = itemOutputs.values().stream().filter(StackHelper::isNonNull).collect((Collector<? super ItemStack, ?, List<ItemStack>>)Collectors.toList());
                ingredients.setOutputs((Class)ItemStack.class, (List)collect);
                final Map<MachineSlotFluid, FluidStack> fluidOutputs = this.parentRecipe.recipe.getFluidOutputs(items, fluids);
                final List<FluidStack> collect2 = fluidOutputs.values().stream().filter(Objects::nonNull).collect((Collector<? super FluidStack, ?, List<FluidStack>>)Collectors.toList());
                ingredients.setOutputs((Class)FluidStack.class, (List)collect2);
            }
            
            public <K extends MachineSlot<V>, V> Map<K, V> buildMap(final List<K> list, final Map<K, List<V>> inputs) {
                final ImmutableMap.Builder<K, V> builder = (ImmutableMap.Builder<K, V>)ImmutableMap.builder();
                for (final K k : list) {
                    final List<V> objects = inputs.get(k);
                    if (objects != null) {
                        objects.stream().findAny().ifPresent(v -> builder.put((Object)k, v));
                    }
                }
                return (Map<K, V>)builder.build();
            }
            
            public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
                if (this.localItemInputSlots == null || this.localItemOutputSlots == null || this.itemGroupSlots == null) {
                    return;
                }
                final HashMap<MachineSlotItem, ItemStack> itemStacks = new HashMap<MachineSlotItem, ItemStack>();
                for (final MachineSlotItem slot : this.parentRecipe.machine.itemInputs) {
                    itemStacks.put(slot, (ItemStack)this.localItemInputSlots.get(slot).getDisplayedIngredient());
                }
                final HashMap<MachineSlotFluid, FluidStack> fluidStacks = new HashMap<MachineSlotFluid, FluidStack>();
                for (final MachineSlotFluid slot2 : this.parentRecipe.machine.fluidInputs) {
                    fluidStacks.put(slot2, (FluidStack)this.localFluidInputSlots.get(slot2).getDisplayedIngredient());
                }
                if (!this.parentRecipe.recipe.matches(itemStacks, fluidStacks)) {
                    for (final MachineSlotItem slotItem : this.parentRecipe.machine.itemOutputs) {
                        this.itemGroupSlots.set((int)this.localItemOutputSlots.get(slotItem), (List)ImmutableList.of());
                    }
                    for (final MachineSlotFluid slot2 : this.parentRecipe.machine.fluidOutputs) {
                        this.fluidGroupSlots.set((int)this.localFluidOutputSlots.get(slot2), (List)ImmutableList.of());
                    }
                    return;
                }
                final Map<MachineSlotItem, ItemStack> itemOutputs = this.parentRecipe.recipe.getItemOutputsJEI(itemStacks, fluidStacks);
                for (final MachineSlotItem slotItem2 : this.parentRecipe.machine.itemOutputs) {
                    final ItemStack itemStack = itemOutputs.get(slotItem2);
                    final Integer slotIndex = this.localItemOutputSlots.get(slotItem2);
                    if (StackHelper.isNonNull(itemStack)) {
                        this.itemGroupSlots.set((int)slotIndex, (Object)itemStack);
                    }
                    else {
                        this.itemGroupSlots.set((int)slotIndex, (List)ImmutableList.of());
                    }
                }
                final Map<MachineSlotFluid, FluidStack> fluidOutputs = this.parentRecipe.recipe.getFluidOutputsJEI(itemStacks, fluidStacks);
                for (final MachineSlotFluid slotFluid : this.parentRecipe.machine.fluidOutputs) {
                    final FluidStack fluidStack = fluidOutputs.get(slotFluid);
                    final Integer slotIndex2 = this.localFluidOutputSlots.get(slotFluid);
                    if (fluidStack != null) {
                        this.fluidGroupSlots.set((int)slotIndex2, (Object)fluidStack);
                    }
                    else {
                        this.fluidGroupSlots.set((int)slotIndex2, (List)ImmutableList.of());
                    }
                }
                final int energyOutput = this.parentRecipe.recipe.getEnergyOutput(itemStacks, fluidStacks);
                final int time = this.parentRecipe.recipe.getProcessingTime(itemStacks, fluidStacks);
                switch (this.parentRecipe.machine.energyMode) {
                    case USES_ENERGY: {
                        final String format = StringHelper.format(energyOutput) + "RF " + StringHelper.formatDurationSeconds(time, false);
                        minecraft.field_71466_p.func_78276_b(format, (recipeWidth - minecraft.field_71466_p.func_78256_a(format)) / 2, recipeHeight - 9, Color.gray.getRGB());
                        break;
                    }
                    case GENERATES_ENERGY: {
                        final float rate = this.parentRecipe.recipe.getEnergyRate(itemStacks, fluidStacks);
                        final String format = StringHelper.format(energyOutput) + "RF " + StringHelper.formatDurationSeconds(time, false) + " " + StringHelper.format(rate) + "RF/T";
                        minecraft.field_71466_p.func_78276_b(format, (recipeWidth - minecraft.field_71466_p.func_78256_a(format)) / 2, recipeHeight - 9, Color.gray.getRGB());
                        break;
                    }
                }
                final TObjectFloatMap<MachineSlot> probabilityModifier = this.parentRecipe.recipe.getProbabilityModifier(itemStacks, fluidStacks);
                if (probabilityModifier == null) {
                    return;
                }
                int x = this.parentRecipe.machine.itemInputs.size() * 22;
                x += 26;
                for (final MachineSlot<?> slot3 : Iterables.concat((Iterable)this.parentRecipe.machine.itemOutputs, (Iterable)this.parentRecipe.machine.fluidOutputs)) {
                    if (probabilityModifier.containsKey((Object)slot3)) {
                        final float v = probabilityModifier.get((Object)slot3);
                        if (v <= 0.99) {
                            minecraft.field_71466_p.func_78276_b(this.toString(v), x, JEIMachine.texty, Color.gray.getRGB());
                        }
                    }
                    x += 22;
                }
            }
            
            public String toString(final float v) {
                final int round = Math.round(v * 100.0f);
                return round + "%";
            }
            
            @Nullable
            public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
                return Collections.emptyList();
            }
            
            public boolean handleClick(@Nonnull final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
                return false;
            }
        }
    }
}
