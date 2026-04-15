// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryEnergy extends BlockRegistry
{
    public final BlockEngine peatEngine;
    public final BlockEngine biogasEngine;
    public final BlockEngine clockworkEngine;
    
    public BlockRegistryEnergy() {
        this.registerBlock(this.peatEngine = new BlockEngine(BlockTypeEngine.PEAT), new ItemBlockForestry<Object>(this.peatEngine), "engine_peat");
        this.registerBlock(this.biogasEngine = new BlockEngine(BlockTypeEngine.BIOGAS), new ItemBlockForestry<Object>(this.biogasEngine), "engine_biogas");
        this.registerBlock(this.clockworkEngine = new BlockEngine(BlockTypeEngine.CLOCKWORK), new ItemBlockForestry<Object>(this.clockworkEngine), "engine_clockwork");
    }
}
