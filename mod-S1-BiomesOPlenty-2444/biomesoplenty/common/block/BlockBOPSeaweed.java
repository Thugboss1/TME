// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;

public class BlockBOPSeaweed extends BlockBOPDecoration implements IBOPBlock
{
    public static final PropertyEnum VARIANT;
    public static final PropertyEnum POSITION;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockLiquid.field_176367_b, (IProperty)BlockBOPSeaweed.POSITION, (IProperty)BlockBOPSeaweed.VARIANT });
    }
    
    @Override
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPSeaweed.VARIANT };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockLiquid.field_176367_b };
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        final SeaweedType type = (SeaweedType)state.func_177229_b((IProperty)BlockBOPSeaweed.VARIANT);
        return type.func_176610_l();
    }
    
    public BlockBOPSeaweed() {
        super(Material.field_151586_h);
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)15).func_177226_a((IProperty)BlockBOPSeaweed.POSITION, (Comparable)SeaweedPosition.SINGLE).func_177226_a((IProperty)BlockBOPSeaweed.VARIANT, (Comparable)SeaweedType.KELP));
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final boolean seaweedAbove = worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == this;
        final boolean seaweedBelow = worldIn.func_180495_p(pos.func_177977_b()).func_177230_c() == this;
        SeaweedPosition position;
        if (seaweedAbove && seaweedBelow) {
            position = SeaweedPosition.MIDDLE;
        }
        else if (seaweedAbove) {
            position = SeaweedPosition.BOTTOM;
        }
        else if (seaweedBelow) {
            position = SeaweedPosition.TOP;
        }
        else {
            position = SeaweedPosition.SINGLE;
        }
        return state.func_177226_a((IProperty)BlockBOPSeaweed.POSITION, (Comparable)position);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPSeaweed.VARIANT, (Comparable)SeaweedType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((SeaweedType)state.func_177229_b((IProperty)BlockBOPSeaweed.VARIANT)).ordinal();
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        return (BlockQueries.fertileSeaBed.matches(world, pos.func_177977_b()) || world.func_180495_p(pos.func_177977_b()) == state) && (BlockQueries.underwater.matches(world, pos.func_177984_a()) || world.func_180495_p(pos.func_177984_a()) == state);
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public void func_176206_d(final World world, final BlockPos pos, final IBlockState state) {
        world.func_175656_a(pos, Blocks.field_150355_j.func_176223_P());
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)SeaweedType.class);
        POSITION = PropertyEnum.func_177709_a("position", (Class)SeaweedPosition.class);
    }
    
    public enum SeaweedType implements IStringSerializable
    {
        KELP;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
    
    public enum SeaweedPosition implements IStringSerializable
    {
        SINGLE, 
        BOTTOM, 
        MIDDLE, 
        TOP;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
