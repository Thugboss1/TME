// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.pam;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.init.Blocks;
import cofh.thermalexpansion.plugins.PluginTEBase;

public class PluginRedbudTree extends PluginTEBase
{
    public static final String MOD_ID = "redbudtree";
    public static final String MOD_NAME = "Pam's Redbud Tree";
    
    public PluginRedbudTree() {
        super("redbudtree", "Pam's Redbud Tree");
    }
    
    @Override
    public void preInitDelegate() {
    }
    
    @Override
    public void initializeDelegate() {
        final ItemStack sapling = this.getItemStack("redbudtree_sapling");
        final Block blockLeaves = this.getBlock("redbudtree_leaves");
        InsolatorManager.addDefaultTreeRecipe(sapling, ItemHelper.cloneStack(Blocks.field_150364_r, 6), sapling);
        this.addLeafMapping(Blocks.field_150364_r, 0, blockLeaves, 0);
    }
}
