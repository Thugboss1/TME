// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.GasStack;
import java.util.Map;
import java.util.EnumMap;
import mekanism.common.Upgrade;
import mekanism.common.inventory.InventoryBin;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.common.security.ISecurityItem;
import mekanism.api.gas.IGasItem;
import mekanism.api.energy.IEnergizedItem;
import net.minecraft.inventory.InventoryCrafting;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.base.IFactory;
import mekanism.common.base.ITierItem;
import net.minecraft.item.ItemStack;

public class RecipeUtils
{
    public static boolean areItemsEqualForCrafting(final ItemStack target, final ItemStack input) {
        if ((target.func_190926_b() && !input.func_190926_b()) || (!target.func_190926_b() && input.func_190926_b())) {
            return false;
        }
        if (target.func_190926_b()) {
            return true;
        }
        if (target.func_77973_b() != input.func_77973_b()) {
            return false;
        }
        if (target.func_77952_i() != input.func_77952_i() && target.func_77952_i() != 32767) {
            return false;
        }
        if (target.func_77973_b() instanceof ITierItem && input.func_77973_b() instanceof ITierItem && ((ITierItem)target.func_77973_b()).getBaseTier(target) != ((ITierItem)input.func_77973_b()).getBaseTier(input)) {
            return false;
        }
        if (target.func_77973_b() instanceof IFactory && input.func_77973_b() instanceof IFactory && isFactory(target) && isFactory(input)) {
            final IFactory.RecipeType recipeTypeInput = ((IFactory)input.func_77973_b()).getRecipeTypeOrNull(input);
            return recipeTypeInput != null && ((IFactory)target.func_77973_b()).getRecipeTypeOrNull(target) == recipeTypeInput;
        }
        return true;
    }
    
    private static boolean isFactory(final ItemStack stack) {
        return BlockStateMachine.MachineType.get(stack) == BlockStateMachine.MachineType.BASIC_FACTORY || BlockStateMachine.MachineType.get(stack) == BlockStateMachine.MachineType.ADVANCED_FACTORY || BlockStateMachine.MachineType.get(stack) == BlockStateMachine.MachineType.ELITE_FACTORY;
    }
    
    public static ItemStack getCraftingResult(final InventoryCrafting inv, final ItemStack toReturn) {
        final int invLength = inv.func_70302_i_();
        if (toReturn.func_77973_b() instanceof IEnergizedItem) {
            double energyFound = 0.0;
            for (int i = 0; i < invLength; ++i) {
                final ItemStack itemstack = inv.func_70301_a(i);
                if (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IEnergizedItem) {
                    energyFound += ((IEnergizedItem)itemstack.func_77973_b()).getEnergy(itemstack);
                }
            }
            final double energyToSet = Math.min(((IEnergizedItem)toReturn.func_77973_b()).getMaxEnergy(toReturn), energyFound);
            if (energyToSet > 0.0) {
                ((IEnergizedItem)toReturn.func_77973_b()).setEnergy(toReturn, energyToSet);
            }
        }
        if (toReturn.func_77973_b() instanceof IGasItem) {
            GasStack gasFound = null;
            for (int j = 0; j < invLength; ++j) {
                final ItemStack itemstack2 = inv.func_70301_a(j);
                if (!itemstack2.func_190926_b() && itemstack2.func_77973_b() instanceof IGasItem) {
                    final GasStack stored = ((IGasItem)itemstack2.func_77973_b()).getGas(itemstack2);
                    if (stored != null) {
                        if (!((IGasItem)toReturn.func_77973_b()).canReceiveGas(toReturn, stored.getGas())) {
                            return ItemStack.field_190927_a;
                        }
                        if (gasFound == null) {
                            gasFound = stored;
                        }
                        else {
                            if (gasFound.getGas() != stored.getGas()) {
                                return ItemStack.field_190927_a;
                            }
                            final GasStack gasStack = gasFound;
                            gasStack.amount += stored.amount;
                        }
                    }
                }
            }
            if (gasFound != null) {
                gasFound.amount = Math.min(((IGasItem)toReturn.func_77973_b()).getMaxGas(toReturn), gasFound.amount);
                ((IGasItem)toReturn.func_77973_b()).setGas(toReturn, gasFound);
            }
        }
        if (toReturn.func_77973_b() instanceof ISecurityItem) {
            for (int k = 0; k < invLength; ++k) {
                final ItemStack itemstack3 = inv.func_70301_a(k);
                if (!itemstack3.func_190926_b() && itemstack3.func_77973_b() instanceof ISecurityItem) {
                    ((ISecurityItem)toReturn.func_77973_b()).setOwnerUUID(toReturn, ((ISecurityItem)itemstack3.func_77973_b()).getOwnerUUID(itemstack3));
                    ((ISecurityItem)toReturn.func_77973_b()).setSecurity(toReturn, ((ISecurityItem)itemstack3.func_77973_b()).getSecurity(itemstack3));
                    break;
                }
            }
        }
        if (FluidContainerUtils.isFluidContainer(toReturn)) {
            FluidStack fluidFound = null;
            for (int j = 0; j < invLength; ++j) {
                final ItemStack itemstack2 = inv.func_70301_a(j);
                if (FluidContainerUtils.isFluidContainer(itemstack2)) {
                    final FluidStack stored2 = FluidUtil.getFluidContained(itemstack2);
                    if (stored2 != null) {
                        if (FluidUtil.getFluidHandler(itemstack2).fill(stored2, false) == 0) {
                            return ItemStack.field_190927_a;
                        }
                        if (fluidFound == null) {
                            fluidFound = stored2;
                        }
                        else {
                            if (fluidFound.getFluid() != stored2.getFluid()) {
                                return ItemStack.field_190927_a;
                            }
                            final FluidStack fluidStack = fluidFound;
                            fluidStack.amount += stored2.amount;
                        }
                    }
                }
            }
            if (fluidFound != null) {
                FluidUtil.getFluidHandler(toReturn).fill(fluidFound, true);
            }
        }
        if (BlockStateBasic.BasicBlockType.get(toReturn) == BlockStateBasic.BasicBlockType.BIN) {
            int foundCount = 0;
            ItemStack foundType = ItemStack.field_190927_a;
            for (int i = 0; i < invLength; ++i) {
                final ItemStack itemstack = inv.func_70301_a(i);
                if (!itemstack.func_190926_b() && BlockStateBasic.BasicBlockType.get(itemstack) == BlockStateBasic.BasicBlockType.BIN) {
                    final InventoryBin binInv = new InventoryBin(itemstack);
                    foundCount = binInv.getItemCount();
                    foundType = binInv.getItemType();
                }
            }
            if (foundCount > 0 && !foundType.func_190926_b()) {
                final InventoryBin binInv2 = new InventoryBin(toReturn);
                binInv2.setItemCount(foundCount);
                binInv2.setItemType(foundType);
            }
        }
        if (BlockStateMachine.MachineType.get(toReturn) != null && BlockStateMachine.MachineType.get(toReturn).supportsUpgrades) {
            final Map<Upgrade, Integer> upgrades = new EnumMap<Upgrade, Integer>(Upgrade.class);
            for (int j = 0; j < invLength; ++j) {
                final ItemStack itemstack2 = inv.func_70301_a(j);
                if (!itemstack2.func_190926_b() && BlockStateMachine.MachineType.get(itemstack2) != null && BlockStateMachine.MachineType.get(itemstack2).supportsUpgrades) {
                    final Map<Upgrade, Integer> stackMap = Upgrade.buildMap(ItemDataUtils.getDataMapIfPresent(itemstack2));
                    for (final Map.Entry<Upgrade, Integer> entry : stackMap.entrySet()) {
                        if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                            final Integer val = upgrades.get(entry.getKey());
                            upgrades.put(entry.getKey(), Math.min(entry.getKey().getMax(), ((val != null) ? val : 0) + entry.getValue()));
                        }
                    }
                }
            }
            Upgrade.saveMap(upgrades, ItemDataUtils.getDataMap(toReturn));
        }
        return toReturn;
    }
    
    public static IRecipe getRecipeFromGrid(final InventoryCrafting inv, final World world) {
        return CraftingManager.func_192413_b(inv, world);
    }
}
