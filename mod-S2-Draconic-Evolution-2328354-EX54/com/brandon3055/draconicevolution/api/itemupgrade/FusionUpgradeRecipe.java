// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemupgrade;

import com.brandon3055.draconicevolution.DEFeatures;
import java.util.Iterator;
import com.brandon3055.draconicevolution.api.OreDictHelper;
import com.brandon3055.draconicevolution.api.fusioncrafting.ICraftingInjector;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionCraftingInventory;
import javax.annotation.Nonnull;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;

public class FusionUpgradeRecipe implements IFusionRecipe
{
    public final int upgradeLevel;
    public final ItemStack upgradeKey;
    public final String upgrade;
    protected List<Object> ingredients;
    protected long energyCost;
    protected int craftingTier;
    private static Item[] tools;
    private static Random rand;
    
    public FusionUpgradeRecipe(final String upgrade, final ItemStack upgradeKey, final long energyCost, final int craftingTier, final int upgradeLevel, final Object... ingredients) {
        this.upgrade = upgrade;
        this.upgradeLevel = upgradeLevel;
        this.upgradeKey = upgradeKey;
        Collections.addAll(this.ingredients = new LinkedList<Object>(), ingredients);
        this.ingredients.add(upgradeKey);
        this.energyCost = energyCost;
        this.craftingTier = craftingTier;
    }
    
    @Override
    public ItemStack getRecipeOutput(@Nonnull final ItemStack catalyst) {
        if (catalyst.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack stack = catalyst.func_77946_l();
        UpgradeHelper.setUpgradeLevel(stack, this.upgrade, this.upgradeLevel);
        return stack;
    }
    
    @Override
    public boolean isRecipeCatalyst(final ItemStack catalyst) {
        return !catalyst.func_190926_b() && catalyst.func_77973_b() instanceof IUpgradableItem && ((IUpgradableItem)catalyst.func_77973_b()).getValidUpgrades(catalyst).contains(this.upgrade);
    }
    
    @Override
    public ItemStack getRecipeCatalyst() {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public int getRecipeTier() {
        return this.craftingTier;
    }
    
    @Override
    public List<Object> getRecipeIngredients() {
        return this.ingredients;
    }
    
    @Override
    public boolean matches(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        if (!this.isRecipeCatalyst(inventory.getStackInCore(0))) {
            return false;
        }
        boolean flag = false;
        for (final ICraftingInjector pedestal : pedestals) {
            if (!pedestal.getStackInPedestal().func_190926_b() && this.upgradeKey.func_77969_a(pedestal.getStackInPedestal())) {
                flag = true;
                break;
            }
        }
        if (!flag) {
            return false;
        }
        for (final Object ingredient : this.ingredients) {
            flag = false;
            for (final ICraftingInjector pedestal2 : pedestals) {
                if (!pedestal2.getStackInPedestal().func_190926_b() && OreDictHelper.areStacksEqual(ingredient, pedestal2.getStackInPedestal())) {
                    flag = true;
                    pedestals.remove(pedestal2);
                    break;
                }
            }
            if (!flag) {
                return false;
            }
        }
        for (final ICraftingInjector pedestal : pedestals) {
            if (!pedestal.getStackInPedestal().func_190926_b() && !pedestal.getStackInPedestal().func_77969_a(this.upgradeKey)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public String canCraft(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        if (!this.isRecipeCatalyst(inventory.getStackInCore(0))) {
            return "upgrade.de.upgradeNA.info";
        }
        if (!inventory.getStackInCore(1).func_190926_b()) {
            return "outputObstructed";
        }
        final IUpgradableItem item = (IUpgradableItem)inventory.getStackInCore(0).func_77973_b();
        if (item.getMaxUpgradeLevel(inventory.getStackInCore(0), this.upgrade) < this.upgradeLevel) {
            return "upgrade.de.upgradeLevelToHigh.info";
        }
        if (UpgradeHelper.getUpgradeLevel(inventory.getStackInCore(0), this.upgrade) >= this.upgradeLevel) {
            return "upgrade.de.upgradeApplied.info";
        }
        if (UpgradeHelper.getUpgradeLevel(inventory.getStackInCore(0), this.upgrade) < this.upgradeLevel - 1) {
            return "upgrade.de.upgradePrevLevelRequired.info";
        }
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        for (final ICraftingInjector pedestal : pedestals) {
            if (!pedestal.getStackInPedestal().func_190926_b() && pedestal.getPedestalTier() < this.craftingTier) {
                return "tierLow";
            }
        }
        return "true";
    }
    
    @Override
    public void craft(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
        if (!this.matches(inventory, world, pos)) {
            return;
        }
        final List<ICraftingInjector> pedestals = new ArrayList<ICraftingInjector>();
        pedestals.addAll(inventory.getInjectors());
        for (final Object ingredient : this.ingredients) {
            for (final ICraftingInjector pedestal : pedestals) {
                if (!pedestal.getStackInPedestal().func_190926_b() && OreDictHelper.areStacksEqual(ingredient, pedestal.getStackInPedestal()) && pedestal.getPedestalTier() >= this.craftingTier && !pedestal.getStackInPedestal().func_77969_a(this.upgradeKey)) {
                    ItemStack stack = pedestal.getStackInPedestal();
                    if (stack.func_77973_b().hasContainerItem(stack)) {
                        stack = stack.func_77973_b().getContainerItem(stack);
                    }
                    else {
                        stack.func_190918_g(1);
                        if (stack.func_190916_E() <= 0) {
                            stack = ItemStack.field_190927_a;
                        }
                    }
                    pedestal.setStackInPedestal(stack);
                    pedestals.remove(pedestal);
                    break;
                }
            }
        }
        final ItemStack stack2 = inventory.getStackInCore(0);
        inventory.setStackInCore(0, ItemStack.field_190927_a);
        UpgradeHelper.setUpgradeLevel(stack2, this.upgrade, this.upgradeLevel);
        inventory.setStackInCore(1, stack2);
    }
    
    @Override
    public long getIngredientEnergyCost() {
        return this.energyCost;
    }
    
    @Override
    public void onCraftingTick(final IFusionCraftingInventory inventory, final World world, final BlockPos pos) {
    }
    
    @Override
    public String toString() {
        return String.format("FusionUpgradeRecipe: [Upgrade: %s, Level: %s]", this.upgrade, this.upgradeLevel);
    }
    
    static {
        FusionUpgradeRecipe.tools = new Item[] { (Item)DEFeatures.wyvernAxe, (Item)DEFeatures.draconicAxe, (Item)DEFeatures.wyvernShovel, (Item)DEFeatures.draconicShovel, (Item)DEFeatures.wyvernPick, (Item)DEFeatures.draconicPick, (Item)DEFeatures.wyvernSword, (Item)DEFeatures.draconicSword, (Item)DEFeatures.wyvernBow, (Item)DEFeatures.draconicBow, (Item)DEFeatures.draconicStaffOfPower };
        FusionUpgradeRecipe.rand = new Random();
    }
}
