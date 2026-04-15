// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.block;

import java.util.Locale;
import slimeknights.mantle.block.EnumBlock;
import net.minecraft.util.IStringSerializable;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import slimeknights.tconstruct.smeltery.tileentity.TileSmelteryComponent;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.ITileEntityProvider;
import slimeknights.mantle.block.EnumBlockSlab;

public class BlockSearedSlab extends EnumBlockSlab<SearedType> implements ITileEntityProvider
{
    public static final PropertyEnum<SearedType> TYPE;
    
    public BlockSearedSlab() {
        super(Material.field_151576_e, (PropertyEnum)BlockSearedSlab.TYPE, (Class)SearedType.class);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabSmeltery);
        this.func_149711_c(3.0f);
        this.func_149752_b(20.0f);
        this.func_149672_a(SoundType.field_185852_e);
        this.field_149758_A = true;
    }
    
    public IBlockState getFullBlock(final IBlockState state) {
        if (TinkerSmeltery.searedBlock == null) {
            return null;
        }
        return TinkerSmeltery.searedBlock.func_176223_P().func_177226_a((IProperty)BlockSeared.TYPE, (Comparable)((SearedType)state.func_177229_b((IProperty)BlockSearedSlab.TYPE)).asSearedBlock());
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileSmelteryComponent();
    }
    
    public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        TinkerSmeltery.searedBlock.func_180663_b(worldIn, pos, state);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        TinkerSmeltery.searedBlock.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    @Deprecated
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        return TinkerSmeltery.searedBlock.func_189539_a(state, worldIn, pos, id, param);
    }
    
    static {
        TYPE = PropertyEnum.func_177709_a("type", (Class)SearedType.class);
    }
    
    public enum SearedType implements IStringSerializable, EnumBlock.IEnumMeta
    {
        STONE, 
        COBBLE, 
        PAVER, 
        BRICK, 
        BRICK_CRACKED, 
        BRICK_FANCY, 
        BRICK_SQUARE, 
        ROAD;
        
        public final int meta;
        
        private SearedType() {
            this.meta = this.ordinal();
        }
        
        public String func_176610_l() {
            return this.toString().toLowerCase(Locale.US);
        }
        
        public BlockSeared.SearedType asSearedBlock() {
            switch (this) {
                case STONE: {
                    return BlockSeared.SearedType.STONE;
                }
                case COBBLE: {
                    return BlockSeared.SearedType.COBBLE;
                }
                case PAVER: {
                    return BlockSeared.SearedType.PAVER;
                }
                case BRICK: {
                    return BlockSeared.SearedType.BRICK;
                }
                case BRICK_CRACKED: {
                    return BlockSeared.SearedType.BRICK_CRACKED;
                }
                case BRICK_FANCY: {
                    return BlockSeared.SearedType.BRICK_FANCY;
                }
                case BRICK_SQUARE: {
                    return BlockSeared.SearedType.BRICK_SQUARE;
                }
                case ROAD: {
                    return BlockSeared.SearedType.ROAD;
                }
                default: {
                    throw new IllegalArgumentException("Unknown enum value? Impossibru!");
                }
            }
        }
        
        public int getMeta() {
            return this.meta;
        }
    }
}
