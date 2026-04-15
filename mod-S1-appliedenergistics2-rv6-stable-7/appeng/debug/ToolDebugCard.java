// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import appeng.api.parts.IPart;
import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.api.parts.IPartHost;
import appeng.api.networking.ticking.ITickManager;
import appeng.me.cache.TickManagerCache;
import appeng.parts.p2p.PartP2PTunnel;
import appeng.api.networking.IGridConnection;
import appeng.tile.networking.TileController;
import appeng.api.networking.IGridNode;
import java.util.HashSet;
import appeng.api.networking.pathing.ControllerState;
import appeng.api.networking.IGridCache;
import appeng.api.networking.pathing.IPathingGrid;
import appeng.api.util.AEPartLocation;
import appeng.me.GridNode;
import appeng.api.networking.IGridHost;
import net.minecraft.command.ICommandSender;
import appeng.me.Grid;
import appeng.hooks.TickHandler;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.items.AEBaseItem;

public class ToolDebugCard extends AEBaseItem
{
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (Platform.isClient()) {
            return EnumActionResult.PASS;
        }
        if (player.func_70093_af()) {
            int grids = 0;
            int totalNodes = 0;
            for (final Grid g : TickHandler.INSTANCE.getGridList()) {
                ++grids;
                totalNodes += g.getNodes().size();
            }
            this.outputMsg((ICommandSender)player, "Grids: " + grids);
            this.outputMsg((ICommandSender)player, "Total Nodes: " + totalNodes);
        }
        else {
            final TileEntity te = world.func_175625_s(pos);
            if (te instanceof IGridHost) {
                final GridNode node = (GridNode)((IGridHost)te).getGridNode(AEPartLocation.fromFacing(side));
                if (node != null) {
                    final Grid g2 = node.getInternalGrid();
                    final IGridNode center = g2.getPivot();
                    this.outputMsg((ICommandSender)player, "This Node: " + node.toString());
                    this.outputMsg((ICommandSender)player, "Center Node: " + center.toString());
                    final IPathingGrid pg = g2.getCache(IPathingGrid.class);
                    if (pg.getControllerState() == ControllerState.CONTROLLER_ONLINE) {
                        Set<IGridNode> next = new HashSet<IGridNode>();
                        next.add(node);
                        final int maxLength = 10000;
                        int length = 0;
                    Label_0440:
                        while (!next.isEmpty()) {
                            final Iterable<IGridNode> current = next;
                            next = new HashSet<IGridNode>();
                            for (final IGridNode n : current) {
                                if (n.getMachine() instanceof TileController) {
                                    break Label_0440;
                                }
                                for (final IGridConnection c : n.getConnections()) {
                                    next.add(c.getOtherSide(n));
                                }
                            }
                            if (++length > 10000) {
                                break;
                            }
                        }
                        this.outputMsg((ICommandSender)player, "Cable Distance: " + length);
                    }
                    if (center.getMachine() instanceof PartP2PTunnel) {
                        this.outputMsg((ICommandSender)player, "Freq: " + ((PartP2PTunnel)center.getMachine()).getFrequency());
                    }
                    final TickManagerCache tmc = g2.getCache(ITickManager.class);
                    for (final Class<? extends IGridHost> c2 : g2.getMachineClasses()) {
                        int o = 0;
                        long nanos = 0L;
                        for (final IGridNode oj : g2.getMachines(c2)) {
                            ++o;
                            nanos += tmc.getAvgNanoTime(oj);
                        }
                        if (nanos < 0L) {
                            this.outputMsg((ICommandSender)player, c2.getSimpleName() + " - " + o);
                        }
                        else {
                            this.outputMsg((ICommandSender)player, c2.getSimpleName() + " - " + o + "; " + this.timeMeasurement(nanos));
                        }
                    }
                }
                else {
                    this.outputMsg((ICommandSender)player, "No Node Available.");
                }
            }
            else {
                this.outputMsg((ICommandSender)player, "Not Networked Block");
            }
            if (te instanceof IPartHost) {
                final IPart center2 = ((IPartHost)te).getPart(AEPartLocation.INTERNAL);
                ((IPartHost)te).markForUpdate();
                if (center2 != null) {
                    final GridNode n2 = (GridNode)center2.getGridNode();
                    this.outputMsg((ICommandSender)player, "Node Channels: " + n2.usedChannels());
                    for (final IGridConnection gc : n2.getConnections()) {
                        final AEPartLocation fd = gc.getDirection(n2);
                        if (fd != AEPartLocation.INTERNAL) {
                            this.outputMsg((ICommandSender)player, fd.toString() + ": " + gc.getUsedChannels());
                        }
                    }
                }
            }
            if (te instanceof IAEPowerStorage) {
                final IAEPowerStorage ps = (IAEPowerStorage)te;
                this.outputMsg((ICommandSender)player, "Energy: " + ps.getAECurrentPower() + " / " + ps.getAEMaxPower());
                if (te instanceof IGridHost) {
                    final IGridNode node2 = ((IGridHost)te).getGridNode(AEPartLocation.fromFacing(side));
                    if (node2 != null && node2.getGrid() != null) {
                        final IEnergyGrid eg = node2.getGrid().getCache(IEnergyGrid.class);
                        this.outputMsg((ICommandSender)player, "GridEnergy: " + eg.getStoredPower() + " : " + eg.getEnergyDemand(Double.MAX_VALUE));
                    }
                }
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    private void outputMsg(final ICommandSender player, final String string) {
        player.func_145747_a((ITextComponent)new TextComponentString(string));
    }
    
    private String timeMeasurement(final long nanos) {
        final long ms = nanos / 100000L;
        if (nanos <= 100000L) {
            return nanos + "ns";
        }
        return ms / 10.0f + "ms";
    }
}
