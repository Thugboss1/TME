// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import forestry.core.network.PacketBufferForestry;
import forestry.core.errors.FakeErrorLogic;
import forestry.api.core.IErrorLogic;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.core.owner.FakeOwnerHandler;
import forestry.core.owner.IOwnerHandler;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import forestry.api.multiblock.IMultiblockComponent;

public abstract class FakeMultiblockController implements IMultiblockControllerInternal
{
    @Override
    public void attachBlock(final IMultiblockComponent part) {
    }
    
    @Override
    public void detachBlock(final IMultiblockComponent part, final boolean chunkUnloading) {
    }
    
    @Override
    public void checkIfMachineIsWhole() {
    }
    
    @Override
    public void assimilate(final IMultiblockControllerInternal other) {
    }
    
    @Override
    public void _onAssimilated(final IMultiblockControllerInternal otherController) {
    }
    
    @Override
    public void onAssimilated(final IMultiblockControllerInternal assimilator) {
    }
    
    @Override
    public void updateMultiblockEntity() {
    }
    
    @Override
    public BlockPos getReferenceCoord() {
        return BlockPos.field_177992_a;
    }
    
    @Override
    public void recalculateMinMaxCoords() {
    }
    
    @Override
    public void formatDescriptionPacket(final NBTTagCompound data) {
    }
    
    @Override
    public void decodeDescriptionPacket(final NBTTagCompound data) {
    }
    
    @Override
    public World getWorldObj() {
        return null;
    }
    
    @Override
    public boolean isEmpty() {
        return true;
    }
    
    @Override
    public boolean shouldConsume(final IMultiblockControllerInternal otherController) {
        return false;
    }
    
    @Override
    public String getPartsListString() {
        return "";
    }
    
    @Override
    public void auditParts() {
    }
    
    @Override
    public Set<IMultiblockComponent> checkForDisconnections() {
        return Collections.emptySet();
    }
    
    @Override
    public Set<IMultiblockComponent> detachAllBlocks() {
        return Collections.emptySet();
    }
    
    @Override
    public boolean isAssembled() {
        return false;
    }
    
    @Override
    public void reassemble() {
    }
    
    @Override
    public String getLastValidationError() {
        return null;
    }
    
    @Override
    public BlockPos getLastValidationErrorPosition() {
        return null;
    }
    
    @Override
    public Collection<IMultiblockComponent> getComponents() {
        return (Collection<IMultiblockComponent>)Collections.emptyList();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        return nbttagcompound;
    }
    
    @Override
    public IOwnerHandler getOwnerHandler() {
        return FakeOwnerHandler.getInstance();
    }
    
    @Override
    public EnumTemperature getTemperature() {
        return EnumTemperature.NORMAL;
    }
    
    @Override
    public EnumHumidity getHumidity() {
        return EnumHumidity.NORMAL;
    }
    
    @Override
    public float getExactTemperature() {
        return 0.5f;
    }
    
    @Override
    public float getExactHumidity() {
        return 0.5f;
    }
    
    @Override
    public IErrorLogic getErrorLogic() {
        return FakeErrorLogic.instance;
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
    }
    
    @Override
    public void readGuiData(final PacketBufferForestry data) {
    }
}
