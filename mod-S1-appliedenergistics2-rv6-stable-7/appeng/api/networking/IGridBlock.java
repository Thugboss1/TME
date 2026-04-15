// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AEColor;
import appeng.api.util.DimensionalCoord;
import javax.annotation.Nonnull;
import java.util.EnumSet;
import javax.annotation.Nonnegative;

public interface IGridBlock
{
    @Nonnegative
    double getIdlePowerUsage();
    
    @Nonnull
    EnumSet<GridFlags> getFlags();
    
    boolean isWorldAccessible();
    
    @Nonnull
    DimensionalCoord getLocation();
    
    @Nonnull
    AEColor getGridColor();
    
    void onGridNotification(@Nonnull final GridNotification p0);
    
    @Deprecated
    void setNetworkStatus(final IGrid p0, final int p1);
    
    @Nonnull
    EnumSet<EnumFacing> getConnectableSides();
    
    @Nonnull
    IGridHost getMachine();
    
    void gridChanged();
    
    @Nonnull
    ItemStack getMachineRepresentation();
}
