// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.blocks;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import knightminer.ceramics.Ceramics;
import net.minecraft.block.material.Material;

public class BlockClaySlab extends BlockEnumSlabBase<BlockClayHard.ClayTypeHard>
{
    public BlockClaySlab() {
        super(Material.field_151576_e, BlockClayHard.TYPE);
        this.func_149647_a((CreativeTabs)Ceramics.tab);
        this.setHarvestLevel("pickaxe", 0);
        this.func_149711_c(1.25f);
        this.func_149752_b(30.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @Override
    public IBlockState getFullBlock(final IBlockState state) {
        return Ceramics.clayHard.func_176223_P().func_177226_a((IProperty)BlockClayHard.TYPE, state.func_177229_b((IProperty)BlockClayHard.TYPE));
    }
}
