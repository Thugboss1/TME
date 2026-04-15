// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.modules;

import forestry.api.circuits.ICircuitLayout;
import net.minecraft.item.Item;
import binnie.extrabees.circuit.AlvearySimulatorCircuitType;
import forestry.api.circuits.ICircuitSocketType;
import binnie.extrabees.circuit.BinnieCircuitLayout;
import binnie.extrabees.circuit.BinnieCircuitSocketType;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import binnie.core.Mods;
import binnie.core.util.RecipeUtil;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import binnie.extrabees.machines.TileExtraBeeAlveary;
import binnie.core.BinnieCore;
import forestry.api.core.Tabs;
import binnie.core.machines.IMachineType;
import binnie.core.AbstractMod;
import binnie.core.machines.MachineGroup;
import binnie.extrabees.machines.ExtraBeeMachines;
import binnie.extrabees.ExtraBees;
import net.minecraft.block.Block;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extrabees.alveary", containerID = "extrabees", name = "Alveary", unlocalizedDescription = "extrabees.module.alveary")
public class ModuleAlveary extends BlankModule
{
    public static Block blockAlveary;
    
    public ModuleAlveary() {
        super("extrabees", "extrabees.core");
    }
    
    public void preInit() {
        final MachineGroup machineGroup = new MachineGroup(ExtraBees.instance, "alveary", "alveary", ExtraBeeMachines.values());
        machineGroup.setCreativeTab(Tabs.tabApiculture);
        BinnieCore.getBinnieProxy().registerTileEntity(TileExtraBeeAlveary.class, new ResourceLocation("extrabees:tile.alveary"));
        ModuleAlveary.blockAlveary = machineGroup.getBlock();
    }
    
    public void registerRecipes() {
        final RecipeUtil recipeUtil = new RecipeUtil("extrabees");
        final ItemStack alveary = Mods.Forestry.stack("alveary.plain");
        final Item thermionicTubes = Mods.Forestry.item("thermionic_tubes");
        final Item chipsets = Mods.Forestry.item("chipsets");
        recipeUtil.addRecipe("alveary_mutator", ExtraBeeMachines.MUTATOR.get(1), "g g", " a ", "t t", 'g', Items.field_151043_k, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 5));
        recipeUtil.addRecipe("alveary_frame", ExtraBeeMachines.FRAME.get(1), "iii", "tat", " t ", 'i', Items.field_151042_j, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 4));
        recipeUtil.addRecipe("alveary_rain_shield", ExtraBeeMachines.RAIN_SHIELD.get(1), " b ", "bab", "t t", 'b', Items.field_151118_aC, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 4));
        recipeUtil.addRecipe("alveary_lighting", ExtraBeeMachines.LIGHTING.get(1), "iii", "iai", " t ", 'i', Items.field_151114_aO, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 4));
        recipeUtil.addRecipe("alveary_stimulator", ExtraBeeMachines.STIMULATOR.get(1), "kik", "iai", " t ", 'i', Items.field_151074_bl, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 4), 'k', new ItemStack(chipsets, 1, 2));
        recipeUtil.addRecipe("alveary_hatchery", ExtraBeeMachines.HATCHERY.get(1), "i i", " a ", "iti", 'i', Blocks.field_150410_aZ, 'a', alveary, 't', new ItemStack(thermionicTubes, 1, 5));
        recipeUtil.addRecipe("alveary_transmission", ExtraBeeMachines.TRANSMISSION.get(1), " t ", "tat", " t ", 'a', alveary, 't', "gearTin");
        final ICircuitLayout stimulatorLayout = (ICircuitLayout)new BinnieCircuitLayout("Stimulator", (ICircuitSocketType)BinnieCircuitSocketType.STIMULATOR);
        for (final AlvearySimulatorCircuitType type : AlvearySimulatorCircuitType.values()) {
            type.createCircuit(stimulatorLayout);
        }
    }
}
