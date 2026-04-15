// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.client.core.handler.ModelHandler;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockFaceShape;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import vazkii.botania.common.block.tile.TileAnimatedTorch;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.wand.IWandHUD;
import vazkii.botania.api.item.IHourglassTrigger;
import vazkii.botania.api.mana.IManaTrigger;
import vazkii.botania.api.wand.IWandable;

public class BlockAnimatedTorch extends BlockMod implements IWandable, IManaTrigger, IHourglassTrigger, IWandHUD, ILexiconable
{
    private static final AxisAlignedBB AABB;
    
    public BlockAnimatedTorch() {
        super(Material.field_151594_q, "animatedTorch");
        this.func_149715_a(0.5f);
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (hand == EnumHand.MAIN_HAND && playerIn.func_70093_af() && playerIn.func_184586_b(hand).func_190926_b()) {
            ((TileAnimatedTorch)worldIn.func_175625_s(pos)).handRotate();
            return true;
        }
        return false;
    }
    
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
        ((TileAnimatedTorch)world.func_175625_s(pos)).onPlace(entity);
    }
    
    @Override
    public void onBurstCollision(final IManaBurst burst, final World world, final BlockPos pos) {
        if (!burst.isFake()) {
            ((TileAnimatedTorch)world.func_175625_s(pos)).toggle();
        }
    }
    
    @Override
    public void onTriggeredByHourglass(final World world, final BlockPos pos, final TileEntity hourglass) {
        ((TileAnimatedTorch)world.func_175625_s(pos)).toggle();
    }
    
    @Override
    public boolean onUsedByWand(final EntityPlayer player, final ItemStack stack, final World world, final BlockPos pos, final EnumFacing side) {
        ((TileAnimatedTorch)world.func_175625_s(pos)).onWanded();
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res, final World world, final BlockPos pos) {
        ((TileAnimatedTorch)world.func_175625_s(pos)).renderHUD(mc, res);
    }
    
    public boolean func_149744_f(final IBlockState state) {
        return true;
    }
    
    public int func_176211_b(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return this.func_180656_a(blockState, blockAccess, pos, side);
    }
    
    public int func_180656_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        final TileAnimatedTorch tile = (TileAnimatedTorch)blockAccess.func_175625_s(pos);
        if (tile.rotating) {
            return 0;
        }
        if (TileAnimatedTorch.SIDES[tile.side] == side) {
            return 15;
        }
        return 0;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nonnull
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return BlockAnimatedTorch.AABB;
    }
    
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileAnimatedTorch();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public void func_176206_d(final World world, final BlockPos pos, final IBlockState state) {
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            world.func_175685_c(pos.func_177972_a(side), (Block)this, false);
        }
        super.func_176206_d(world, pos, state);
    }
    
    @Override
    public LexiconEntry getEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack lexicon) {
        return LexiconData.animatedTorch;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        super.registerModels();
        ModelHandler.registerCustomItemblock(this, "animatedtorch");
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.25, 1.0);
    }
}
