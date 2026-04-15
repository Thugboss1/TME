// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.energy.blocks.BlockTypeEngine;
import forestry.energy.blocks.BlockEngine;
import forestry.core.blocks.BlockBase;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryIC2 extends BlockRegistry
{
    public final BlockBase electricalEngine;
    public final BlockEngine generator;
    
    public BlockRegistryIC2() {
        this.registerBlock(this.electricalEngine = new BlockEngine(BlockTypeEngine.ELECTRICAL), new ItemBlockForestry<Object>(this.electricalEngine), "engine_electrical");
        this.registerBlock(this.generator = new BlockEngine(BlockTypeEngine.GENERATOR), new ItemBlockForestry<Object>(this.generator), "engine_generator");
    }
}
