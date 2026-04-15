// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.integration.appeng.grid;

import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import appeng.api.networking.IGridHost;
import net.minecraft.util.EnumFacing;
import appeng.api.networking.IGrid;
import appeng.api.networking.GridNotification;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalCoord;
import javax.annotation.Nonnull;
import appeng.api.networking.GridFlags;
import java.util.EnumSet;
import appeng.api.parts.PartItemStack;
import thaumicenergistics.part.PartBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import appeng.api.networking.IGridBlock;

public class ThEGridBlock implements IGridBlock
{
    private IThEGridHost host;
    private ItemStack rep;
    private TileEntity repTE;
    private boolean inWorld;
    private double idlePower;
    
    public ThEGridBlock(final IThEGridHost host, final TileEntity rep, final boolean inWorld) {
        this.idlePower = 1.0;
        this.host = host;
        this.repTE = rep;
        this.inWorld = inWorld;
    }
    
    public ThEGridBlock(final IThEGridHost host, final ItemStack rep, final boolean inWorld) {
        this.idlePower = 1.0;
        this.host = host;
        this.rep = rep;
        this.inWorld = inWorld;
    }
    
    public ThEGridBlock(final PartBase part) {
        this.idlePower = 1.0;
        this.host = part;
        this.rep = part.getItemStack(PartItemStack.NETWORK);
        this.inWorld = false;
        this.idlePower = part.getIdlePowerUsage();
    }
    
    public double getIdlePowerUsage() {
        return this.idlePower;
    }
    
    @Nonnull
    public EnumSet<GridFlags> getFlags() {
        return EnumSet.of(GridFlags.REQUIRE_CHANNEL);
    }
    
    public boolean isWorldAccessible() {
        return this.inWorld;
    }
    
    @Nonnull
    public DimensionalCoord getLocation() {
        return this.host.getLocation();
    }
    
    @Nonnull
    public AEColor getGridColor() {
        return AEColor.TRANSPARENT;
    }
    
    public void onGridNotification(@Nonnull final GridNotification gridNotification) {
    }
    
    @Deprecated
    public void setNetworkStatus(final IGrid grid, final int usedChannels) {
    }
    
    @Nonnull
    public EnumSet<EnumFacing> getConnectableSides() {
        return EnumSet.allOf(EnumFacing.class);
    }
    
    @Nonnull
    public IGridHost getMachine() {
        return (IGridHost)this.host;
    }
    
    public void gridChanged() {
        this.host.gridChanged();
    }
    
    @Nullable
    public ItemStack getMachineRepresentation() {
        if (this.repTE != null) {
            final World world = this.repTE.func_145831_w();
            final BlockPos pos = this.repTE.func_174877_v();
            final IBlockState state = world.func_180495_p(pos);
            return new ItemStack(state.func_177230_c());
        }
        if (this.rep == null) {
            return ItemStack.field_190927_a;
        }
        return this.rep;
    }
}
