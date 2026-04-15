// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.shared.block;

import net.minecraft.block.properties.IProperty;
import slimeknights.tconstruct.shared.TinkerCommons;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import slimeknights.mantle.block.EnumBlockSlab;

public class BlockDecoGroundSlab extends EnumBlockSlab<BlockDecoGround.DecoGroundType>
{
    public static final PropertyEnum<BlockDecoGround.DecoGroundType> TYPE;
    
    public BlockDecoGroundSlab() {
        super(Material.field_151578_c, (PropertyEnum)BlockDecoGroundSlab.TYPE, (Class)BlockDecoGround.DecoGroundType.class);
        this.func_149711_c(2.0f);
        this.func_149672_a(SoundType.field_185849_b);
        this.setHarvestLevel("shovel", -1);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabGeneral);
    }
    
    public IBlockState getFullBlock(final IBlockState state) {
        return TinkerCommons.blockDecoGround.func_176223_P().func_177226_a((IProperty)BlockDecoGround.TYPE, state.func_177229_b((IProperty)BlockDecoGroundSlab.TYPE));
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)BlockDecoGround.DecoGroundType.class);
    }
}
