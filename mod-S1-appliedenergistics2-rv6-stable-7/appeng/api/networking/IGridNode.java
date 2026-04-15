// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking;

import net.minecraft.nbt.NBTTagCompound;
import appeng.api.util.IReadOnlyCollection;
import appeng.api.util.AEPartLocation;
import java.util.EnumSet;
import net.minecraft.world.World;
import javax.annotation.Nonnull;

public interface IGridNode
{
    void beginVisit(@Nonnull final IGridVisitor p0);
    
    void updateState();
    
    @Nonnull
    IGridHost getMachine();
    
    @Nonnull
    IGrid getGrid();
    
    void destroy();
    
    @Nonnull
    World getWorld();
    
    @Nonnull
    EnumSet<AEPartLocation> getConnectedSides();
    
    @Nonnull
    IReadOnlyCollection<IGridConnection> getConnections();
    
    @Nonnull
    IGridBlock getGridBlock();
    
    boolean isActive();
    
    void loadFromNBT(@Nonnull final String p0, @Nonnull final NBTTagCompound p1);
    
    void saveToNBT(@Nonnull final String p0, @Nonnull final NBTTagCompound p1);
    
    boolean meetsChannelRequirements();
    
    boolean hasFlag(@Nonnull final GridFlags p0);
    
    int getPlayerID();
    
    void setPlayerID(final int p0);
}
