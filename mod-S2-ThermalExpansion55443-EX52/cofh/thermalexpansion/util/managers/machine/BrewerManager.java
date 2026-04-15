// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.util.managers.machine;

import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.potion.PotionType;
import java.util.Iterator;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import cofh.core.init.CorePotions;
import cofh.thermalfoundation.item.ItemMaterial;
import net.minecraft.init.PotionTypes;
import net.minecraft.init.Items;
import java.util.Arrays;
import cofh.core.util.helpers.FluidHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import cofh.core.inventory.OreValidator;
import cofh.core.inventory.ComparableItemStackValidatedNBT;
import java.util.Set;
import java.util.List;
import java.util.Map;

public class BrewerManager
{
    private static Map<List<Integer>, BrewerRecipe> recipeMap;
    private static Set<ComparableItemStackValidatedNBT> validationSet;
    private static Set<String> validationFluids;
    private static OreValidator oreValidator;
    public static final int DEFAULT_ENERGY = 4800;
    public static final int DEFAULT_AMOUNT = 500;
    
    public static BrewerRecipe getRecipe(final ItemStack input, final FluidStack fluid) {
        return (input.func_190926_b() || fluid == null) ? null : BrewerManager.recipeMap.get(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(fluid)));
    }
    
    public static boolean recipeExists(final ItemStack input, final FluidStack fluid) {
        return getRecipe(input, fluid) != null;
    }
    
    public static BrewerRecipe[] getRecipeList() {
        return BrewerManager.recipeMap.values().toArray(new BrewerRecipe[0]);
    }
    
    public static boolean isItemValid(final ItemStack input) {
        return !input.func_190926_b() && BrewerManager.validationSet.contains(convertInput(input));
    }
    
    public static boolean isFluidValid(final FluidStack fluid) {
        return fluid != null && BrewerManager.validationFluids.contains(fluid.getFluid().getName());
    }
    
    public static void initialize() {
        final ItemStack goldenCarrot = new ItemStack(Items.field_151150_bK);
        final ItemStack rabbitFoot = new ItemStack(Items.field_179556_br);
        final ItemStack magmaCream = new ItemStack(Items.field_151064_bs);
        final ItemStack sugar = new ItemStack(Items.field_151102_aT);
        final ItemStack melon = new ItemStack(Items.field_151060_bw);
        final ItemStack spiderEye = new ItemStack(Items.field_151070_bp);
        final ItemStack ghastTear = new ItemStack(Items.field_151073_bk);
        final ItemStack blazePowder = new ItemStack(Items.field_151065_br);
        final ItemStack redstone = new ItemStack(Items.field_151137_ax);
        final ItemStack glowstone = new ItemStack(Items.field_151114_aO);
        final ItemStack fermentedSpiderEye = new ItemStack(Items.field_151071_bq);
        final ItemStack emerald = new ItemStack(Items.field_151166_bC);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, new ItemStack(Items.field_151075_bm), PotionTypes.field_185233_e);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, rabbitFoot, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, magmaCream, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, sugar, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, melon, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, spiderEye, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, ghastTear, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, blazePowder, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, redstone, PotionTypes.field_185231_c);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, glowstone, PotionTypes.field_185232_d);
        addDefaultPotionRecipes(PotionTypes.field_185230_b, fermentedSpiderEye, PotionTypes.field_185226_I);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, goldenCarrot, PotionTypes.field_185234_f);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, rabbitFoot, PotionTypes.field_185238_j);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, magmaCream, PotionTypes.field_185241_m);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, sugar, PotionTypes.field_185243_o);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, new ItemStack(Items.field_151115_aP, 1, 3), PotionTypes.field_185248_t);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, melon, PotionTypes.field_185250_v);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, spiderEye, PotionTypes.field_185254_z);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, ghastTear, PotionTypes.field_185220_C);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, blazePowder, PotionTypes.field_185223_F);
        addDefaultPotionRecipes(PotionTypes.field_185234_f, fermentedSpiderEye, PotionTypes.field_185236_h);
        addDefaultPotionRecipes(PotionTypes.field_185238_j, fermentedSpiderEye, PotionTypes.field_185246_r);
        addDefaultPotionRecipes(PotionTypes.field_185243_o, fermentedSpiderEye, PotionTypes.field_185246_r);
        addDefaultPotionRecipes(PotionTypes.field_185250_v, fermentedSpiderEye, PotionTypes.field_185252_x);
        addDefaultPotionRecipes(PotionTypes.field_185254_z, fermentedSpiderEye, PotionTypes.field_185252_x);
        addDefaultPotionRecipes(PotionTypes.field_185234_f, redstone, PotionTypes.field_185235_g);
        addDefaultPotionRecipes(PotionTypes.field_185236_h, redstone, PotionTypes.field_185237_i);
        addDefaultPotionRecipes(PotionTypes.field_185238_j, redstone, PotionTypes.field_185239_k);
        addDefaultPotionRecipes(PotionTypes.field_185241_m, redstone, PotionTypes.field_185242_n);
        addDefaultPotionRecipes(PotionTypes.field_185243_o, redstone, PotionTypes.field_185244_p);
        addDefaultPotionRecipes(PotionTypes.field_185246_r, redstone, PotionTypes.field_185247_s);
        addDefaultPotionRecipes(PotionTypes.field_185248_t, redstone, PotionTypes.field_185249_u);
        addDefaultPotionRecipes(PotionTypes.field_185254_z, redstone, PotionTypes.field_185218_A);
        addDefaultPotionRecipes(PotionTypes.field_185220_C, redstone, PotionTypes.field_185221_D);
        addDefaultPotionRecipes(PotionTypes.field_185223_F, redstone, PotionTypes.field_185224_G);
        addDefaultPotionRecipes(PotionTypes.field_185226_I, redstone, PotionTypes.field_185227_J);
        addDefaultPotionRecipes(PotionTypes.field_185238_j, glowstone, PotionTypes.field_185240_l);
        addDefaultPotionRecipes(PotionTypes.field_185243_o, glowstone, PotionTypes.field_185245_q);
        addDefaultPotionRecipes(PotionTypes.field_185250_v, glowstone, PotionTypes.field_185251_w);
        addDefaultPotionRecipes(PotionTypes.field_185252_x, glowstone, PotionTypes.field_185253_y);
        addDefaultPotionRecipes(PotionTypes.field_185254_z, glowstone, PotionTypes.field_185219_B);
        addDefaultPotionRecipes(PotionTypes.field_185220_C, glowstone, PotionTypes.field_185222_E);
        addDefaultPotionRecipes(PotionTypes.field_185223_F, glowstone, PotionTypes.field_185225_H);
        addDefaultPotionRecipes(PotionTypes.field_185235_g, fermentedSpiderEye, PotionTypes.field_185237_i);
        addDefaultPotionRecipes(PotionTypes.field_185239_k, fermentedSpiderEye, PotionTypes.field_185247_s);
        addDefaultPotionRecipes(PotionTypes.field_185244_p, fermentedSpiderEye, PotionTypes.field_185247_s);
        addDefaultPotionRecipes(PotionTypes.field_185218_A, fermentedSpiderEye, PotionTypes.field_185252_x);
        addDefaultPotionRecipes(PotionTypes.field_185251_w, fermentedSpiderEye, PotionTypes.field_185253_y);
        addDefaultPotionRecipes(PotionTypes.field_185219_B, fermentedSpiderEye, PotionTypes.field_185253_y);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, ItemMaterial.dustBasalz, CorePotions.haste);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, ItemMaterial.dustObsidian, CorePotions.resistance);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, ItemMaterial.dustBlitz, CorePotions.levitation);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, ItemMaterial.dustBlizz, CorePotions.absorption);
        addDefaultPotionRecipes(PotionTypes.field_185233_e, emerald, CorePotions.luck);
        addDefaultPotionRecipes(CorePotions.luck, fermentedSpiderEye, CorePotions.unluck);
        addDefaultPotionRecipes(PotionTypes.field_185220_C, fermentedSpiderEye, CorePotions.wither);
        addDefaultPotionRecipes(CorePotions.haste, redstone, CorePotions.hasteLong);
        addDefaultPotionRecipes(CorePotions.resistance, redstone, CorePotions.resistanceLong);
        addDefaultPotionRecipes(CorePotions.levitation, redstone, CorePotions.levitationLong);
        addDefaultPotionRecipes(CorePotions.absorption, redstone, CorePotions.absorptionLong);
        addDefaultPotionRecipes(CorePotions.luck, redstone, CorePotions.luckLong);
        addDefaultPotionRecipes(CorePotions.unluck, redstone, CorePotions.unluckLong);
        addDefaultPotionRecipes(CorePotions.wither, redstone, CorePotions.witherLong);
        addDefaultPotionRecipes(CorePotions.haste, glowstone, CorePotions.hasteStrong);
        addDefaultPotionRecipes(CorePotions.resistance, glowstone, CorePotions.resistanceStrong);
        addDefaultPotionRecipes(CorePotions.absorption, glowstone, CorePotions.absorptionStrong);
        addDefaultPotionRecipes(CorePotions.luck, glowstone, CorePotions.luckStrong);
        addDefaultPotionRecipes(CorePotions.unluck, glowstone, CorePotions.unluckStrong);
        addDefaultPotionRecipes(CorePotions.wither, glowstone, CorePotions.witherStrong);
        int max = 4;
        addSwapPotionRecipes("leaping", max);
        addSwapPotionRecipes("swiftness", max);
        addSwapPotionRecipes("healing", max);
        addSwapPotionRecipes("harming", max);
        addSwapPotionRecipes("poison", max);
        addSwapPotionRecipes("regeneration", max);
        addSwapPotionRecipes("strength", max);
        addSwapPotionRecipes("haste", 4);
        addSwapPotionRecipes("resistance", 4);
        addSwapPotionRecipes("absorption", max);
        addSwapPotionRecipes("luck", max);
        addSwapPotionRecipes("unluck", max);
        addSwapPotionRecipes("wither", max);
        max = 3;
        addSwapPotionRecipes("leaping", max, "+");
        addSwapPotionRecipes("swiftness", max, "+");
        addSwapPotionRecipes("poison", max, "+");
        addSwapPotionRecipes("regeneration", max, "+");
        addSwapPotionRecipes("strength", max, "+");
        addSwapPotionRecipes("haste", max, "+");
        addSwapPotionRecipes("resistance", max, "+");
        addSwapPotionRecipes("absorption", max, "+");
        addSwapPotionRecipes("luck", max, "+");
        addSwapPotionRecipes("unluck", max, "+");
        addSwapPotionRecipes("wither", max, "+");
    }
    
    public static void refresh() {
        final Map<List<Integer>, BrewerRecipe> tempMap = (Map<List<Integer>, BrewerRecipe>)new Object2ObjectOpenHashMap(BrewerManager.recipeMap.size());
        final Set<ComparableItemStackValidatedNBT> tempSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        for (final Map.Entry<List<Integer>, BrewerRecipe> entry : BrewerManager.recipeMap.entrySet()) {
            final BrewerRecipe tempRecipe = entry.getValue();
            final ComparableItemStackValidatedNBT input = convertInput(tempRecipe.input);
            tempMap.put(Arrays.asList(input.hashCode(), FluidHelper.getFluidHash(tempRecipe.inputFluid)), tempRecipe);
            tempSet.add(input);
        }
        BrewerManager.recipeMap.clear();
        BrewerManager.recipeMap = tempMap;
        BrewerManager.validationSet.clear();
        BrewerManager.validationSet = tempSet;
    }
    
    public static BrewerRecipe addRecipe(final int energy, final ItemStack input, final FluidStack inputFluid, final FluidStack outputFluid) {
        if (input.func_190926_b() || inputFluid == null || outputFluid == null || energy <= 0 || recipeExists(input, inputFluid)) {
            return null;
        }
        final BrewerRecipe recipe = new BrewerRecipe(input, inputFluid, outputFluid, energy);
        BrewerManager.recipeMap.put(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(inputFluid)), recipe);
        BrewerManager.validationSet.add(convertInput(input));
        BrewerManager.validationFluids.add(inputFluid.getFluid().getName());
        return recipe;
    }
    
    public static BrewerRecipe removeRecipe(final ItemStack input, final FluidStack fluid) {
        return BrewerManager.recipeMap.remove(Arrays.asList(convertInput(input).hashCode(), FluidHelper.getFluidHash(fluid)));
    }
    
    public static ComparableItemStackValidatedNBT convertInput(final ItemStack stack) {
        return new ComparableItemStackValidatedNBT(stack, BrewerManager.oreValidator);
    }
    
    public static void addDefaultPotionRecipes(final PotionType input, final ItemStack reagent, final PotionType output) {
        addRecipe(4800, reagent, TFFluids.getPotion(500, input), TFFluids.getPotion(500, output));
        addRecipe(4800, reagent, TFFluids.getSplashPotion(500, input), TFFluids.getSplashPotion(500, output));
        addRecipe(4800, reagent, TFFluids.getLingeringPotion(500, input), TFFluids.getLingeringPotion(500, output));
        addSwapPotionRecipes(input);
        addSwapPotionRecipes(output);
    }
    
    public static void addSwapPotionRecipes(final PotionType potion) {
        addRecipe(4800, new ItemStack(Items.field_151016_H), TFFluids.getPotion(500, potion), TFFluids.getSplashPotion(500, potion));
        addRecipe(4800, new ItemStack(Items.field_185157_bK), TFFluids.getSplashPotion(500, potion), TFFluids.getLingeringPotion(500, potion));
    }
    
    public static void addSwapPotionRecipes(final String baseName, final int maxRank) {
        addSwapPotionRecipes(baseName, maxRank, "");
    }
    
    public static void addSwapPotionRecipes(final String baseName, final int maxRank, final String postfix) {
        for (int i = maxRank; i > 2; --i) {
            final PotionType type = getPotionType(baseName, i, postfix);
            if (type != PotionTypes.field_185229_a) {
                addSwapPotionRecipes(type);
            }
        }
    }
    
    public static PotionType getPotionType(final String baseName, final int rank, final String postfix) {
        PotionType ret = null;
        switch (rank) {
            case 1: {
                ret = PotionType.func_185168_a(baseName);
                break;
            }
            case 2: {
                ret = PotionType.func_185168_a("cofhcore:" + baseName + 2 + postfix);
                if (ret == PotionTypes.field_185229_a) {
                    ret = PotionType.func_185168_a("strong_" + baseName);
                    break;
                }
                break;
            }
            default: {
                ret = PotionType.func_185168_a("cofhcore:" + baseName + rank + postfix);
                break;
            }
        }
        return ret;
    }
    
    static {
        BrewerManager.recipeMap = (Map<List<Integer>, BrewerRecipe>)new Object2ObjectOpenHashMap();
        BrewerManager.validationSet = (Set<ComparableItemStackValidatedNBT>)new ObjectOpenHashSet();
        BrewerManager.validationFluids = (Set<String>)new ObjectOpenHashSet();
        (BrewerManager.oreValidator = new OreValidator()).addPrefix("dust");
        BrewerManager.oreValidator.addPrefix("gem");
    }
    
    public static class BrewerRecipe
    {
        final ItemStack input;
        final FluidStack inputFluid;
        final FluidStack outputFluid;
        final int energy;
        
        BrewerRecipe(final ItemStack input, final FluidStack inputFluid, final FluidStack outputFluid, final int energy) {
            this.input = input;
            this.inputFluid = inputFluid;
            this.outputFluid = outputFluid;
            this.energy = energy;
        }
        
        public ItemStack getInput() {
            return this.input;
        }
        
        public FluidStack getInputFluid() {
            return this.inputFluid;
        }
        
        public FluidStack getOutputFluid() {
            return this.outputFluid;
        }
        
        public int getEnergy() {
            return this.energy;
        }
    }
}
