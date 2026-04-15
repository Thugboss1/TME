// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.world.World;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;

public class BlockBOPMushroom extends BlockBOPDecoration
{
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPMushroom.VARIANT });
    }
    
    @Override
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPMushroom.VARIANT };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        return ((MushroomType)state.func_177229_b((IProperty)BlockBOPMushroom.VARIANT)).func_176610_l();
    }
    
    public BlockBOPMushroom() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPMushroom.VARIANT, (Comparable)MushroomType.TOADSTOOL));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPMushroom.VARIANT, (Comparable)MushroomType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((MushroomType)state.func_177229_b((IProperty)BlockBOPMushroom.VARIANT)).ordinal();
    }
    
    public int func_149750_m(final IBlockState state) {
        switch ((MushroomType)state.func_177229_b((IProperty)BlockBOPMushroom.VARIANT)) {
            case GLOWSHROOM: {
                return 6;
            }
            default: {
                return super.func_149750_m(state);
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        final MushroomType plant = (MushroomType)state.func_177229_b((IProperty)BlockBOPMushroom.VARIANT);
        switch (plant) {
            case GLOWSHROOM:
            case SHADOW_SHROOM: {
                return new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
            }
            case TOADSTOOL:
            case FLAT_MUSHROOM: {
                return new AxisAlignedBB(0.20000001788, 0.0, 0.20000001788, 0.79999998211, 0.6000000238418579, 0.79999998211);
            }
            default: {
                return new AxisAlignedBB(0.30000001192092896, 0.0, 0.30000001192092896, 0.699999988079071, 0.4000000059604645, 0.699999988079071);
            }
        }
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        switch ((MushroomType)state.func_177229_b((IProperty)BlockBOPMushroom.VARIANT)) {
            case TOADSTOOL: {
                return BlockQueries.fertileOrNetherrack.matches(world, pos.func_177977_b());
            }
            case GLOWSHROOM: {
                return BlockQueries.sustainsCave.matches(world, pos.func_177977_b()) || BlockQueries.sustainsNether.matches(world, pos.func_177977_b()) || world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150348_b;
            }
            case SHADOW_SHROOM: {
                return BlockQueries.endish.matches(world, pos.func_177977_b());
            }
            default: {
                return BlockQueries.fertileOrNetherrack.matches(world, pos.func_177977_b());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.NONE;
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)MushroomType.class);
    }
    
    public enum MushroomType implements IStringSerializable
    {
        TOADSTOOL, 
        PORTOBELLO, 
        BLUE_MILK_CAP, 
        GLOWSHROOM, 
        FLAT_MUSHROOM, 
        SHADOW_SHROOM;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
