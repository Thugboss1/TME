// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.blocks;

import net.minecraft.item.ItemBlock;
import forestry.core.items.ItemBlockForestry;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryDatabase extends BlockRegistry
{
    public final BlockDatabase database;
    
    public BlockRegistryDatabase() {
        this.registerBlock(this.database = new BlockDatabase(BlockTypeDatabase.DATABASE), new ItemBlockForestry<Object>(this.database), "database");
    }
}
