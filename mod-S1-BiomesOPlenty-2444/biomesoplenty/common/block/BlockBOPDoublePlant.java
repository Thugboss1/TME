// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import biomesoplenty.api.enums.BOPPlants;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraftforge.common.IShearable;

public class BlockBOPDoublePlant extends BlockBOPDoubleDecoration implements IShearable
{
    public static final PropertyEnum VARIANT;
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPDoublePlant.HALF, (IProperty)BlockBOPDoublePlant.VARIANT });
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPDoublePlant.VARIANT };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT)).func_176610_l();
    }
    
    public static ColoringType getColoringType(final DoublePlantType plant) {
        switch (plant) {
            case FLAX: {
                return ColoringType.LIKE_GRASS;
            }
            default: {
                return ColoringType.PLAIN;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                if (world != null && pos != null) {
                    switch (BlockBOPDoublePlant.getColoringType((DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT))) {
                        case LIKE_GRASS: {
                            return BiomeColorHelper.func_180286_a(world, pos);
                        }
                    }
                }
                return ColorizerFoliage.func_77468_c();
            }
        };
    }
    
    public BlockBOPDoublePlant() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)Half.LOWER).func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)DoublePlantType.FLAX));
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)Half.values()[meta >> 3 & 0x1]).func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)DoublePlantType.values()[meta & 0x7 & 0x3]);
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return ((Half)state.func_177229_b((IProperty)BlockBOPDoublePlant.HALF)).ordinal() * 8 + ((DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT)).ordinal();
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos lowerPos, final IBlockState state) {
        final DoublePlantType plant = (DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT);
        switch (plant) {
            case TALL_CATTAIL: {
                return BlockQueries.litFertileWaterside.matches(world, lowerPos.func_177977_b());
            }
            case EYEBULB: {
                return BlockQueries.hellish.matches(world, lowerPos.func_177977_b());
            }
            case SEA_OATS: {
                return BlockQueries.fertileOrSand.matches(world, lowerPos.func_177977_b());
            }
            default: {
                return BlockQueries.litFertile.matches(world, lowerPos.func_177977_b());
            }
        }
    }
    
    @Override
    public List<ItemStack> getUpperDrops(final IBlockAccess world, final BlockPos upperPos, final IBlockState upperState, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final DoublePlantType type = (DoublePlantType)upperState.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT);
        switch (type) {
            case TALL_CATTAIL: {
                ret.add(BlockBOPPlant.paging.getVariantItem(BOPPlants.CATTAIL));
                break;
            }
        }
        return ret;
    }
    
    @Override
    public List<ItemStack> getLowerDrops(final IBlockAccess world, final BlockPos lowerPos, final IBlockState lowerState, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final DoublePlantType type = (DoublePlantType)lowerState.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT);
        switch (type) {
            case FLAX:
            case SEA_OATS: {
                break;
            }
            case TALL_CATTAIL: {
                ret.add(BlockBOPPlant.paging.getVariantItem(BOPPlants.CATTAIL));
                break;
            }
            default: {
                ret.add(this.getVariantItem(type));
                break;
            }
        }
        return ret;
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public List<ItemStack> getLowerShearDrops(final ItemStack item, final IBlockAccess world, final BlockPos lowerPos, final IBlockState lowerState, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final DoublePlantType type = (DoublePlantType)lowerState.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT);
        switch (type) {
            case FLAX:
            case SEA_OATS: {
                ret.add(this.getVariantItem(type));
                break;
            }
        }
        return ret;
    }
    
    public ItemStack getVariantItem(final DoublePlantType type) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.HALF, (Comparable)Half.LOWER).func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)type);
        return new ItemStack((Block)this, 1, this.func_176201_c(state));
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        switch ((DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT)) {
            case TALL_CATTAIL: {
                return new ItemStack(BOPBlocks.plant_1, 1, BlockBOPPlant.paging.getIndex(BOPPlants.CATTAIL));
            }
            default: {
                return new ItemStack((Block)this, 1, ((DoublePlantType)state.func_177229_b((IProperty)BlockBOPDoublePlant.VARIANT)).ordinal());
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets(this);
        for (final IBlockState state : presets) {
            if (state != BOPBlocks.double_plant.func_176223_P().func_177226_a((IProperty)BlockBOPDoublePlant.VARIANT, (Comparable)DoublePlantType.TALL_CATTAIL)) {
                list.add((Object)new ItemStack((Block)this, 1, this.func_176201_c(state)));
            }
        }
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150329_H.getFlammability(world, pos, face);
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return Blocks.field_150329_H.getFlammability(world, pos, face);
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)DoublePlantType.class);
    }
    
    public enum DoublePlantType implements IStringSerializable
    {
        FLAX, 
        TALL_CATTAIL, 
        EYEBULB, 
        SEA_OATS;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
    
    public enum ColoringType
    {
        PLAIN, 
        LIKE_LEAVES, 
        LIKE_GRASS;
    }
}
