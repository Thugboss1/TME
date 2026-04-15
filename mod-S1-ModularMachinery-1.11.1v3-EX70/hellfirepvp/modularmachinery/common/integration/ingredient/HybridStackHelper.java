// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.ingredient;

import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import java.awt.Color;
import hellfirepvp.modularmachinery.common.integration.ModIntegrationJEI;
import net.minecraftforge.fml.common.Optional;
import mekanism.api.gas.GasStack;
import java.util.Iterator;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import com.google.common.collect.Iterables;
import javax.annotation.Nullable;
import hellfirepvp.modularmachinery.common.base.Mods;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientHelper;

public class HybridStackHelper<T extends HybridFluid> implements IIngredientHelper<T>
{
    public List<T> expandSubtypes(final List<T> ingredients) {
        return ingredients;
    }
    
    @Nullable
    public T getMatch(final Iterable<T> ingredients, final T ingredientToMatch) {
        if (Mods.MEKANISM.isPresent()) {
            final T gasMatch = this.attemptGasStackMatch(ingredients, ingredientToMatch);
            if (gasMatch != null) {
                return gasMatch;
            }
        }
        return this.matchFluidStack(ingredients, ingredientToMatch);
    }
    
    private T matchFluidStack(final Iterable<T> ingredients, final T ingredientToMatch) {
        if (Iterables.isEmpty((Iterable)ingredients)) {
            return null;
        }
        final FluidStack stack = ingredientToMatch.asFluidStack();
        if (stack == null) {
            return null;
        }
        final Fluid fluidMatch = stack.getFluid();
        for (final T hybridFluid : ingredients) {
            final FluidStack hybridFluidStack = hybridFluid.asFluidStack();
            if (hybridFluidStack == null) {
                continue;
            }
            if (hybridFluidStack.getFluid() == fluidMatch) {
                return hybridFluid;
            }
        }
        return null;
    }
    
    @Optional.Method(modid = "mekanism")
    private T attemptGasStackMatch(final Iterable<T> ingredients, final T ingredientToMatch) {
        if (ingredientToMatch instanceof HybridFluidGas && !Iterables.isEmpty((Iterable)ingredients)) {
            final GasStack toMatch = ((HybridFluidGas)ingredientToMatch).asGasStack();
            for (final T hybridFluid : ingredients) {
                if (hybridFluid != null && hybridFluid instanceof HybridFluidGas) {
                    final HybridFluidGas hybridFluidGas = (HybridFluidGas)hybridFluid;
                    if (hybridFluidGas.asGasStack().getGas() == toMatch.getGas()) {
                        return (T)hybridFluidGas;
                    }
                    continue;
                }
            }
        }
        return null;
    }
    
    public String getDisplayName(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String display = this.getGasDisplayName(ingredient);
            if (display != null) {
                return display;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getDisplayName((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String getGasDisplayName(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getDisplayName((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public String getUniqueId(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String uniqueId = this.gasGasUniqueId(ingredient);
            if (uniqueId != null) {
                return uniqueId;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getUniqueId((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String gasGasUniqueId(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getUniqueId((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public String getWildcardId(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String wildcard = this.getGasWildcardId(ingredient);
            if (wildcard != null) {
                return wildcard;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getUniqueId((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String getGasWildcardId(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getWildcardId((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public String getModId(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String modid = this.getGasModId(ingredient);
            if (modid != null) {
                return modid;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getModId((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String getGasModId(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getModId((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public Iterable<Color> getColors(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final Iterable<Color> gasColors = this.getGasColors(ingredient);
            if (gasColors != null) {
                return gasColors;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return Lists.newArrayList();
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getColors((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private Iterable<Color> getGasColors(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getColors((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public String getResourceId(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String id = this.getGasResourceId(ingredient);
            if (id != null) {
                return id;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getResourceId((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String getGasResourceId(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getResourceId((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
    
    public T copyIngredient(final T ingredient) {
        return (T)ingredient.copy();
    }
    
    public ItemStack cheatIngredient(final T ingredient, final boolean fullStack) {
        if (Mods.MEKANISM.isPresent()) {
            final ItemStack cheated = this.getGasCheatIngredient(ingredient, fullStack);
            if (cheated != null) {
                return cheated;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return ItemStack.field_190927_a;
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.cheatIngredient((Object)fluidStack, fullStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private ItemStack getGasCheatIngredient(final T ingredient, final boolean fullStack) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.cheatIngredient((Object)((HybridFluidGas)ingredient).asGasStack(), fullStack);
        }
        return null;
    }
    
    public String getErrorInfo(final T ingredient) {
        if (Mods.MEKANISM.isPresent()) {
            final String id = this.getGasErrorInfo(ingredient);
            if (id != null) {
                return id;
            }
        }
        final FluidStack fluidStack = ingredient.asFluidStack();
        if (fluidStack == null) {
            return "";
        }
        final IIngredientHelper<FluidStack> fluidHelper = (IIngredientHelper<FluidStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)FluidStack.class);
        return fluidHelper.getErrorInfo((Object)fluidStack);
    }
    
    @Optional.Method(modid = "mekanism")
    private String getGasErrorInfo(final T ingredient) {
        if (ingredient instanceof HybridFluidGas) {
            final IIngredientHelper<GasStack> gasHelper = (IIngredientHelper<GasStack>)ModIntegrationJEI.ingredientRegistry.getIngredientHelper((Class)GasStack.class);
            return gasHelper.getErrorInfo((Object)((HybridFluidGas)ingredient).asGasStack());
        }
        return null;
    }
}
