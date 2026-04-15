// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import binnie.extratrees.api.CarpentryManager;
import binnie.extratrees.carpentry.CarpentryInterface;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.ItemBlock;
import binnie.design.blocks.BlockDesign;
import binnie.design.items.ItemDesign;
import binnie.extratrees.ExtraTrees;
import binnie.extratrees.blocks.BlockCarpentryPanel;
import binnie.design.DesignHelper;
import binnie.design.blocks.DesignBlock;
import binnie.design.api.IDesignSystem;
import binnie.extratrees.blocks.BlockStainedDesign;
import binnie.extratrees.blocks.BlockCarpentry;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.carpentry", containerID = "extratrees", name = "Carpentry", unlocalizedDescription = "extratrees.module.carpentry")
public class ModuleCarpentry extends BlankModule
{
    public static BlockCarpentry blockCarpentry;
    public static BlockCarpentry blockPanel;
    public static BlockStainedDesign blockStained;
    
    public ModuleCarpentry() {
        super("extratrees", "extratrees.machines");
    }
    
    public static DesignBlock getCarpentryPanel(final IDesignSystem system, final int meta) {
        final DesignBlock block = DesignHelper.getDesignBlock(system, meta);
        block.setPanel();
        return block;
    }
    
    public void registerItemsAndBlocks() {
        ModuleCarpentry.blockCarpentry = new BlockCarpentry("carpentry");
        ModuleCarpentry.blockPanel = new BlockCarpentryPanel();
        ModuleCarpentry.blockStained = new BlockStainedDesign();
        ExtraTrees.proxy.registerBlock(ModuleCarpentry.blockCarpentry, new ItemDesign(ModuleCarpentry.blockCarpentry));
        ExtraTrees.proxy.registerBlock(ModuleCarpentry.blockPanel, new ItemDesign(ModuleCarpentry.blockPanel));
        ExtraTrees.proxy.registerBlock(ModuleCarpentry.blockStained, new ItemDesign(ModuleCarpentry.blockStained));
        MinecraftForge.EVENT_BUS.register((Object)ModuleCarpentry.blockCarpentry);
    }
    
    static {
        CarpentryManager.carpentryInterface = new CarpentryInterface();
    }
}
