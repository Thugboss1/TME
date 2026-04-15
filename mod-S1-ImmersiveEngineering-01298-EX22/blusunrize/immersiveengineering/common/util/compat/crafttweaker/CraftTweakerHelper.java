// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import net.minecraftforge.fluids.FluidStack;
import crafttweaker.api.liquid.ILiquidStack;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import crafttweaker.api.item.IngredientStack;
import crafttweaker.api.oredict.IOreDictEntry;
import crafttweaker.api.item.IIngredient;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;

public class CraftTweakerHelper extends IECompatModule
{
    @Override
    public void preInit() {
        CraftTweakerAPI.registerClass((Class)AlloySmelter.class);
        CraftTweakerAPI.registerClass((Class)BlastFurnace.class);
        CraftTweakerAPI.registerClass((Class)CokeOven.class);
        CraftTweakerAPI.registerClass((Class)Blueprint.class);
        CraftTweakerAPI.registerClass((Class)Crusher.class);
        CraftTweakerAPI.registerClass((Class)Squeezer.class);
        CraftTweakerAPI.registerClass((Class)Fermenter.class);
        CraftTweakerAPI.registerClass((Class)Refinery.class);
        CraftTweakerAPI.registerClass((Class)ArcFurnace.class);
        CraftTweakerAPI.registerClass((Class)Excavator.class);
        CraftTweakerAPI.registerClass((Class)Excavator.MTMineralMix.class);
        CraftTweakerAPI.registerClass((Class)BottlingMachine.class);
        CraftTweakerAPI.registerClass((Class)MetalPress.class);
        CraftTweakerAPI.registerClass((Class)Mixer.class);
        CraftTweakerAPI.registerClass((Class)DieselHelper.class);
        CraftTweakerAPI.registerClass((Class)Thermoelectric.class);
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
    
    public static ItemStack toStack(final IItemStack iStack) {
        if (iStack == null) {
            return ItemStack.field_190927_a;
        }
        return (ItemStack)iStack.getInternal();
    }
    
    public static Object toObject(final IIngredient iStack) {
        if (iStack == null) {
            return null;
        }
        if (iStack instanceof IOreDictEntry) {
            return ((IOreDictEntry)iStack).getName();
        }
        if (iStack instanceof IItemStack) {
            return toStack((IItemStack)iStack);
        }
        if (!(iStack instanceof IngredientStack)) {
            return null;
        }
        final IIngredient ingr = (IIngredient)ReflectionHelper.getPrivateValue((Class)IngredientStack.class, (Object)iStack, new String[] { "ingredient" });
        final Object o = toObject(ingr);
        if (o instanceof String) {
            return new blusunrize.immersiveengineering.api.crafting.IngredientStack((String)o, iStack.getAmount());
        }
        return o;
    }
    
    public static blusunrize.immersiveengineering.api.crafting.IngredientStack toIEIngredientStack(final IIngredient iStack) {
        if (iStack == null) {
            return null;
        }
        if (iStack instanceof IOreDictEntry) {
            return new blusunrize.immersiveengineering.api.crafting.IngredientStack(((IOreDictEntry)iStack).getName());
        }
        if (iStack instanceof IItemStack) {
            return new blusunrize.immersiveengineering.api.crafting.IngredientStack(toStack((IItemStack)iStack));
        }
        if (iStack instanceof IngredientStack) {
            final IIngredient ingr = (IIngredient)ReflectionHelper.getPrivateValue((Class)IngredientStack.class, (Object)iStack, new String[] { "ingredient" });
            final blusunrize.immersiveengineering.api.crafting.IngredientStack ingrStack = toIEIngredientStack(ingr);
            ingrStack.inputSize = iStack.getAmount();
            return ingrStack;
        }
        return null;
    }
    
    public static Object[] toObjects(final IIngredient[] iStacks) {
        final Object[] oA = new Object[iStacks.length];
        for (int i = 0; i < iStacks.length; ++i) {
            oA[i] = toObject(iStacks[i]);
        }
        return oA;
    }
    
    public static FluidStack toFluidStack(final ILiquidStack iStack) {
        if (iStack == null) {
            return null;
        }
        return (FluidStack)iStack.getInternal();
    }
}
