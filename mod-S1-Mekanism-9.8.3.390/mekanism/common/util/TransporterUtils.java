// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import mekanism.common.content.transporter.TransporterManager;
import mekanism.common.content.transporter.TransporterStack;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.api.Coord4D;
import mekanism.common.content.transporter.TransitRequest;
import mekanism.common.base.ILogisticalTransporter;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.EnumColor;
import java.util.List;

public final class TransporterUtils
{
    public static List<EnumColor> colors;
    
    public static boolean isValidAcceptorOnSide(final TileEntity tile, final EnumFacing side) {
        return !CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d()) && InventoryUtils.isItemHandler(tile, side.func_176734_d());
    }
    
    public static TransitRequest.TransitResponse insert(final TileEntity outputter, final ILogisticalTransporter transporter, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        return transporter.insert(Coord4D.get(outputter), request, color, doEmit, min);
    }
    
    public static TransitRequest.TransitResponse insertRR(final TileEntityLogisticalSorter outputter, final ILogisticalTransporter transporter, final TransitRequest request, final EnumColor color, final boolean doEmit, final int min) {
        return transporter.insertRR(outputter, request, color, doEmit, min);
    }
    
    public static EnumColor increment(final EnumColor color) {
        if (color == null) {
            return TransporterUtils.colors.get(0);
        }
        if (TransporterUtils.colors.indexOf(color) == TransporterUtils.colors.size() - 1) {
            return null;
        }
        return TransporterUtils.colors.get(TransporterUtils.colors.indexOf(color) + 1);
    }
    
    public static EnumColor decrement(final EnumColor color) {
        if (color == null) {
            return TransporterUtils.colors.get(TransporterUtils.colors.size() - 1);
        }
        if (TransporterUtils.colors.indexOf(color) == 0) {
            return null;
        }
        return TransporterUtils.colors.get(TransporterUtils.colors.indexOf(color) - 1);
    }
    
    public static void drop(final ILogisticalTransporter tileEntity, final TransporterStack stack) {
        float[] pos;
        if (stack.hasPath()) {
            pos = getStackPosition(tileEntity, stack, 0.0f);
        }
        else {
            pos = new float[] { 0.0f, 0.0f, 0.0f };
        }
        TransporterManager.remove(stack);
        final BlockPos blockPos = new BlockPos((double)(tileEntity.coord().x + pos[0]), (double)(tileEntity.coord().y + pos[1]), (double)(tileEntity.coord().z + pos[2]));
        Block.func_180635_a(tileEntity.world(), blockPos, stack.itemStack);
    }
    
    public static float[] getStackPosition(final ILogisticalTransporter tileEntity, final TransporterStack stack, final float partial) {
        final EnumFacing side = stack.getSide(tileEntity);
        final float progress = (stack.progress + partial) / 100.0f - 0.5f;
        return new float[] { 0.5f + side.func_82601_c() * progress, 0.25f + side.func_96559_d() * progress, 0.5f + side.func_82599_e() * progress };
    }
    
    public static void incrementColor(final ILogisticalTransporter tileEntity) {
        if (tileEntity.getColor() == null) {
            tileEntity.setColor(TransporterUtils.colors.get(0));
        }
        else if (TransporterUtils.colors.indexOf(tileEntity.getColor()) == TransporterUtils.colors.size() - 1) {
            tileEntity.setColor(null);
        }
        else {
            final int index = TransporterUtils.colors.indexOf(tileEntity.getColor());
            tileEntity.setColor(TransporterUtils.colors.get(index + 1));
        }
    }
    
    static {
        TransporterUtils.colors = Arrays.asList(EnumColor.DARK_BLUE, EnumColor.DARK_GREEN, EnumColor.DARK_AQUA, EnumColor.DARK_RED, EnumColor.PURPLE, EnumColor.INDIGO, EnumColor.BRIGHT_GREEN, EnumColor.AQUA, EnumColor.RED, EnumColor.PINK, EnumColor.YELLOW, EnumColor.BLACK);
    }
}
