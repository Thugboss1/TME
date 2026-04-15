// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.machine;

import com.rwtema.extrautils2.items.itemmatching.IMatcherMaker;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.ForgeHooks;
import javax.annotation.Nonnull;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import com.rwtema.extrautils2.api.machine.MachineSlotFluid;
import java.util.Map;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import net.minecraft.item.Item;
import javax.annotation.Nullable;
import java.util.function.Predicate;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.utils.Lang;
import com.rwtema.extrautils2.utils.helpers.StringHelper;
import com.rwtema.extrautils2.api.machine.IMachineRecipe;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;
import com.rwtema.extrautils2.api.machine.MachineSlotItem;
import com.rwtema.extrautils2.recipes.SingleInputStackMatchRecipeBase;

public abstract class EnergyBaseRecipe extends SingleInputStackMatchRecipeBase
{
    public EnergyBaseRecipe(final MachineSlotItem inputSlot) {
        super(inputSlot);
    }
    
    public EnergyBaseRecipe() {
        this(XUMachineGenerators.INPUT_ITEM);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void tooltip(final ItemTooltipEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player == null) {
            return;
        }
        final Container container = player.field_71070_bA;
        if (container instanceof TileMachine.ContainerMachine) {
            final TileMachine machine = ((TileMachine.ContainerMachine)container).machine;
            if (machine == null || machine.machine == null) {
                return;
            }
            final ItemStack itemStack = event.getItemStack();
            for (final IMachineRecipe recipe : machine.machine.recipes_registry) {
                if (recipe instanceof EnergyBaseRecipe) {
                    final int energyOutput = ((EnergyBaseRecipe)recipe).getEnergyOutput(itemStack);
                    if (energyOutput > 0) {
                        final float energyRate = ((EnergyBaseRecipe)recipe).getEnergyRate(itemStack);
                        event.getToolTip().add(Lang.translateArgs("Generates %s RF at %s RF/Tick", StringHelper.format(energyOutput), StringHelper.format(energyRate)));
                        break;
                    }
                    continue;
                }
            }
        }
    }
    
    public static Collection<ItemStack> getCreativeStacks(@Nullable final Predicate<ItemStack> predicateItemStack, @Nullable final Predicate<Item> predicateItem) {
        final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final Item item : Item.field_150901_e) {
            if (predicateItem == null || predicateItem.test(item)) {
                for (final ItemStack stack : ExtraUtils2.proxy.getSubItems(item)) {
                    if (predicateItemStack == null || predicateItemStack.test(stack)) {
                        builder.add((Object)stack);
                    }
                }
            }
        }
        return (Collection<ItemStack>)builder.build();
    }
    
    public static Collection<ItemStack> createItemList(final Item... items) {
        final ImmutableList.Builder<ItemStack> builder = (ImmutableList.Builder<ItemStack>)ImmutableList.builder();
        for (final Item item : items) {
            builder.addAll((Iterable)ExtraUtils2.proxy.getSubItems(item));
        }
        return (Collection<ItemStack>)builder.build();
    }
    
    @Override
    public boolean matches(final ItemStack stack) {
        return StackHelper.isNonNull(stack) && this.getEnergyOutput(stack) > 0;
    }
    
    @Override
    public Map<MachineSlotItem, ItemStack> getItemOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (Map<MachineSlotItem, ItemStack>)ImmutableMap.of();
    }
    
    @Override
    public Map<MachineSlotFluid, FluidStack> getFluidOutputs(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return (Map<MachineSlotFluid, FluidStack>)ImmutableMap.of();
    }
    
    public abstract int getEnergyOutput(@Nonnull final ItemStack p0);
    
    @Override
    public int getEnergyOutput(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final ItemStack stack = inputItems.get(this.inputSlot);
        return StackHelper.isNonNull(stack) ? this.getEnergyOutput(stack) : 0;
    }
    
    @Override
    public int getProcessingTime(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        return Math.round(this.getEnergyOutput(inputItems, inputFluids) / this.getEnergyRate(inputItems, inputFluids));
    }
    
    @Override
    public float getEnergyRate(final Map<MachineSlotItem, ItemStack> inputItems, final Map<MachineSlotFluid, FluidStack> inputFluids) {
        final ItemStack stack = inputItems.get(this.inputSlot);
        return StackHelper.isNonNull(stack) ? this.getEnergyRate(stack) : 0.0f;
    }
    
    protected abstract float getEnergyRate(@Nonnull final ItemStack p0);
    
    @Nullable
    @Override
    public ItemStack getContainer(final ItemStack stack) {
        return ForgeHooks.getContainerItem(stack);
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)EnergyBaseRecipe.class);
    }
    
    public static class EnergyBaseItem extends EnergyBaseRecipe
    {
        final IMatcherMaker itemRef;
        final int energy;
        final int rate;
        
        public EnergyBaseItem(final IMatcherMaker itemRef, final int energy) {
            this.itemRef = itemRef;
            this.energy = energy;
            this.rate = energy / 400;
        }
        
        public EnergyBaseItem(final IMatcherMaker itemRef, final int energy, final int rate) {
            this.itemRef = itemRef;
            this.energy = energy;
            this.rate = rate;
        }
        
        @Nonnull
        @Override
        public Collection<ItemStack> getInputValues() {
            return this.itemRef.getSubItems();
        }
        
        @Override
        public int getEnergyOutput(@Nonnull final ItemStack stack) {
            return this.itemRef.matchesItemStack(stack) ? this.energy : 0;
        }
        
        @Override
        protected float getEnergyRate(@Nonnull final ItemStack stack) {
            return (float)this.rate;
        }
    }
}
