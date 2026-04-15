// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.corporea;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.item.Item;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraft.block.state.BlockFaceShape;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.common.block.tile.corporea.TileCorporeaBase;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import vazkii.botania.common.block.tile.corporea.TileCorporeaCrystalCube;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraftforge.common.property.Properties;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.wand.IWandable;
import vazkii.botania.api.lexicon.ILexiconable;

public class BlockCorporeaCrystalCube extends BlockCorporeaBase implements ILexiconable, IWandable
{
    private static final AxisAlignedBB AABB;
    
    public BlockCorporeaCrystalCube() {
        super(Material.field_151573_f, "corporeaCrystalCube");
        this.func_149711_c(5.5f);
        this.func_149672_a(SoundType.field_185852_e);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)Properties.StaticProperty, (Comparable)true));
    }
    
    @Nonnull
    public BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)Properties.StaticProperty }, new IUnlistedProperty[] { Properties.AnimationProperty });
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    @Nonnull
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    @Nonnull
    public IBlockState func_176221_a(@Nonnull final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177226_a((IProperty)Properties.StaticProperty, (Comparable)true);
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer player) {
        if (!world.field_72995_K) {
            final TileCorporeaCrystalCube cube = (TileCorporeaCrystalCube)world.func_175625_s(pos);
            cube.doRequest(player.func_70093_af());
        }
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockCorporeaCrystalCube.AABB;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing s, final float xs, final float ys, final float zs) {
        final ItemStack stack = player.func_184586_b(hand);
        if (stack.func_190926_b()) {
            return false;
        }
        if (stack.func_77973_b() == ModItems.twigWand && player.func_70093_af()) {
            return false;
        }
        final TileCorporeaCrystalCube cube = (TileCorporeaCrystalCube)world.func_175625_s(pos);
        if (cube.locked) {
            if (!world.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("botaniamisc.crystalCubeLocked", new Object[0]), false);
            }
        }
        else {
            cube.setRequestTarget(stack);
        }
        return true;
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        if (player == null || player.func_70093_af()) {
            final TileCorporeaCrystalCube cube = (TileCorporeaCrystalCube)world.func_175625_s(pos);
            cube.locked = !cube.locked;
            if (!world.field_72995_K) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(cube);
            }
            return true;
        }
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public TileCorporeaBase createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileCorporeaCrystalCube();
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.corporeaCrystalCube;
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileCorporeaCrystalCube)world.func_175625_s(pos)).getComparatorValue();
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerInventoryVariant(this);
        ForgeHooksClient.registerTESRItemStack(Item.func_150898_a((Block)this), 0, (Class)TileCorporeaCrystalCube.class);
    }
    
    static {
        AABB = new AxisAlignedBB(0.1875, 0.0, 0.1875, 0.8125, 1.0, 0.8125);
    }
}
