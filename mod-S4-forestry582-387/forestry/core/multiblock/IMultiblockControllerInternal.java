// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import forestry.api.multiblock.IMultiblockComponent;
import forestry.core.network.IStreamableGui;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import forestry.core.owner.IOwnedTile;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import forestry.api.multiblock.IMultiblockController;

public interface IMultiblockControllerInternal extends IMultiblockController, INbtWritable, INbtReadable, IOwnedTile, IErrorLogicSource, IClimatised, IStreamableGui
{
    void attachBlock(final IMultiblockComponent p0);
    
    void detachBlock(final IMultiblockComponent p0, final boolean p1);
    
    void checkIfMachineIsWhole();
    
    void assimilate(final IMultiblockControllerInternal p0);
    
    void _onAssimilated(final IMultiblockControllerInternal p0);
    
    void onAssimilated(final IMultiblockControllerInternal p0);
    
    void updateMultiblockEntity();
    
    @Nullable
    BlockPos getReferenceCoord();
    
    void recalculateMinMaxCoords();
    
    void formatDescriptionPacket(final NBTTagCompound p0);
    
    void decodeDescriptionPacket(final NBTTagCompound p0);
    
    World getWorldObj();
    
    boolean isEmpty();
    
    boolean shouldConsume(final IMultiblockControllerInternal p0);
    
    String getPartsListString();
    
    String getUnlocalizedType();
    
    void auditParts();
    
    Set<IMultiblockComponent> checkForDisconnections();
    
    Set<IMultiblockComponent> detachAllBlocks();
}
