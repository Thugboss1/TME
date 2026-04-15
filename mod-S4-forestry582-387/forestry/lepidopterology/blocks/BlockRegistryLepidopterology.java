// 
// Decompiled by Procyon v0.6.0
// 

package forestry.lepidopterology.blocks;

import forestry.lepidopterology.genetics.alleles.ButterflyAlleles;
import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryLepidopterology extends BlockRegistry
{
    public final BlockLepidopterology butterflyChest;
    public final BlockCocoon cocoon;
    public final BlockSolidCocoon solidCocoon;
    
    public BlockRegistryLepidopterology() {
        this.registerBlock(this.butterflyChest = new BlockLepidopterology(BlockTypeLepidopterologyTesr.LEPICHEST), new ItemBlockForestry<Object>(this.butterflyChest), "butterfly_chest");
        ButterflyAlleles.registerCocoonAlleles();
        this.registerBlock(this.cocoon = new BlockCocoon(), new ItemBlockForestry<Object>(this.cocoon), "cocoon");
        this.registerBlock(this.solidCocoon = new BlockSolidCocoon(), new ItemBlockForestry<Object>(this.solidCocoon), "cocoon.solid");
    }
}
