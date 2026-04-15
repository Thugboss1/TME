// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.pam;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.device.TapperManager;
import net.minecraftforge.fluids.FluidStack;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginSpookyTree extends PluginTEBase
{
    public static final String MOD_ID = "spookytree";
    public static final String MOD_NAME = "Pam's Spooky Tree";
    
    public PluginSpookyTree() {
        super("spookytree", "Pam's Spooky Tree");
    }
    
    @Override
    public void preInitDelegate() {
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack sapling = this.getItemStack("spookytree_sapling");
        final ItemStack log = this.getItemStack("spookytree_log");
        final ItemStack planks = this.getItemStack("spookytree_planks");
        final ItemStack button = this.getItemStack("spookytree_button");
        final ItemStack fence = this.getItemStack("spookytree_fence");
        final ItemStack fencegate = this.getItemStack("spookytree_fencegate");
        final ItemStack pressureplate = this.getItemStack("spookytree_pressureplate");
        final ItemStack stairs = this.getItemStack("spookytree_stairs");
        final ItemStack trapdoor = this.getItemStack("spookytree_trapdoor");
        final Block blockLog = this.getBlock("spookytree_log");
        final Block blockLeaves = this.getBlock("spookytree_leaves");
        SawmillManager.addButtonRecipe(button, planks);
        SawmillManager.addFenceRecipe(fence, planks);
        SawmillManager.addFenceGateRecipe(fencegate, planks);
        SawmillManager.addPressurePlateRecipe(pressureplate, planks);
        SawmillManager.addStairsRecipe(stairs, planks);
        SawmillManager.addTrapdoorRecipe(trapdoor, planks);
        InsolatorManager.addDefaultTreeRecipe(sapling, ItemHelper.cloneStack(log, 6), sapling);
        TapperManager.addStandardMapping(log, new FluidStack(TFFluids.fluidResin, 50));
        this.addLeafMapping(blockLog, 0, blockLeaves, 0);
    }
}
