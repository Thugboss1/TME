// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.forestry;

import net.minecraftforge.fluids.Fluid;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import cofh.thermalexpansion.util.managers.machine.RefineryManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidRegistry;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginForestry extends PluginTEBase
{
    public static final String MOD_ID = "forestry";
    public static final String MOD_NAME = "Forestry";
    
    public PluginForestry() {
        super("forestry", "Forestry");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack woodPile = this.getItemStack("wood_pile", 1);
        final ItemStack combHoney = this.getItemStack("bee_combs", 1, 0);
        final ItemStack combCocoa = this.getItemStack("bee_combs", 1, 1);
        final ItemStack combSimmering = this.getItemStack("bee_combs", 1, 2);
        final ItemStack combStringy = this.getItemStack("bee_combs", 1, 3);
        final ItemStack combFrozen = this.getItemStack("bee_combs", 1, 4);
        final ItemStack combDripping = this.getItemStack("bee_combs", 1, 5);
        final ItemStack combSilky = this.getItemStack("bee_combs", 1, 6);
        final ItemStack combParched = this.getItemStack("bee_combs", 1, 7);
        final ItemStack combMysterious = this.getItemStack("bee_combs", 1, 8);
        final ItemStack combIrradiated = this.getItemStack("bee_combs", 1, 9);
        final ItemStack combPowdery = this.getItemStack("bee_combs", 1, 10);
        final ItemStack combReddened = this.getItemStack("bee_combs", 1, 11);
        final ItemStack combDarkened = this.getItemStack("bee_combs", 1, 12);
        final ItemStack combOmega = this.getItemStack("bee_combs", 1, 13);
        final ItemStack combWheat = this.getItemStack("bee_combs", 1, 14);
        final ItemStack combMossy = this.getItemStack("bee_combs", 1, 15);
        final ItemStack combMellow = this.getItemStack("bee_combs", 1, 16);
        final ItemStack honeydew = this.getItemStack("honeydew");
        final ItemStack dropHoney = this.getItemStack("honey_drop", 1, 0);
        final ItemStack dropHoneyCharged = this.getItemStack("honey_drop", 1, 1);
        final ItemStack dropHoneyOmega = this.getItemStack("honey_drop", 1, 2);
        final ItemStack pollenCrystalline = this.getItemStack("pollen", 1, 1);
        final ItemStack propolis = this.getItemStack("propolis", 1, 0);
        final ItemStack propolisSticky = this.getItemStack("propolis", 1, 1);
        final ItemStack propolisPulsating = this.getItemStack("propolis", 1, 2);
        final ItemStack propolisSilky = this.getItemStack("propolis", 1, 3);
        final ItemStack capsule = this.getItemStack("capsule", 1, 1);
        final ItemStack capsuleRefactory = this.getItemStack("refractory", 1, 1);
        final ItemStack wax = this.getItemStack("beeswax");
        final ItemStack waxRefractory = this.getItemStack("refractory_wax");
        final ItemStack silkWisp = this.getItemStack("crafting_material", 1, 2);
        final ItemStack mulch = this.getItemStack("mulch");
        final ItemStack phosphor = this.getItemStack("phosphor");
        final Fluid biomass = FluidRegistry.getFluid("biomass");
        final Fluid ethanol = FluidRegistry.getFluid("bio.ethanol");
        final Fluid honey = FluidRegistry.getFluid("for.honey");
        final Fluid juice = FluidRegistry.getFluid("juice");
        final Fluid seed_oil = FluidRegistry.getFluid("seed.oil");
        FurnaceManager.addRecipePyrolysis(4000, woodPile, new ItemStack(Items.field_151044_h, 6, 1), 600);
        if (biomass != null && ethanol != null) {
            RefineryManager.addRecipe(3000, new FluidStack(biomass, 100), new FluidStack(ethanol, 30));
        }
        int energy = 2400;
        if (honey != null) {
            TransposerManager.addExtractRecipe(energy, honeydew, ItemStack.field_190927_a, new FluidStack(honey, 100), 0, false);
            TransposerManager.addExtractRecipe(energy, dropHoney, propolis, new FluidStack(honey, 100), 5, false);
        }
        if (juice != null) {
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(Items.field_151034_e, 1), mulch, new FluidStack(juice, 200), 20, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(Items.field_151172_bF, 1), mulch, new FluidStack(juice, 200), 20, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropDate"), 1), mulch, new FluidStack(juice, 50), 20, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropLemon"), 1), mulch, new FluidStack(juice, 400), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPapaya"), 1), mulch, new FluidStack(juice, 600), 10, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropPlum"), 1), mulch, new FluidStack(juice, 100), 60, false);
        }
        if (seed_oil != null) {
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropCherry"), 1), mulch, new FluidStack(seed_oil, 50), 5, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropChestnut"), 1), mulch, new FluidStack(seed_oil, 220), 2, false);
            TransposerManager.addExtractRecipe(energy, ItemHelper.cloneStack(ItemHelper.getOre("cropWalnut"), 1), mulch, new FluidStack(seed_oil, 180), 5, false);
        }
        TransposerManager.addContainerOverride(capsule, wax, 10);
        TransposerManager.addContainerOverride(capsuleRefactory, waxRefractory, 10);
        energy = 2000;
        CentrifugeManager.addRecipe(energy, combHoney, Arrays.asList(wax, dropHoney), Arrays.asList(100, 40), null);
        CentrifugeManager.addRecipe(energy, combCocoa, Arrays.asList(wax, new ItemStack(Items.field_151100_aR, 1, 3)), Arrays.asList(100, 50), null);
        CentrifugeManager.addRecipe(energy, combSimmering, Arrays.asList(waxRefractory, ItemHelper.cloneStack(phosphor, 2)), Arrays.asList(100, 70), null);
        CentrifugeManager.addRecipe(energy, combStringy, Arrays.asList(propolis, dropHoney), Arrays.asList(100, 40), null);
        CentrifugeManager.addRecipe(energy, combFrozen, Arrays.asList(wax, dropHoney, new ItemStack(Items.field_151126_ay), pollenCrystalline), Arrays.asList(80, 70, 40, 20), null);
        CentrifugeManager.addRecipe(energy, combDripping, Arrays.asList(honeydew, dropHoney), Arrays.asList(100, 40), null);
        CentrifugeManager.addRecipe(energy, combSilky, Arrays.asList(dropHoney, propolisSilky), Arrays.asList(100, 80), null);
        CentrifugeManager.addRecipe(energy, combParched, Arrays.asList(wax, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combMysterious, Arrays.asList(propolisPulsating, dropHoney), Arrays.asList(100, 40), null);
        CentrifugeManager.addRecipe(energy, combPowdery, Arrays.asList(new ItemStack(Items.field_151016_H), wax, dropHoney), Arrays.asList(90, 20, 20), null);
        CentrifugeManager.addRecipe(energy, combWheat, Arrays.asList(new ItemStack(Items.field_151015_O), wax, dropHoney), Arrays.asList(80, 20, 20), null);
        CentrifugeManager.addRecipe(energy, combMossy, Arrays.asList(wax, dropHoney), Arrays.asList(100, 90), null);
        CentrifugeManager.addRecipe(energy, combMellow, Arrays.asList(honeydew, new ItemStack(Items.field_151128_bU), wax), Arrays.asList(60, 30, 20), null);
        CentrifugeManager.addRecipe(energy, propolisSilky, Arrays.asList(silkWisp, propolis), Arrays.asList(60, 10), null);
    }
}
