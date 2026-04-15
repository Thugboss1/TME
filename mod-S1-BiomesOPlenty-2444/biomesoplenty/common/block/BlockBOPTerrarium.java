// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.Block;

public class BlockBOPTerrarium extends Block implements IBOPBlock
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPTerrarium.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPTerrarium.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        final TerrariumType type = (TerrariumType)state.func_177229_b((IProperty)BlockBOPTerrarium.VARIANT);
        switch (type) {
        }
        return "terrarium_" + type.func_176610_l();
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public BlockBOPTerrarium() {
        super(Material.field_151592_s);
        this.func_149711_c(1.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPTerrarium.VARIANT, (Comparable)TerrariumType.FERN));
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBOPTerrarium.BOUNDING_BOX;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockBOPTerrarium.BOUNDING_BOX;
    }
    
    public int func_149750_m(final IBlockState state) {
        switch ((TerrariumType)state.func_177229_b((IProperty)BlockBOPTerrarium.VARIANT)) {
            case GLOWSHROOM: {
                return 5;
            }
            case MYSTIC: {
                return 8;
            }
            case NETHER: {
                return 8;
            }
            default: {
                return 0;
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPTerrarium.VARIANT, (Comparable)TerrariumType.values()[meta]);
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((TerrariumType)state.func_177229_b((IProperty)BlockBOPTerrarium.VARIANT)).ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176196_c(final World worldIn, final BlockPos pos) {
        return worldIn.func_180495_p(pos).func_177230_c().func_176200_f((IBlockAccess)worldIn, pos) && worldIn.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)worldIn, pos, EnumFacing.UP);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.75, 0.75);
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)TerrariumType.class);
    }
    
    public enum TerrariumType implements IStringSerializable
    {
        FERN, 
        MUSHROOM, 
        CACTUS, 
        FLAX, 
        FLOWER, 
        KORU, 
        BAMBOO, 
        BEACH, 
        GLOWSHROOM, 
        DEAD, 
        MYSTIC, 
        OMINOUS, 
        WASTELAND, 
        ORIGIN, 
        NETHER, 
        ENDER;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
    }
}
