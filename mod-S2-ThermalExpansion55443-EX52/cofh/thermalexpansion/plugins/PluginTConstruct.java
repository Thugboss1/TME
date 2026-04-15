// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins;

import cofh.core.util.helpers.StringHelper;
import java.util.Locale;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.block.Block;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.util.managers.machine.CrucibleManager;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.fluids.FluidRegistry;

public class PluginTConstruct extends PluginTEBase
{
    public static final String MOD_ID = "tconstruct";
    public static final String MOD_NAME = "Tinkers' Construct";
    
    public PluginTConstruct() {
        super("tconstruct", "Tinkers' Construct");
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack slimeCongealed = this.getItemStack("slime_congealed", 1, 0);
        final ItemStack slimeCongealedMagma = this.getItemStack("slime_congealed", 1, 4);
        final ItemStack saplingSlimeBlue = this.getItemStack("slime_sapling", 1, 0);
        final ItemStack saplingSlimePurple = this.getItemStack("slime_sapling", 1, 1);
        final ItemStack saplingSlimeMagma = this.getItemStack("slime_sapling", 1, 2);
        final Block log = this.getBlock("slime_congealed");
        final Block leaves = this.getBlock("slime_leaves");
        final Fluid blueslime = FluidRegistry.getFluid("blueslime");
        final Fluid emerald = FluidRegistry.getFluid("emerald");
        this.addRecipeSet("iron");
        this.addRecipeSet("gold");
        if (emerald != null) {
            CrucibleManager.addRecipe(4000, new ItemStack(Items.field_151166_bC), new FluidStack(emerald, 666));
            CrucibleManager.addRecipe(8000, new ItemStack(Blocks.field_150412_bA), new FluidStack(emerald, 1332));
            CrucibleManager.addRecipe(32000, new ItemStack(Blocks.field_150475_bE), new FluidStack(emerald, 5994));
        }
        this.addRecipeSet("copper");
        this.addRecipeSet("tin");
        this.addRecipeSet("silver");
        this.addRecipeSet("lead");
        this.addRecipeSet("aluminum");
        this.addRecipeSet("nickel");
        this.addRecipeSet("platinum");
        this.addRecipeSet("iridium");
        this.addRecipeSet("steel");
        this.addRecipeSet("electrum");
        this.addRecipeSet("invar");
        this.addRecipeSet("bronze");
        this.addRecipeSet("constantan");
        this.addRecipeSet("signalum");
        this.addRecipeSet("lumium");
        this.addRecipeSet("enderium");
        this.addRecipeSet("ardite");
        this.addRecipeSet("cobalt");
        this.addRecipeSet("manyullyn");
        InsolatorManager.addDefaultTreeRecipe(saplingSlimeBlue, ItemHelper.cloneStack(slimeCongealed, 6), saplingSlimeBlue);
        InsolatorManager.addDefaultTreeRecipe(saplingSlimePurple, ItemHelper.cloneStack(slimeCongealed, 6), saplingSlimePurple);
        InsolatorManager.addDefaultTreeRecipe(saplingSlimeMagma, ItemHelper.cloneStack(slimeCongealedMagma, 6), saplingSlimeMagma);
        TapperManager.addStandardMapping(slimeCongealed, new FluidStack(blueslime, 25));
        TapperManager.addStandardMapping(slimeCongealedMagma, new FluidStack(blueslime, 25));
        this.addLeafMapping(log, 0, leaves, 0);
        this.addLeafMapping(log, 0, leaves, 1);
        this.addLeafMapping(log, 4, leaves, 2);
    }
    
    protected boolean addRecipeSet(String oreType) {
        if (oreType == null || oreType.isEmpty()) {
            return false;
        }
        final Fluid fluid = FluidRegistry.getFluid(oreType.toLowerCase(Locale.ENGLISH));
        if (fluid == null) {
            return false;
        }
        oreType = StringHelper.titleCase(oreType);
        final int energy = 4000;
        final int fluidIngot = 144;
        final String nuggetName = "nugget" + oreType;
        final String ingotName = "ingot" + oreType;
        final String oreName = "ore" + oreType;
        final String blockName = "block" + oreType;
        final String dustName = "dust" + oreType;
        final String plateName = "plate" + oreType;
        final ItemStack nugget = ItemHelper.getOre(nuggetName);
        final ItemStack ingot = ItemHelper.getOre(ingotName);
        final ItemStack ore = ItemHelper.getOre(oreName);
        final ItemStack block = ItemHelper.getOre(blockName);
        final ItemStack dust = ItemHelper.getOre(dustName);
        final ItemStack plate = ItemHelper.getOre(plateName);
        if (!nugget.func_190926_b()) {
            CrucibleManager.addRecipe(energy / 8, nugget, new FluidStack(fluid, fluidIngot / 9));
        }
        if (!ingot.func_190926_b()) {
            CrucibleManager.addRecipe(energy, ingot, new FluidStack(fluid, fluidIngot));
        }
        if (!ore.func_190926_b()) {
            CrucibleManager.addRecipe(energy * 2, ore, new FluidStack(fluid, fluidIngot * 2));
        }
        if (!block.func_190926_b()) {
            CrucibleManager.addRecipe(energy * 8, block, new FluidStack(fluid, fluidIngot * 9));
        }
        if (!dust.func_190926_b()) {
            CrucibleManager.addRecipe(energy / 2, dust, new FluidStack(fluid, fluidIngot));
        }
        if (!plate.func_190926_b()) {
            CrucibleManager.addRecipe(energy, plate, new FluidStack(fluid, fluidIngot));
        }
        return true;
    }
}
