// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.grindstone;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.Block;
import net.minecraft.util.EnumBlockRenderType;
import appeng.api.implementations.tiles.ICrankable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import appeng.tile.AEBaseTile;
import appeng.core.stats.Stats;
import appeng.tile.grindstone.TileCrank;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import appeng.block.AEBaseTileBlock;

public class BlockCrank extends AEBaseTileBlock
{
    public BlockCrank() {
        super(Material.field_151575_d);
        this.func_149713_g(0);
        this.setHarvestLevel("axe", 0);
        this.setFullSize(this.setOpaque(false));
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player instanceof FakePlayer || player == null) {
            this.dropCrank(w, pos);
            return true;
        }
        final AEBaseTile tile = this.getTileEntity((IBlockAccess)w, pos);
        if (tile instanceof TileCrank && ((TileCrank)tile).power()) {
            Stats.TurnedCranks.addToPlayer(player, 1);
        }
        return true;
    }
    
    private void dropCrank(final World world, final BlockPos pos) {
        world.func_175655_b(pos, true);
        world.func_184138_a(pos, this.func_176223_P(), world.func_180495_p(pos), 3);
    }
    
    @Override
    public void func_180633_a(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        final AEBaseTile tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null) {
            final EnumFacing mnt = this.findCrankable(world, pos);
            EnumFacing forward = EnumFacing.UP;
            if (mnt == EnumFacing.UP || mnt == EnumFacing.DOWN) {
                forward = EnumFacing.SOUTH;
            }
            tile.setOrientation(forward, mnt.func_176734_d());
        }
        else {
            this.dropCrank(world, pos);
        }
    }
    
    public boolean isValidOrientation(final World w, final BlockPos pos, final EnumFacing forward, final EnumFacing up) {
        final TileEntity te = w.func_175625_s(pos);
        return !(te instanceof TileCrank) || this.isCrankable(w, pos, up.func_176734_d());
    }
    
    private EnumFacing findCrankable(final World world, final BlockPos pos) {
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            if (this.isCrankable(world, pos, dir)) {
                return dir;
            }
        }
        return null;
    }
    
    private boolean isCrankable(final World world, final BlockPos pos, final EnumFacing offset) {
        final BlockPos o = pos.func_177972_a(offset);
        final TileEntity te = world.func_175625_s(o);
        return te instanceof ICrankable && ((ICrankable)te).canCrankAttach(offset.func_176734_d());
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final AEBaseTile tile = this.getTileEntity((IBlockAccess)world, pos);
        if (tile != null) {
            if (!this.isCrankable(world, pos, tile.getUp().func_176734_d())) {
                this.dropCrank(world, pos);
            }
        }
        else {
            this.dropCrank(world, pos);
        }
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        return this.findCrankable(world, pos) != null;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean canPlaceTorchOnTop(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
}
