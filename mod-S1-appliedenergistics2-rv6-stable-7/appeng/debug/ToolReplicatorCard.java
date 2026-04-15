// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import net.minecraft.tileentity.TileEntity;
import appeng.api.networking.IGridCache;
import appeng.api.networking.spatial.ISpatialCache;
import appeng.api.util.AEPartLocation;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.command.ICommandSender;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.IGridHost;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.items.AEBaseItem;

public class ToolReplicatorCard extends AEBaseItem
{
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (Platform.isClient()) {
            return EnumActionResult.PASS;
        }
        int x = pos.func_177958_n();
        int y = pos.func_177956_o();
        int z = pos.func_177952_p();
        if (player.func_70093_af()) {
            if (world.func_175625_s(pos) instanceof IGridHost) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("x", x);
                tag.func_74768_a("y", y);
                tag.func_74768_a("z", z);
                tag.func_74768_a("side", side.ordinal());
                tag.func_74768_a("dimid", world.field_73011_w.getDimension());
                player.func_184586_b(hand).func_77982_d(tag);
            }
            else {
                this.outputMsg((ICommandSender)player, "This is not a Grid Tile.");
            }
        }
        else {
            final NBTTagCompound ish = player.func_184586_b(hand).func_77978_p();
            if (ish != null) {
                final int src_x = ish.func_74762_e("x");
                final int src_y = ish.func_74762_e("y");
                final int src_z = ish.func_74762_e("z");
                final int src_side = ish.func_74762_e("side");
                final int dimid = ish.func_74762_e("dimid");
                final World src_w = (World)DimensionManager.getWorld(dimid);
                final TileEntity te = src_w.func_175625_s(new BlockPos(src_x, src_y, src_z));
                if (te instanceof IGridHost) {
                    final IGridHost gh = (IGridHost)te;
                    final EnumFacing sideOff = EnumFacing.field_82609_l[src_side];
                    final EnumFacing currentSideOff = side;
                    final IGridNode n = gh.getGridNode(AEPartLocation.fromFacing(sideOff));
                    if (n != null) {
                        final IGrid g = n.getGrid();
                        if (g != null) {
                            final ISpatialCache sc = g.getCache(ISpatialCache.class);
                            if (sc.isValidRegion()) {
                                final DimensionalCoord min = sc.getMin();
                                final DimensionalCoord max = sc.getMax();
                                x += currentSideOff.func_82601_c();
                                y += currentSideOff.func_96559_d();
                                z += currentSideOff.func_82599_e();
                                final int min_x = min.x;
                                final int min_y = min.y;
                                final int min_z = min.z;
                                final int rel_x = min.x - src_x + x;
                                final int rel_y = min.y - src_y + y;
                                final int rel_z = min.z - src_z + z;
                                final int scale_x = max.x - min.x;
                                final int scale_y = max.y - min.y;
                                final int scale_z = max.z - min.z;
                                for (int i = 1; i < scale_x; ++i) {
                                    for (int j = 1; j < scale_y; ++j) {
                                        for (int k = 1; k < scale_z; ++k) {
                                            final BlockPos p = new BlockPos(min_x + i, min_y + j, min_z + k);
                                            final BlockPos d = new BlockPos(i + rel_x, j + rel_y, k + rel_z);
                                            final IBlockState state = src_w.func_180495_p(p);
                                            final Block blk = state.func_177230_c();
                                            final IBlockState prev = world.func_180495_p(d);
                                            world.func_175656_a(d, state);
                                            if (blk != null && blk.hasTileEntity(state)) {
                                                final TileEntity ote = src_w.func_175625_s(p);
                                                final TileEntity nte = blk.createTileEntity(world, state);
                                                final NBTTagCompound data = new NBTTagCompound();
                                                ote.func_189515_b(data);
                                                nte.func_145839_a(data.func_74737_b());
                                                world.func_175690_a(d, nte);
                                            }
                                            world.func_184138_a(d, prev, state, 3);
                                        }
                                    }
                                }
                            }
                            else {
                                this.outputMsg((ICommandSender)player, "requires valid spatial pylon setup.");
                            }
                        }
                        else {
                            this.outputMsg((ICommandSender)player, "no grid?");
                        }
                    }
                    else {
                        this.outputMsg((ICommandSender)player, "No grid node?");
                    }
                }
                else {
                    this.outputMsg((ICommandSender)player, "Src is no longer a grid block?");
                }
            }
            else {
                this.outputMsg((ICommandSender)player, "No Source Defined");
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    private void outputMsg(final ICommandSender player, final String string) {
        player.func_145747_a((ITextComponent)new TextComponentString(string));
    }
}
