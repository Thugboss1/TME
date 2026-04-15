// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.impetus.node;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import java.util.Deque;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import java.util.Set;
import thecodex6824.thaumicaugmentation.api.graph.INode;

public interface IImpetusNode extends INode<IImpetusGraph, IImpetusNode>
{
    Set<DimensionalBlockPos> getInputLocations();
    
    Set<DimensionalBlockPos> getOutputLocations();
    
    default long onTransaction(final Deque<IImpetusNode> path, final long energy, final boolean simulate) {
        return energy;
    }
    
    DimensionalBlockPos getLocation();
    
    void setLocation(final DimensionalBlockPos p0);
    
    Vec3d getBeamEndpoint();
    
    boolean shouldPhysicalBeamLinkTo(final IImpetusNode p0);
    
    boolean shouldEnforceBeamLimitsWith(final IImpetusNode p0);
    
    boolean canConnectNodeAsInput(final IImpetusNode p0);
    
    boolean canConnectNodeAsOutput(final IImpetusNode p0);
    
    boolean canRemoveNodeAsInput(final IImpetusNode p0);
    
    boolean canRemoveNodeAsOutput(final IImpetusNode p0);
    
    double getMaxConnectDistance(final IImpetusNode p0);
    
    boolean addInputLocation(final DimensionalBlockPos p0);
    
    boolean addOutputLocation(final DimensionalBlockPos p0);
    
    boolean removeInputLocation(final DimensionalBlockPos p0);
    
    boolean removeOutputLocation(final DimensionalBlockPos p0);
    
    void init(final World p0);
    
    void unload();
    
    void destroy();
    
    NBTTagCompound getSyncNBT();
    
    void readSyncNBT(final NBTTagCompound p0);
}
