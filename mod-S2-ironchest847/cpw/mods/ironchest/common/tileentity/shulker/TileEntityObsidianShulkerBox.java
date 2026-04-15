// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.tileentity.shulker;

import net.minecraft.util.datafix.IDataWalker;
import net.minecraft.util.datafix.walkers.ItemStackDataLists;
import net.minecraft.util.datafix.FixTypes;
import net.minecraft.util.datafix.DataFixer;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import javax.annotation.Nullable;
import net.minecraft.item.EnumDyeColor;

public class TileEntityObsidianShulkerBox extends TileEntityIronShulkerBox
{
    public TileEntityObsidianShulkerBox() {
        this(null);
    }
    
    public TileEntityObsidianShulkerBox(@Nullable final EnumDyeColor colorIn) {
        super(colorIn, IronShulkerBoxType.OBSIDIAN);
    }
    
    public static void registerFixesShulkerBox(final DataFixer fixer) {
        fixer.func_188258_a(FixTypes.BLOCK_ENTITY, (IDataWalker)new ItemStackDataLists((Class)TileEntityObsidianShulkerBox.class, new String[] { "Items" }));
    }
}
