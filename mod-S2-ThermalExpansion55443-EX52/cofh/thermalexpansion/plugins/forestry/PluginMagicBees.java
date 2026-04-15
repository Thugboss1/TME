// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.forestry;

import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginMagicBees extends PluginTEBase
{
    public static final String PARENT_ID = "forestry";
    public static final String MOD_ID = "magicbees";
    public static final String MOD_NAME = "Magic Bees";
    
    public PluginMagicBees() {
        super("magicbees", "Magic Bees");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack honeydew = this.getItemStack("forestry", "honeydew", 1, 0);
        final ItemStack dropHoney = this.getItemStack("forestry", "honey_drop", 1, 0);
        final ItemStack propolis = this.getItemStack("forestry", "propolis", 1, 0);
        final ItemStack propolisPulsating = this.getItemStack("forestry", "propolis", 1, 2);
        final ItemStack wax = this.getItemStack("forestry", "beeswax", 1, 0);
        final ItemStack waxRefractory = this.getItemStack("forestry", "refractory_wax", 1, 0);
        final ItemStack combMundane = this.getItemStack("beecomb", 1, 0);
        final ItemStack combMolten = this.getItemStack("beecomb", 1, 1);
        final ItemStack combOccult = this.getItemStack("beecomb", 1, 2);
        final ItemStack combOtherworldy = this.getItemStack("beecomb", 1, 3);
        final ItemStack combTransmuting = this.getItemStack("beecomb", 1, 4);
        final ItemStack combPapery = this.getItemStack("beecomb", 1, 5);
        final ItemStack combSoul = this.getItemStack("beecomb", 1, 6);
        final ItemStack combFurtive = this.getItemStack("beecomb", 1, 7);
        final ItemStack combMemory = this.getItemStack("beecomb", 1, 8);
        final ItemStack combTemporal = this.getItemStack("beecomb", 1, 9);
        final ItemStack combForgotten = this.getItemStack("beecomb", 1, 10);
        final ItemStack combWindy = this.getItemStack("beecomb", 1, 11);
        final ItemStack combFirey = this.getItemStack("beecomb", 1, 12);
        final ItemStack combWatery = this.getItemStack("beecomb", 1, 13);
        final ItemStack combEarthy = this.getItemStack("beecomb", 1, 14);
        final ItemStack combDestabilized = this.getItemStack("beecomb", 1, 15);
        final ItemStack combCarbon = this.getItemStack("beecomb", 1, 16);
        final ItemStack combLux = this.getItemStack("beecomb", 1, 17);
        final ItemStack combEndearing = this.getItemStack("beecomb", 1, 18);
        final ItemStack dropIntellect = this.getItemStack("drop", 1, 1);
        final ItemStack dropDestabilized = this.getItemStack("drop", 1, 2);
        final ItemStack dropCarbon = this.getItemStack("drop", 1, 3);
        final ItemStack dropLux = this.getItemStack("drop", 1, 4);
        final ItemStack dropEndearing = this.getItemStack("drop", 1, 5);
        final ItemStack pollenPhased = this.getItemStack("pollen", 1, 1);
        final ItemStack propolisUnstable = this.getItemStack("propolis", 1, 0);
        final ItemStack waxMagic = this.getItemStack("wax", 1, 0);
        final ItemStack waxSoul = this.getItemStack("wax", 1, 1);
        final ItemStack waxAmnesic = this.getItemStack("wax", 1, 2);
        final int energy = 2000;
        CentrifugeManager.addRecipe(energy, combMundane, Arrays.asList(wax, dropHoney, waxMagic), Arrays.asList(90, 60, 10), null);
        CentrifugeManager.addRecipe(energy, combMolten, Arrays.asList(waxRefractory, dropHoney), Arrays.asList(86, 8), null);
        CentrifugeManager.addRecipe(energy, combOccult, Arrays.asList(waxMagic, dropHoney), Arrays.asList(100, 60), null);
        CentrifugeManager.addRecipe(energy, combOtherworldy, Arrays.asList(wax, dropHoney, waxMagic), Arrays.asList(50, 100, 20), null);
        CentrifugeManager.addRecipe(energy, combTransmuting, Arrays.asList(wax, propolisUnstable, waxMagic), Arrays.asList(80, 15, 80), null);
        CentrifugeManager.addRecipe(energy, combPapery, Arrays.asList(wax, new ItemStack(Items.field_151121_aF), waxMagic), Arrays.asList(80, 5, 20), null);
        CentrifugeManager.addRecipe(energy, combSoul, Arrays.asList(waxSoul, honeydew), Arrays.asList(95, 26), null);
        CentrifugeManager.addRecipe(energy, combFurtive, Arrays.asList(wax, honeydew, propolis), Arrays.asList(90, 35, 20), null);
        CentrifugeManager.addRecipe(energy, combMemory, Arrays.asList(waxMagic, honeydew, dropIntellect), Arrays.asList(90, 40, 10), null);
        CentrifugeManager.addRecipe(energy, combTemporal, Arrays.asList(waxMagic, honeydew, pollenPhased), Arrays.asList(100, 60, 5), null);
        CentrifugeManager.addRecipe(energy, combForgotten, Arrays.asList(waxAmnesic, dropHoney, propolisPulsating), Arrays.asList(50, 40, 50), null);
        CentrifugeManager.addRecipe(energy, combWindy, Arrays.asList(waxMagic, new ItemStack(Items.field_151008_G)), Arrays.asList(100, 60), null);
        CentrifugeManager.addRecipe(energy, combFirey, Arrays.asList(waxMagic, new ItemStack(Items.field_151065_br)), Arrays.asList(100, 60), null);
        CentrifugeManager.addRecipe(energy, combWatery, Arrays.asList(waxMagic, new ItemStack(Items.field_151100_aR, 1, 0)), Arrays.asList(100, 60), null);
        CentrifugeManager.addRecipe(energy, combEarthy, Arrays.asList(waxMagic, new ItemStack(Items.field_151119_aD)), Arrays.asList(100, 60), null);
        CentrifugeManager.addRecipe(energy, combDestabilized, Arrays.asList(waxMagic, dropDestabilized), Arrays.asList(55, 22), null);
        CentrifugeManager.addRecipe(energy, combCarbon, Arrays.asList(waxMagic, dropCarbon), Arrays.asList(55, 22), null);
        CentrifugeManager.addRecipe(energy, combLux, Arrays.asList(waxMagic, dropLux), Arrays.asList(55, 22), null);
        CentrifugeManager.addRecipe(energy, combEndearing, Arrays.asList(waxMagic, dropEndearing), Arrays.asList(55, 22), null);
    }
}
