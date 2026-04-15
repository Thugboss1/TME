// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.blocks;

import noppes.npcs.constants.EnumPacketServer;
import net.minecraft.world.Explosion;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.IScriptBlockHandler;
import noppes.npcs.EventHooks;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomItems;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import noppes.npcs.blocks.tiles.TileScriptedDoor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import noppes.npcs.util.IPermission;

public class BlockScriptedDoor extends BlockNpcDoorInterface implements IPermission
{
    @Override
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileScriptedDoor();
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final BlockPos blockpos1 = (state.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER) ? pos : pos.func_177977_b();
        final IBlockState iblockstate1 = pos.equals((Object)blockpos1) ? state : world.func_180495_p(blockpos1);
        if (iblockstate1.func_177230_c() != this) {
            return false;
        }
        final ItemStack currentItem = player.field_71071_by.func_70448_g();
        if (currentItem != null && (currentItem.func_77973_b() == CustomItems.wand || currentItem.func_77973_b() == CustomItems.scripter || currentItem.func_77973_b() == CustomItems.scriptedDoorTool)) {
            NoppesUtilServer.sendOpenGui(player, EnumGuiType.ScriptDoor, null, blockpos1.func_177958_n(), blockpos1.func_177956_o(), blockpos1.func_177952_p());
            return true;
        }
        final TileScriptedDoor tile = (TileScriptedDoor)world.func_175625_s(blockpos1);
        if (EventHooks.onScriptBlockInteract(tile, player, side.func_176745_a(), hitX, hitY, hitZ)) {
            return false;
        }
        this.func_176512_a(world, blockpos1, ((Boolean)iblockstate1.func_177229_b((IProperty)BlockDoor.field_176519_b)).equals(false));
        return true;
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock, final BlockPos pos2) {
        if (state.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.UPPER) {
            final BlockPos blockpos1 = pos.func_177977_b();
            final IBlockState iblockstate1 = worldIn.func_180495_p(blockpos1);
            if (iblockstate1.func_177230_c() != this) {
                worldIn.func_175698_g(pos);
            }
            else if (neighborBlock != this) {
                this.func_189540_a(iblockstate1, worldIn, blockpos1, neighborBlock, blockpos1);
            }
        }
        else {
            final BlockPos blockpos2 = pos.func_177984_a();
            final IBlockState iblockstate2 = worldIn.func_180495_p(blockpos2);
            if (iblockstate2.func_177230_c() != this) {
                worldIn.func_175698_g(pos);
            }
            else {
                final TileScriptedDoor tile = (TileScriptedDoor)worldIn.func_175625_s(pos);
                if (!worldIn.field_72995_K) {
                    EventHooks.onScriptBlockNeighborChanged(tile, pos2);
                }
                final boolean flag = worldIn.func_175640_z(pos) || worldIn.func_175640_z(blockpos2);
                if ((flag || neighborBlock.func_176223_P().func_185897_m()) && neighborBlock != this && flag != (boolean)iblockstate2.func_177229_b((IProperty)BlockScriptedDoor.field_176522_N)) {
                    worldIn.func_180501_a(blockpos2, iblockstate2.func_177226_a((IProperty)BlockScriptedDoor.field_176522_N, (Comparable)flag), 2);
                    if (flag != (boolean)state.func_177229_b((IProperty)BlockScriptedDoor.field_176519_b)) {
                        this.func_176512_a(worldIn, pos, flag);
                    }
                }
                int power = 0;
                for (final EnumFacing enumfacing : EnumFacing.values()) {
                    final int p = worldIn.func_175651_c(pos.func_177972_a(enumfacing), enumfacing);
                    if (p > power) {
                        power = p;
                    }
                }
                tile.newPower = power;
            }
        }
    }
    
    public void func_176512_a(final World worldIn, final BlockPos pos, final boolean open) {
        final TileScriptedDoor tile = (TileScriptedDoor)worldIn.func_175625_s(pos);
        if (EventHooks.onScriptBlockDoorToggle(tile)) {
            return;
        }
        super.func_176512_a(worldIn, pos, open);
    }
    
    public void func_180649_a(final World world, final BlockPos pos, final EntityPlayer playerIn) {
        if (world.field_72995_K) {
            return;
        }
        final IBlockState state = world.func_180495_p(pos);
        final BlockPos blockpos1 = (state.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER) ? pos : pos.func_177977_b();
        final IBlockState iblockstate1 = pos.equals((Object)blockpos1) ? state : world.func_180495_p(blockpos1);
        if (iblockstate1.func_177230_c() != this) {
            return;
        }
        final TileScriptedDoor tile = (TileScriptedDoor)world.func_175625_s(blockpos1);
        EventHooks.onScriptBlockClicked(tile, playerIn);
    }
    
    @Override
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState state) {
        final BlockPos blockpos1 = (state.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER) ? pos : pos.func_177977_b();
        final IBlockState iblockstate1 = pos.equals((Object)blockpos1) ? state : world.func_180495_p(blockpos1);
        if (!world.field_72995_K && iblockstate1.func_177230_c() == this) {
            final TileScriptedDoor tile = (TileScriptedDoor)world.func_175625_s(pos);
            EventHooks.onScriptBlockBreak(tile);
        }
        super.func_180663_b(world, pos, state);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K) {
            final TileScriptedDoor tile = (TileScriptedDoor)world.func_175625_s(pos);
            if (EventHooks.onScriptBlockHarvest(tile, player)) {
                return false;
            }
        }
        return super.removedByPlayer(state, world, pos, player, willHarvest);
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        if (world.field_72995_K) {
            return;
        }
        final TileScriptedDoor tile = (TileScriptedDoor)world.func_175625_s(pos);
        EventHooks.onScriptBlockCollide(tile, entityIn);
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final BlockPos blockpos1 = (state.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER) ? pos : pos.func_177977_b();
        final IBlockState iblockstate1 = pos.equals((Object)blockpos1) ? state : world.func_180495_p(blockpos1);
        if (player.field_71075_bZ.field_75098_d && iblockstate1.func_177229_b((IProperty)BlockScriptedDoor.field_176523_O) == BlockDoor.EnumDoorHalf.LOWER && iblockstate1.func_177230_c() == this) {
            world.func_175698_g(blockpos1);
        }
    }
    
    public float func_176195_g(final IBlockState state, final World world, final BlockPos pos) {
        return ((TileScriptedDoor)world.func_175625_s(pos)).blockHardness;
    }
    
    public float getExplosionResistance(final World world, final BlockPos pos, final Entity exploder, final Explosion explosion) {
        return ((TileScriptedDoor)world.func_175625_s(pos)).blockResistance;
    }
    
    @Override
    public boolean isAllowed(final EnumPacketServer e) {
        return e == EnumPacketServer.ScriptDoorDataSave;
    }
}
