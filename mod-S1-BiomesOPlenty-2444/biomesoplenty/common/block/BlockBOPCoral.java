// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;

public class BlockBOPCoral extends BlockBOPDecoration
{
    public static PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockLiquid.field_176367_b, (IProperty)BlockBOPCoral.VARIANT });
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPCoral.VARIANT };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockLiquid.field_176367_b };
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        final CoralType type = (CoralType)state.func_177229_b((IProperty)BlockBOPCoral.VARIANT);
        switch (type) {
            case ALGAE: {
                return type.func_176610_l();
            }
            default: {
                return type.func_176610_l() + "_coral";
            }
        }
    }
    
    public BlockBOPCoral() {
        super(Material.field_151586_h);
        this.func_149711_c(0.6f);
        this.func_149672_a(SoundType.field_185855_h);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)15).func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)CoralType.PINK));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)CoralType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((CoralType)state.func_177229_b((IProperty)BlockBOPCoral.VARIANT)).ordinal();
    }
    
    public int func_149750_m(final IBlockState state) {
        switch ((CoralType)state.func_177229_b((IProperty)BlockBOPCoral.VARIANT)) {
            case GLOWING: {
                return 10;
            }
            default: {
                return super.func_149750_m(state);
            }
        }
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        return BlockQueries.fertileSeaBed.matches(world, pos.func_177977_b()) && BlockQueries.underwater.matches(world, pos.func_177984_a());
    }
    
    static {
        BlockBOPCoral.VARIANT = PropertyEnum.func_177709_a("variant", (Class)CoralType.class);
    }
    
    public enum CoralType implements IStringSerializable
    {
        PINK, 
        ORANGE, 
        BLUE, 
        GLOWING, 
        ALGAE;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
