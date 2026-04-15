// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.decor.slabs.living;

import vazkii.botania.common.block.ModFluffBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LivingWoodVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.block.decor.slabs.BlockLivingSlab;

public class BlockLivingwoodPlankSlab extends BlockLivingSlab
{
    public BlockLivingwoodPlankSlab(final boolean full) {
        super(full, ModBlocks.livingwood.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.PLANKS));
        this.func_149711_c(2.0f);
    }
    
    @Override
    public BlockSlab getFullBlock() {
        return (BlockSlab)ModFluffBlocks.livingwoodPlankSlabFull;
    }
    
    @Override
    public BlockSlab getSingleBlock() {
        return (BlockSlab)ModFluffBlocks.livingwoodPlankSlab;
    }
}
