// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.item.EnumDyeColor;

public class BlockPavementSlab extends BlockLivingSlab
{
    final int index;
    
    public BlockPavementSlab(final boolean full, final EnumDyeColor color, final int index) {
        super(full, ModFluffBlocks.pavement.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PAVEMENT_COLOR, (Comparable)color));
        this.index = index;
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.pavementFullSlabs[this.index];
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.pavementSlabs[this.index];
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.pavement;
    }
}
