// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import java.util.Random;
import net.minecraft.entity.Entity;
import vazkii.botania.common.block.tile.TileLightRelay;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nonnull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LuminizerVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandable;

public class BlockLightRelay extends BlockMod implements IWandable, ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    protected BlockLightRelay() {
        super(Material.field_151592_s, "lightRelay");
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BotaniaStateProps.LUMINIZER_VARIANT, (Comparable)LuminizerVariant.DEFAULT).func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockLightRelay.AABB;
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BotaniaStateProps.LUMINIZER_VARIANT, (IProperty)BotaniaStateProps.POWERED });
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = ((LuminizerVariant)state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT)).ordinal();
        if (state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) {
            meta |= 0x8;
        }
        else {
            meta &= 0xFFFFFFF7;
        }
        return meta;
    }
    
    @Nonnull
    public IBlockState func_176203_a(int meta) {
        final boolean powered = (meta & 0x8) != 0x0;
        meta &= 0xFFFFFFF7;
        return this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)powered).func_177226_a((IProperty)BotaniaStateProps.LUMINIZER_VARIANT, (Comparable)LuminizerVariant.class.getEnumConstants()[meta]);
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (int i = 0; i < 4; ++i) {
            list.add((Object)new ItemStack((Block)this, 1, i));
        }
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((LuminizerVariant)state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT)).ordinal();
    }
    
    public boolean func_176205_b(final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        ((TileLightRelay)world.func_175625_s(pos)).mountEntity((Entity)player);
        return true;
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, @Nonnull final IBlockAccess world, @Nonnull final BlockPos pos) {
        return BlockLightRelay.field_185506_k;
    }
    
    public int func_149738_a(final World world) {
        return 2;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!worldIn.field_72995_K && state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.TOGGLE) {
            if ((boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED) && !worldIn.func_175640_z(pos)) {
                worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false));
            }
            else if (!(boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED) && worldIn.func_175640_z(pos)) {
                worldIn.func_175656_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true));
            }
        }
    }
    
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        world.func_180501_a(pos, state.func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)false), 3);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.DETECTOR;
    }
    
    public int func_180656_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing s) {
        return (state.func_177229_b((IProperty)BotaniaStateProps.LUMINIZER_VARIANT) == LuminizerVariant.DETECTOR && (boolean)state.func_177229_b((IProperty)BotaniaStateProps.POWERED)) ? 15 : 0;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileLightRelay();
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.luminizerTransport;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        int i = 0;
        for (final LuminizerVariant v : LuminizerVariant.values()) {
            ModelHandler.registerBlockToState(this, i++, this.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LUMINIZER_VARIANT, (Comparable)v));
        }
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    static {
        AABB = new AxisAlignedBB(0.3125, 0.3125, 0.3125, 0.6875, 0.6875, 0.6875);
    }
}
