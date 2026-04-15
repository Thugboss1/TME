// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import biomesoplenty.api.block.BOPBlocks;
import java.util.Locale;
import net.minecraft.util.IStringSerializable;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import biomesoplenty.common.util.block.BlockStateUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.BlockSlab;

public class BlockBOPHalfOtherSlab extends BlockSlab implements IBOPBlock
{
    public static final PropertyEnum VARIANT;
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPHalfOtherSlab.field_176554_a, (IProperty)BlockBOPHalfOtherSlab.VARIANT });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return null;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { (IProperty)BlockBOPHalfOtherSlab.VARIANT };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return null;
    }
    
    public String getStateName(final IBlockState state) {
        return ((SlabType)state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.VARIANT)).func_176610_l() + "_slab";
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return null;
    }
    
    public IBlockState getFullBlockVariantState(final SlabType type) {
        return type.fullBlockState();
    }
    
    public ItemStack getFullBlockVariantItem(final SlabType type) {
        return this.getFullBlockVariantItem(type, 1);
    }
    
    public ItemStack getFullBlockVariantItem(final SlabType type, final int howMany) {
        final IBlockState state = type.fullBlockState();
        return new ItemStack(state.func_177230_c(), howMany, state.func_177230_c().func_180651_a(state));
    }
    
    public ItemStack getVariantItem(final SlabType type) {
        return this.getVariantItem(type, 1);
    }
    
    public ItemStack getVariantItem(final SlabType type, final int howMany) {
        final IBlockState state = this.func_176223_P().func_177226_a((IProperty)BlockBOPHalfOtherSlab.VARIANT, (Comparable)type);
        return new ItemStack((Block)this, howMany, this.func_180651_a(state));
    }
    
    public BlockBOPHalfOtherSlab() {
        super(Material.field_151576_e);
        this.field_149783_u = true;
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149711_c(2.0f).func_149752_b(7.0f);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPHalfOtherSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public String getHarvestTool(final IBlockState state) {
        final IBlockState fullBlockState = ((SlabType)state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.VARIANT)).fullBlockState();
        return fullBlockState.func_177230_c().getHarvestTool(fullBlockState);
    }
    
    public int getHarvestLevel(final IBlockState state) {
        final IBlockState fullBlockState = ((SlabType)state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.VARIANT)).fullBlockState();
        return fullBlockState.func_177230_c().getHarvestLevel(fullBlockState);
    }
    
    public String func_150002_b(final int meta) {
        return "tile." + this.getStateName(this.func_176203_a(meta));
    }
    
    public IProperty func_176551_l() {
        return (IProperty)BlockBOPHalfOtherSlab.VARIANT;
    }
    
    public Comparable<?> func_185674_a(final ItemStack stack) {
        return SlabType.values()[stack.func_77960_j() & 0x7];
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockBOPHalfOtherSlab.VARIANT, (Comparable)SlabType.values()[meta & 0x7]).func_177226_a((IProperty)BlockBOPHalfOtherSlab.field_176554_a, (Comparable)(((meta & 0x8) == 0x0) ? BlockSlab.EnumBlockHalf.BOTTOM : BlockSlab.EnumBlockHalf.TOP));
    }
    
    public int func_176201_c(final IBlockState state) {
        final SlabType type = (SlabType)state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.VARIANT);
        return ((state.func_177229_b((IProperty)BlockBOPHalfOtherSlab.field_176554_a) == BlockSlab.EnumBlockHalf.TOP) ? 8 : 0) + type.ordinal();
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state.func_177226_a((IProperty)BlockBOPHalfOtherSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM));
    }
    
    public boolean func_176552_j() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets((Block)this);
        for (final IBlockState state : presets) {
            list.add((Object)new ItemStack((Block)this, 1, this.func_176201_c(state)));
        }
    }
    
    static {
        VARIANT = PropertyEnum.func_177709_a("variant", (Class)SlabType.class);
    }
    
    public enum SlabType implements IStringSerializable
    {
        MUD_BRICK, 
        WHITE_SANDSTONE;
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ENGLISH);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
        
        public IBlockState fullBlockState() {
            IBlockState state = null;
            switch (this) {
                case MUD_BRICK: {
                    state = BOPBlocks.mud_brick_block.func_176223_P();
                    break;
                }
                case WHITE_SANDSTONE: {
                    state = BOPBlocks.white_sandstone.func_176223_P().func_177226_a((IProperty)BlockBOPWhiteSandstone.VARIANT, (Comparable)BlockBOPWhiteSandstone.StoneType.SMOOTH);
                    break;
                }
                default: {
                    throw new RuntimeException("No full block state defined for SlabType " + this.name());
                }
            }
            return state;
        }
    }
}
