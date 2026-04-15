// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import cofh.api.util.ThermalExpansionHelper;
import cofh.core.util.crafting.FluidIngredientFactory;
import net.minecraft.util.NonNullList;
import cofh.core.util.helpers.MathHelper;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import cofh.thermaldynamics.duct.DuctItem;
import cofh.thermaldynamics.duct.Duct;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.GameData;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.RecipeHelper;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermaldynamics.duct.TDDucts;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermaldynamics.ThermalDynamics;

public class TDCrafting
{
    public static boolean enableCoverRecipes;
    public static boolean useHardenedGlass;
    public static boolean useTransposerRecipes;
    
    public static void loadRecipes() {
        TDCrafting.enableCoverRecipes = ThermalDynamics.CONFIG.get("Attachment.Cover", "Recipe", true);
        TDCrafting.useTransposerRecipes = ThermalDynamics.CONFIG.get("Duct.Recipes", "UseFluidTransposer", true);
        final String glassHardened = TDCrafting.useHardenedGlass ? "blockGlassHardened" : "blockGlass";
        final Fluid fluidRedstone = FluidRegistry.getFluid("redstone");
        final Fluid fluidGlowstone = FluidRegistry.getFluid("glowstone");
        final Fluid fluidEnder = FluidRegistry.getFluid("ender");
        final Fluid fluidCryotheum = FluidRegistry.getFluid("cryotheum");
        final Fluid fluidAerotheum = FluidRegistry.getFluid("aerotheum");
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.energyBasic.itemStack, 6), new Object[] { "RRR", "IGI", "RRR", 'I', "ingotLead", 'G', "blockGlass", 'R', "dustRedstone" });
        RecipeHelper.addShapelessRecipe(TDDucts.energyHardened.itemStack, new Object[] { TDDucts.energyBasic.itemStack, "dustRedstone", "nuggetInvar", "nuggetInvar", "nuggetInvar" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.energyHardened.itemStack, 3), new Object[] { TDDucts.energyBasic.itemStack, TDDucts.energyBasic.itemStack, TDDucts.energyBasic.itemStack, "dustRedstone", "dustRedstone", "dustRedstone", "ingotInvar" });
        RecipeHelper.addShapelessRecipe(TDDucts.energySignalum.itemStack, new Object[] { TDDucts.energyReinforced.itemStack, "dustRedstone", "nuggetSignalum", "nuggetSignalum", "nuggetSignalum" });
        RecipeHelper.addShapelessRecipe(TDDucts.energyResonant.itemStack, new Object[] { TDDucts.energySignalum.itemStack, "dustRedstone", "nuggetEnderium", "nuggetEnderium", "nuggetEnderium" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.energySignalum.itemStack, 3), new Object[] { TDDucts.energyReinforced.itemStack, TDDucts.energyReinforced.itemStack, TDDucts.energyReinforced.itemStack, "dustRedstone", "dustRedstone", "dustRedstone", "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.energyResonant.itemStack, 3), new Object[] { TDDucts.energySignalum.itemStack, TDDucts.energySignalum.itemStack, TDDucts.energySignalum.itemStack, "dustRedstone", "dustRedstone", "dustRedstone", "ingotEnderium" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.energyReinforcedEmpty.itemStack, 6), new Object[] { "IGI", 'I', "ingotElectrum", 'G', glassHardened });
        RecipeHelper.addShapelessRecipe(TDDucts.energySignalumEmpty.itemStack, new Object[] { TDDucts.energyReinforcedEmpty.itemStack, "dustRedstone", "nuggetSignalum", "nuggetSignalum", "nuggetSignalum" });
        RecipeHelper.addShapelessRecipe(TDDucts.energyResonantEmpty.itemStack, new Object[] { TDDucts.energySignalumEmpty.itemStack, "dustRedstone", "nuggetEnderium", "nuggetEnderium", "nuggetEnderium" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.energySignalumEmpty.itemStack, 3), new Object[] { TDDucts.energyReinforcedEmpty.itemStack, TDDucts.energyReinforcedEmpty.itemStack, TDDucts.energyReinforcedEmpty.itemStack, "dustRedstone", "dustRedstone", "dustRedstone", "ingotSignalum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.energyResonantEmpty.itemStack, 3), new Object[] { TDDucts.energySignalumEmpty.itemStack, TDDucts.energySignalumEmpty.itemStack, TDDucts.energySignalumEmpty.itemStack, "dustRedstone", "dustRedstone", "dustRedstone", "ingotEnderium" });
        RecipeHelper.addShapedRecipe(TDDucts.energySuperCondEmpty.itemStack, new Object[] { "IGI", "GEG", "IGI", 'I', "ingotElectrum", 'G', glassHardened, 'E', TDDucts.energyResonant.itemStack });
        addTransposerFill(800, TDDucts.energyReinforcedEmpty.itemStack, TDDucts.energyReinforced.itemStack, new FluidStack(fluidRedstone, 200), false);
        addTransposerFill(800, TDDucts.energySignalumEmpty.itemStack, TDDucts.energySignalum.itemStack, new FluidStack(fluidRedstone, 200), false);
        addTransposerFill(800, TDDucts.energyResonantEmpty.itemStack, TDDucts.energyResonant.itemStack, new FluidStack(fluidRedstone, 200), false);
        addTransposerFill(4000, TDDucts.energySuperCondEmpty.itemStack, TDDucts.energySuperCond.itemStack, new FluidStack(fluidCryotheum, 500), false);
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.fluidBasic.itemStack, 6), new Object[] { "IGI", 'I', "ingotCopper", 'G', "blockGlass" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.fluidBasicOpaque.itemStack, 6), new Object[] { "IGI", 'I', "ingotCopper", 'G', "ingotLead" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.fluidHardened.itemStack, 6), new Object[] { "IGI", 'I', "ingotInvar", 'G', glassHardened });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.fluidHardenedOpaque.itemStack, 6), new Object[] { "IGI", 'I', "ingotInvar", 'G', "ingotLead" });
        RecipeHelper.addShapelessRecipe(TDDucts.fluidEnergy.itemStack, new Object[] { TDDucts.fluidHardened.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(TDDucts.fluidEnergyOpaque.itemStack, new Object[] { TDDucts.fluidHardenedOpaque.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.fluidEnergy.itemStack, 3), new Object[] { TDDucts.fluidHardened.itemStack, TDDucts.fluidHardened.itemStack, TDDucts.fluidHardened.itemStack, "ingotSignalum", "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.fluidEnergyOpaque.itemStack, 3), new Object[] { TDDucts.fluidHardenedOpaque.itemStack, TDDucts.fluidHardenedOpaque.itemStack, TDDucts.fluidHardenedOpaque.itemStack, "ingotSignalum", "ingotElectrum" });
        RecipeHelper.addShapedRecipe(TDDucts.fluidSuper.itemStack, new Object[] { "IGI", "GEG", "IGI", 'I', "ingotBronze", 'G', glassHardened, 'E', TDDucts.fluidHardened.itemStack });
        RecipeHelper.addShapedRecipe(TDDucts.fluidSuperOpaque.itemStack, new Object[] { "IGI", "GEG", "IGI", 'I', "ingotBronze", 'G', glassHardened, 'E', TDDucts.fluidHardenedOpaque.itemStack });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.itemBasic.itemStack, 6), new Object[] { "IGI", 'I', "ingotTin", 'G', glassHardened });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.itemBasicOpaque.itemStack, 6), new Object[] { "IGI", 'I', "ingotTin", 'G', "ingotLead" });
        RecipeHelper.addShapelessRecipe(TDDucts.itemEnergy.itemStack, new Object[] { TDDucts.itemBasic.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(TDDucts.itemEnergyOpaque.itemStack, new Object[] { TDDucts.itemBasicOpaque.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.itemEnergy.itemStack, 3), new Object[] { TDDucts.itemBasic.itemStack, TDDucts.itemBasic.itemStack, TDDucts.itemBasic.itemStack, "ingotSignalum", "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.itemEnergyOpaque.itemStack, 3), new Object[] { TDDucts.itemBasicOpaque.itemStack, TDDucts.itemBasicOpaque.itemStack, TDDucts.itemBasicOpaque.itemStack, "ingotSignalum", "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(TDDucts.itemEnergyFast.itemStack, new Object[] { TDDucts.itemFast.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(TDDucts.itemEnergyFastOpaque.itemStack, new Object[] { TDDucts.itemFastOpaque.itemStack, "nuggetSignalum", "nuggetSignalum", "nuggetSignalum", "nuggetElectrum", "nuggetElectrum", "nuggetElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.itemEnergyFast.itemStack, 3), new Object[] { TDDucts.itemFast.itemStack, TDDucts.itemFast.itemStack, TDDucts.itemFast.itemStack, "ingotSignalum", "ingotElectrum" });
        RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(TDDucts.itemEnergyFastOpaque.itemStack, 3), new Object[] { TDDucts.itemFastOpaque.itemStack, TDDucts.itemFastOpaque.itemStack, TDDucts.itemFastOpaque.itemStack, "ingotSignalum", "ingotElectrum" });
        addTransposerFill(800, TDDucts.itemBasic.itemStack, TDDucts.itemFast.itemStack, new FluidStack(fluidGlowstone, 200), false);
        addTransposerFill(800, TDDucts.itemBasicOpaque.itemStack, TDDucts.itemFastOpaque.itemStack, new FluidStack(fluidGlowstone, 200), false);
        addTransposerFill(800, TDDucts.itemEnergy.itemStack, TDDucts.itemEnergyFast.itemStack, new FluidStack(fluidGlowstone, 200), false);
        addTransposerFill(800, TDDucts.itemEnergyOpaque.itemStack, TDDucts.itemEnergyFastOpaque.itemStack, new FluidStack(fluidGlowstone, 200), false);
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.structure.itemStack, 6), new Object[] { "iIi", 'i', "nuggetIron", 'I', "ingotLead" });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.transportFrame.itemStack, 4), new Object[] { "IGI", "G G", "IGI", 'I', "ingotBronze", 'G', glassHardened });
        RecipeHelper.addShapedRecipe(ItemHelper.cloneStack(TDDucts.transportLongRange.itemStack, 8), new Object[] { "IGI", "G G", "IGI", 'I', "ingotLead", 'G', glassHardened });
        addTransposerFill(800, TDDucts.transportFrame.itemStack, TDDucts.transportBasic.itemStack, new FluidStack(fluidAerotheum, 100), false);
        addTransposerFill(8000, TDDucts.transportBasic.itemStack, TDDucts.transportLinking.itemStack, new FluidStack(fluidEnder, 1000), false);
        if (TDCrafting.enableCoverRecipes) {
            RecipeCover.INSTANCE.setRegistryName("thermaldynamics:cover");
            GameData.register_impl((IForgeRegistryEntry)RecipeCover.INSTANCE);
        }
        for (final Duct[] duct : new Duct[][] { { TDDucts.itemBasic, TDDucts.itemBasicOpaque }, { TDDucts.itemFast, TDDucts.itemFastOpaque }, { TDDucts.itemEnergy, TDDucts.itemEnergyOpaque }, { TDDucts.itemEnergyFast, TDDucts.itemEnergyFastOpaque }, { TDDucts.fluidHardened, TDDucts.fluidHardenedOpaque }, { TDDucts.fluidEnergy, TDDucts.fluidEnergyOpaque }, { TDDucts.fluidSuper, TDDucts.fluidSuperOpaque } }) {
            final ItemStack t = duct[0].itemStack;
            final ItemStack o = duct[1].itemStack;
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(t, 6), new Object[] { o, o, o, o, o, o, glassHardened });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(o, 6), new Object[] { t, t, t, t, t, t, "ingotLead" });
        }
        for (final Duct[] duct : new Duct[][] { { TDDucts.fluidBasic, TDDucts.fluidBasicOpaque } }) {
            final ItemStack t = duct[0].itemStack;
            final ItemStack o = duct[1].itemStack;
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(t, 6), new Object[] { o, o, o, o, o, o, "blockGlass" });
            RecipeHelper.addShapelessRecipe(ItemHelper.cloneStack(o, 6), new Object[] { t, t, t, t, t, t, "ingotLead" });
        }
        for (final DuctItem duct2 : new DuctItem[] { TDDucts.itemBasic, TDDucts.itemBasicOpaque, TDDucts.itemFast, TDDucts.itemFastOpaque, TDDucts.itemEnergy, TDDucts.itemEnergyOpaque, TDDucts.itemEnergyFast, TDDucts.itemEnergyFastOpaque }) {
            RecipeHelper.addShapelessRecipe(duct2.getDenseItemStack(), new Object[] { duct2.itemStack, "nuggetLead", "nuggetLead", "nuggetLead" });
            RecipeHelper.addShapelessRecipe(duct2.getVacuumItemStack(), new Object[] { duct2.itemStack, "nuggetSilver", "nuggetSilver", "nuggetSilver" });
        }
    }
    
    public static void addTransposerFill(final int energy, final ItemStack input, final ItemStack output, final FluidStack fluid, final boolean reversible) {
        if (!Loader.isModLoaded("thermalexpansion")) {
            final int numDucts = MathHelper.clamp(1000 / fluid.amount, 1, 8);
            final NonNullList<Object> ingredients = (NonNullList<Object>)NonNullList.func_191196_a();
            for (int i = 0; i < numDucts; ++i) {
                ingredients.add((Object)ItemHelper.cloneStack(input, 1));
            }
            ingredients.add((Object)new FluidIngredientFactory.FluidIngredient(fluid.getFluid().getName()));
            RecipeHelper.addShapelessFluidRecipe(ItemHelper.cloneStack(output, numDucts), ingredients.toArray());
        }
        else {
            ThermalExpansionHelper.addTransposerFill(energy, input, output, fluid, reversible);
        }
    }
    
    static {
        TDCrafting.enableCoverRecipes = true;
        TDCrafting.useHardenedGlass = true;
        TDCrafting.useTransposerRecipes = true;
    }
}
