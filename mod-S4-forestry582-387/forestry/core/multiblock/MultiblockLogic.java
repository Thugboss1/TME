// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import forestry.api.multiblock.IMultiblockController;
import net.minecraft.util.math.BlockPos;
import forestry.core.utils.Log;
import net.minecraft.nbt.NBTBase;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.multiblock.IMultiblockLogic;

public abstract class MultiblockLogic<T extends IMultiblockControllerInternal> implements IMultiblockLogic
{
    private final Class<T> controllerClass;
    private boolean visited;
    private boolean saveMultiblockData;
    @Nullable
    private NBTTagCompound cachedMultiblockData;
    @Nullable
    protected T controller;
    
    protected MultiblockLogic(final Class<T> controllerClass) {
        this.controllerClass = controllerClass;
        this.controller = null;
        this.visited = false;
        this.saveMultiblockData = false;
        this.cachedMultiblockData = null;
    }
    
    public void setController(@Nullable final IMultiblockControllerInternal controller) {
        if (controller == null) {
            this.controller = null;
        }
        else if (this.controllerClass.isAssignableFrom(controller.getClass())) {
            this.controller = this.controllerClass.cast(controller);
        }
    }
    
    public Class<T> getControllerClass() {
        return this.controllerClass;
    }
    
    @Override
    public abstract T getController();
    
    public abstract T createNewController(final World p0);
    
    @Override
    public void validate(final World world, final IMultiblockComponent part) {
        MultiblockRegistry.onPartAdded(world, part);
    }
    
    @Override
    public final void invalidate(final World world, final IMultiblockComponent part) {
        this.detachSelf(world, part, false);
    }
    
    @Override
    public final void onChunkUnload(final World world, final IMultiblockComponent part) {
        this.detachSelf(world, part, true);
    }
    
    protected void detachSelf(final World world, final IMultiblockComponent part, final boolean chunkUnloading) {
        if (this.controller != null) {
            this.controller.detachBlock(part, chunkUnloading);
            this.controller = null;
        }
        MultiblockRegistry.onPartRemovedFromWorld(world, part);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        if (data.func_74764_b("multiblockData")) {
            this.cachedMultiblockData = data.func_74775_l("multiblockData");
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        if (this.isMultiblockSaveDelegate() && this.controller != null) {
            final NBTTagCompound multiblockData = new NBTTagCompound();
            this.controller.writeToNBT(multiblockData);
            data.func_74782_a("multiblockData", (NBTBase)multiblockData);
        }
        return data;
    }
    
    public final void assertDetached(final IMultiblockComponent part) {
        if (this.controller != null) {
            final BlockPos coords = part.getCoordinates();
            Log.info("[assert] Part @ (%d, %d, %d) should be detached already, but detected that it was not. This is not a fatal error, and will be repaired, but is unusual.", coords.func_177958_n(), coords.func_177956_o(), coords.func_177952_p());
            this.controller = null;
        }
    }
    
    @Override
    public final boolean isConnected() {
        return this.controller != null;
    }
    
    public void becomeMultiblockSaveDelegate() {
        this.saveMultiblockData = true;
    }
    
    public void forfeitMultiblockSaveDelegate() {
        this.saveMultiblockData = false;
    }
    
    public final boolean isMultiblockSaveDelegate() {
        return this.saveMultiblockData;
    }
    
    public final void setUnvisited() {
        this.visited = false;
    }
    
    public final void setVisited() {
        this.visited = true;
    }
    
    public final boolean isVisited() {
        return this.visited;
    }
    
    public final boolean hasMultiblockSaveData() {
        return this.cachedMultiblockData != null;
    }
    
    @Nullable
    public final NBTTagCompound getMultiblockSaveData() {
        return this.cachedMultiblockData;
    }
    
    public final void onMultiblockDataAssimilated() {
        this.cachedMultiblockData = null;
    }
    
    @Override
    public void encodeDescriptionPacket(final NBTTagCompound packetData) {
        if (this.isMultiblockSaveDelegate() && this.controller != null) {
            final NBTTagCompound tag = new NBTTagCompound();
            this.controller.formatDescriptionPacket(tag);
            packetData.func_74782_a("multiblockData", (NBTBase)tag);
        }
    }
    
    @Override
    public void decodeDescriptionPacket(final NBTTagCompound packetData) {
        if (packetData.func_74764_b("multiblockData")) {
            final NBTTagCompound tag = packetData.func_74775_l("multiblockData");
            if (this.controller != null) {
                this.controller.decodeDescriptionPacket(tag);
            }
            else {
                this.cachedMultiblockData = tag;
            }
        }
    }
}
