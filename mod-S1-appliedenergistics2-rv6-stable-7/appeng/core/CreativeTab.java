// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import java.util.Optional;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import appeng.api.definitions.IMaterials;
import appeng.api.definitions.IItems;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IDefinitions;
import appeng.api.definitions.IItemDefinition;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class CreativeTab extends CreativeTabs
{
    public static CreativeTab instance;
    
    public CreativeTab() {
        super("appliedenergistics2");
    }
    
    static void init() {
        CreativeTab.instance = new CreativeTab();
    }
    
    public ItemStack func_78016_d() {
        return this.func_151244_d();
    }
    
    public ItemStack func_151244_d() {
        final IDefinitions definitions = AEApi.instance().definitions();
        final IBlocks blocks = definitions.blocks();
        final IItems items = definitions.items();
        final IMaterials materials = definitions.materials();
        return this.findFirst(blocks.controller(), blocks.chest(), blocks.cellWorkbench(), blocks.fluixBlock(), items.cell1k(), items.networkTool(), materials.fluixCrystal(), materials.certusQuartzCrystal(), materials.skyDust());
    }
    
    private ItemStack findFirst(final IItemDefinition... choices) {
        for (final IItemDefinition definition : choices) {
            final Optional<ItemStack> maybeIs = definition.maybeStack(1);
            if (maybeIs.isPresent()) {
                return maybeIs.get();
            }
        }
        return new ItemStack((Block)Blocks.field_150486_ae);
    }
    
    static {
        CreativeTab.instance = null;
    }
}
