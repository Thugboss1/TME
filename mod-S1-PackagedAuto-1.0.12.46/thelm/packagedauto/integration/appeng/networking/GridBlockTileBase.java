// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.appeng.networking;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.IGrid;
import appeng.api.networking.GridNotification;
import appeng.api.util.AEColor;
import net.minecraft.tileentity.TileEntity;
import appeng.api.util.DimensionalCoord;
import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import appeng.api.networking.IGridBlock;
import appeng.api.networking.IGridHost;
import thelm.packagedauto.tile.TileBase;

public class GridBlockTileBase<TILE extends TileBase & IGridHost> implements IGridBlock
{
    public final TILE tile;
    public double idlePower;
    public final EnumSet<GridFlags> flags;
    
    public GridBlockTileBase(final TILE tile) {
        this.idlePower = 1.0;
        this.flags = EnumSet.of(GridFlags.REQUIRE_CHANNEL);
        this.tile = tile;
    }
    
    public double getIdlePowerUsage() {
        return this.idlePower;
    }
    
    public EnumSet<GridFlags> getFlags() {
        return this.flags;
    }
    
    public boolean isWorldAccessible() {
        return true;
    }
    
    public DimensionalCoord getLocation() {
        return new DimensionalCoord((TileEntity)this.tile);
    }
    
    public AEColor getGridColor() {
        return AEColor.TRANSPARENT;
    }
    
    public void onGridNotification(final GridNotification gridNotification) {
    }
    
    public void setNetworkStatus(final IGrid grid, final int usedChannels) {
    }
    
    public EnumSet<EnumFacing> getConnectableSides() {
        return EnumSet.allOf(EnumFacing.class);
    }
    
    public IGridHost getMachine() {
        return this.tile;
    }
    
    public void gridChanged() {
    }
    
    public ItemStack getMachineRepresentation() {
        if (this.tile != null) {
            return new ItemStack(this.tile.func_145838_q(), 1, this.tile.func_145832_p());
        }
        return ItemStack.field_190927_a;
    }
}
