// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.forestry;

import net.minecraftforge.fluids.Fluid;
import java.util.Collections;
import net.minecraft.item.Item;
import java.util.List;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.core.util.helpers.ItemHelper;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginExtraTrees extends PluginTEBase
{
    public static final String PARENT_ID = "forestry";
    public static final String MOD_ID = "extratrees";
    public static final String MOD_NAME = "Extra Trees";
    
    public PluginExtraTrees() {
        super("extratrees", "Extra Trees");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack mulch = this.getItemStack("forestry", "mulch", 1, 0);
        final Fluid juice = FluidRegistry.getFluid("juice");
        final Fluid seed_oil = FluidRegistry.getFluid("seed.oil");
        final Fluid juiceApple = FluidRegistry.getFluid("binnie.juice.apple");
        final Fluid juiceApricot = FluidRegistry.getFluid("binnie.juice.apricot");
        final Fluid juiceBanana = FluidRegistry.getFluid("binnie.juice.banana");
        final Fluid juiceCarrot = FluidRegistry.getFluid("binnie.juice.carrot");
        final Fluid juiceCherry = FluidRegistry.getFluid("binnie.juice.cherry");
        final Fluid juiceCranberry = FluidRegistry.getFluid("binnie.juice.cranberry");
        final Fluid juiceElderberry = FluidRegistry.getFluid("binnie.juice.elderberry");
        final Fluid juiceGrapefruit = FluidRegistry.getFluid("binnie.juice.grapefruit");
        final Fluid juiceLemon = FluidRegistry.getFluid("binnie.juice.lemon");
        final Fluid juiceLime = FluidRegistry.getFluid("binnie.juice.lime");
        final Fluid juiceOlive = FluidRegistry.getFluid("binnie.juice.olive");
        final Fluid juiceOrange = FluidRegistry.getFluid("binnie.juice.orange");
        final Fluid juicePeach = FluidRegistry.getFluid("binnie.juice.peach");
        final Fluid juicePear = FluidRegistry.getFluid("binnie.juice.pear");
        final Fluid juicePineapple = FluidRegistry.getFluid("binnie.juice.pineapple");
        final Fluid juicePlum = FluidRegistry.getFluid("binnie.juice.plum");
        final Fluid juiceRedGrape = FluidRegistry.getFluid("binnie.juice.red.grape");
        final Fluid juiceTomato = FluidRegistry.getFluid("binnie.juice.tomato");
        final Fluid juiceWhiteGrape = FluidRegistry.getFluid("binnie.juice.white.grape");
        final Fluid ciderApple = FluidRegistry.getFluid("binnie.cider.apple");
        final Fluid ciderPeach = FluidRegistry.getFluid("binnie.cider.peach");
        Fluid ciderPear = FluidRegistry.getFluid("binnie.cider.pear");
        if (ciderPear == null) {
            ciderPear = FluidRegistry.getFluid("binnie.ciderpear");
        }
        final Fluid wineApricot = FluidRegistry.getFluid("binnie.wine.apricot");
        final Fluid wineBanana = FluidRegistry.getFluid("binnie.wine.banana");
        final Fluid wineCarrot = FluidRegistry.getFluid("binnie.wine.carrot");
        final Fluid wineCherry = FluidRegistry.getFluid("binnie.wine.cherry");
        final Fluid wineCitrus = FluidRegistry.getFluid("binnie.wine.citrus");
        final Fluid wineCranberry = FluidRegistry.getFluid("binnie.wine.cranberry");
        final Fluid wineElderberry = FluidRegistry.getFluid("binnie.wine.elderberry");
        final Fluid winePlum = FluidRegistry.getFluid("binnie.wine.plum");
        final Fluid brandyApple = FluidRegistry.getFluid("binnie.brandy.apple");
        final Fluid brandyApricot = FluidRegistry.getFluid("binnie.brandy.apricot");
        final Fluid brandyCherry = FluidRegistry.getFluid("binnie.brandy.cherry");
        final Fluid brandyCitrus = FluidRegistry.getFluid("binnie.brandy.citrus");
        final Fluid brandyElderberry = FluidRegistry.getFluid("binnie.brandy.elderberry");
        final Fluid brandyFruit = FluidRegistry.getFluid("binnie.brandy.fruit");
        final Fluid brandyGrape = FluidRegistry.getFluid("binnie.brandy.grape");
        final Fluid brandyPear = FluidRegistry.getFluid("binnie.brandy.pear");
        final Fluid brandyPlum = FluidRegistry.getFluid("binnie.brandy.plum");
        final Fluid liquorApple = FluidRegistry.getFluid("binnie.liquor.apple");
        final Fluid liquorApricot = FluidRegistry.getFluid("binnie.liquor.apricot");
        final Fluid liquorCherry = FluidRegistry.getFluid("binnie.liquor.cherry");
        final Fluid liquorElderberry = FluidRegistry.getFluid("binnie.liquor.elderberry");
        final Fluid liquorFruit = FluidRegistry.getFluid("binnie.liquor.fruit");
        final Fluid liquorPear = FluidRegistry.getFluid("binnie.liquor.pear");
        final Fluid spiritNeutral = FluidRegistry.getFluid("binnie.spirit.neutral");
        int energy = 2400;
        if (juice != null) {
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropOrange"), 1), mulch, new FluidStack(juice, 400), 15, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropKumquat"), 1), mulch, new FluidStack(juice, 300), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropLime"), 1), mulch, new FluidStack(juice, 300), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropBlackthorn"), 1), mulch, new FluidStack(juice, 50), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropApricot"), 1), mulch, new FluidStack(juice, 150), 40, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropGrapefruit"), 1), mulch, new FluidStack(juice, 500), 15, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPeach"), 1), mulch, new FluidStack(juice, 150), 40, false);
            TransposerManager.addExtractRecipe(energy, this.getItemStack("food", 1, 15), mulch, new FluidStack(juice, 400), 15, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPomelo"), 1), mulch, new FluidStack(juice, 300), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPear"), 1), mulch, new FluidStack(juice, 300), 20, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropSandPear"), 1), mulch, new FluidStack(juice, 200), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPeach"), 1), mulch, new FluidStack(juice, 150), 40, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropBanana"), 1), mulch, new FluidStack(juice, 100), 30, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPlantain"), 1), mulch, new FluidStack(juice, 100), 40, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropElderberry"), 1), mulch, new FluidStack(juice, 100), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropOsangeOrange"), 1), mulch, new FluidStack(juice, 300), 15, false);
        }
        if (seed_oil != null) {
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropAlmond"), 1), mulch, new FluidStack(seed_oil, 80), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropHazelnut"), 1), mulch, new FluidStack(seed_oil, 150), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropBeechnut"), 1), mulch, new FluidStack(seed_oil, 100), 4, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPecan"), 1), mulch, new FluidStack(seed_oil, 50), 2, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropBrazilNut"), 1), mulch, new FluidStack(seed_oil, 20), 2, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropFig"), 1), mulch, new FluidStack(seed_oil, 50), 3, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropAcorn"), 1), mulch, new FluidStack(seed_oil, 50), 3, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropOlive"), 1), mulch, new FluidStack(seed_oil, 50), 3, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropGingkoNut"), 1), mulch, new FluidStack(seed_oil, 50), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropCoffee"), 1), mulch, new FluidStack(seed_oil, 20), 2, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropClove"), 1), mulch, new FluidStack(seed_oil, 25), 2, false);
        }
        energy = 5000;
        final FluidStack spiritNeutralStack = new FluidStack(spiritNeutral, 200);
        RefineryManager.addRecipe(energy, new FluidStack(liquorApple, 500), spiritNeutralStack);
        RefineryManager.addRecipe(energy, new FluidStack(liquorApricot, 500), spiritNeutralStack);
        RefineryManager.addRecipe(energy, new FluidStack(liquorCherry, 500), spiritNeutralStack);
        RefineryManager.addRecipe(energy, new FluidStack(liquorElderberry, 500), spiritNeutralStack);
        RefineryManager.addRecipe(energy, new FluidStack(liquorFruit, 500), spiritNeutralStack);
        RefineryManager.addRecipe(energy, new FluidStack(liquorPear, 500), spiritNeutralStack);
        final FluidStack liquorFruitStack = new FluidStack(liquorFruit, 200);
        RefineryManager.addRecipe(energy, new FluidStack(brandyApple, 500), new FluidStack(liquorApple, 200));
        RefineryManager.addRecipe(energy, new FluidStack(brandyApricot, 500), new FluidStack(liquorApricot, 200));
        RefineryManager.addRecipe(energy, new FluidStack(brandyCherry, 500), new FluidStack(liquorCherry, 200));
        RefineryManager.addRecipe(energy, new FluidStack(brandyCitrus, 500), liquorFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(brandyElderberry, 500), new FluidStack(liquorElderberry, 200));
        RefineryManager.addRecipe(energy, new FluidStack(brandyFruit, 500), liquorFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(brandyPear, 500), new FluidStack(liquorPear, 200));
        RefineryManager.addRecipe(energy, new FluidStack(brandyPlum, 500), liquorFruitStack);
        final FluidStack brandyFruitStack = new FluidStack(brandyFruit, 200);
        RefineryManager.addRecipe(energy, new FluidStack(ciderApple, 500), new FluidStack(brandyApple, 200));
        RefineryManager.addRecipe(energy, new FluidStack(ciderPeach, 500), brandyFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(ciderPear, 500), new FluidStack(brandyPear, 200));
        RefineryManager.addRecipe(energy, new FluidStack(wineApricot, 500), new FluidStack(brandyApricot, 200));
        RefineryManager.addRecipe(energy, new FluidStack(wineBanana, 500), brandyFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(wineCarrot, 500), brandyFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(wineCherry, 500), new FluidStack(brandyCherry, 200));
        RefineryManager.addRecipe(energy, new FluidStack(wineCitrus, 500), new FluidStack(brandyCitrus, 200));
        RefineryManager.addRecipe(energy, new FluidStack(wineCranberry, 500), brandyFruitStack);
        RefineryManager.addRecipe(energy, new FluidStack(wineElderberry, 500), new FluidStack(brandyElderberry, 200));
        RefineryManager.addRecipe(energy, new FluidStack(winePlum, 500), new FluidStack(brandyPlum, 200));
        energy = 2000;
        if (juiceApple != null) {
            CentrifugeManager.addRecipe(energy, new ItemStack(Items.field_151034_e), new ArrayList<ItemStack>(), new FluidStack(juiceApple, 200));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 0), new ArrayList<ItemStack>(), new FluidStack(juiceApple, 150));
        }
        if (juiceApricot != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 10), new ArrayList<ItemStack>(), new FluidStack(juiceApricot, 150));
        }
        if (juiceBanana != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 28), new ArrayList<ItemStack>(), new FluidStack(juiceBanana, 100));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 29), new ArrayList<ItemStack>(), new FluidStack(juiceBanana, 100));
        }
        if (juiceCherry != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("forestry", "fruits", 1, 0), new ArrayList<ItemStack>(), new FluidStack(juiceCherry, 50));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 4), new ArrayList<ItemStack>(), new FluidStack(juiceCherry, 50));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 5), new ArrayList<ItemStack>(), new FluidStack(juiceCherry, 50));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 6), new ArrayList<ItemStack>(), new FluidStack(juiceCherry, 50));
        }
        if (juiceElderberry != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 34), new ArrayList<ItemStack>(), new FluidStack(juiceElderberry, 100));
        }
        if (juiceLemon != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("forestry", "fruits", 1, 3), new ArrayList<ItemStack>(), new FluidStack(juiceLemon, 400));
        }
        if (juiceLime != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 3), new ArrayList<ItemStack>(), new FluidStack(juiceLime, 300));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 16), new ArrayList<ItemStack>(), new FluidStack(juiceLime, 300));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 17), new ArrayList<ItemStack>(), new FluidStack(juiceLime, 300));
        }
        if (juiceOrange != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 1), new ArrayList<ItemStack>(), new FluidStack(juiceOrange, 400));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 13), new ArrayList<ItemStack>(), new FluidStack(juiceOrange, 300));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 18), new ArrayList<ItemStack>(), new FluidStack(juiceOrange, 400));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 21), new ArrayList<ItemStack>(), new FluidStack(juiceOrange, 300));
        }
        if (juicePeach != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 12), new ArrayList<ItemStack>(), new FluidStack(juicePeach, 150));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 19), new ArrayList<ItemStack>(), new FluidStack(juicePeach, 150));
        }
        if (juicePlum != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("forestry", "fruits", 1, 4), new ArrayList<ItemStack>(), new FluidStack(juicePlum, 100));
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 8), new ArrayList<ItemStack>(), new FluidStack(juicePlum, 100));
        }
        if (juiceCarrot != null) {
            CentrifugeManager.addRecipe(energy, new ItemStack(Items.field_151172_bF), new ArrayList<ItemStack>(), new FluidStack(juiceCarrot, 200));
            CentrifugeManager.addRecipe(energy, new ItemStack(Items.field_151146_bM), Collections.singletonList(new ItemStack((Item)Items.field_151112_aM)), new FluidStack(juiceCarrot, 200));
        }
        if (juiceGrapefruit != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 11), new ArrayList<ItemStack>(), new FluidStack(juiceGrapefruit, 500));
        }
        if (juicePear != null) {
            CentrifugeManager.addRecipe(energy, this.getItemStack("food", 1, 22), new ArrayList<ItemStack>(), new FluidStack(juiceGrapefruit, 300));
        }
    }
}
