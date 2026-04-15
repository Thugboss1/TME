// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs.living;

import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LivingRockVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.slabs.BlockLivingSlab;

public class BlockLivingrockBrickSlab extends BlockLivingSlab
{
    public BlockLivingrockBrickSlab(final boolean full) {
        super(full, ModBlocks.livingrock.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGROCK_VARIANT, (Comparable)LivingRockVariant.BRICK));
        this.func_149711_c(2.0f);
        this.func_149752_b(10.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.livingrockBrickSlabFull;
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.livingrockBrickSlab;
    }
}
