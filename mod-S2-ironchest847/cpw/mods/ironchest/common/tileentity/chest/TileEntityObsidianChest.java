// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.tileentity.chest;

import net.minecraft.util.datafix.IDataWalker;
import net.minecraft.util.datafix.walkers.ItemStackDataLists;
import net.minecraft.util.datafix.FixTypes;
import net.minecraft.util.datafix.DataFixer;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;

public class TileEntityObsidianChest extends TileEntityIronChest
{
    public TileEntityObsidianChest() {
        super(IronChestType.OBSIDIAN);
    }
    
    public static void registerFixesChest(final DataFixer fixer) {
        fixer.func_188258_a(FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)TileEntityObsidianChest.class, new String[] { "Items" }));
    }
}
