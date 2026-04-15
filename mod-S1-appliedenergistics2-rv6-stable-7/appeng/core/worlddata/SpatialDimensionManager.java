// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import net.minecraftforge.common.util.INBTSerializable;
import java.util.Comparator;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import appeng.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.World;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import appeng.api.storage.ISpatialDimension;

public class SpatialDimensionManager implements ISpatialDimension, ICapabilitySerializable<NBTTagCompound>
{
    private static final String NBT_SPATIAL_DATA_KEY = "spatial_data";
    private static final String NBT_SPATIAL_ID_KEY = "id";
    private World world;
    private Map<Integer, StorageCellData> spatialData;
    private static final int MAX_CELL_DIMENSION = 512;
    
    public SpatialDimensionManager(final World world) {
        this.spatialData = new HashMap<Integer, StorageCellData>();
        this.world = world;
    }
    
    @Override
    public World getWorld() {
        return this.world;
    }
    
    @Override
    public int createNewCellDimension(final BlockPos contentSize, final int owner) {
        final int newId = this.getNextId();
        final StorageCellData data = new StorageCellData();
        data.contentDimension = contentSize;
        data.owner = owner;
        this.spatialData.put(newId, data);
        return newId;
    }
    
    @Override
    public void deleteCellDimension(final int cellStorageId) {
        final StorageCellData removed = this.spatialData.remove(cellStorageId);
        if (removed != null) {
            this.clearCellArea(cellStorageId, removed);
        }
    }
    
    @Override
    public boolean isCellDimension(final int cellStorageId) {
        return this.spatialData.containsKey(cellStorageId);
    }
    
    @Override
    public int getCellDimensionOwner(final int cellStorageId) {
        final StorageCellData cell = this.spatialData.get(cellStorageId);
        if (cell != null) {
            return cell.owner;
        }
        return -1;
    }
    
    @Override
    public BlockPos getCellDimensionOrigin(final int cellStorageId) {
        if (this.isCellDimension(cellStorageId)) {
            return this.getBlockPosFromId(cellStorageId);
        }
        return null;
    }
    
    @Override
    public BlockPos getCellContentSize(final int cellStorageId) {
        final StorageCellData cell = this.spatialData.get(cellStorageId);
        if (cell != null) {
            return cell.contentDimension;
        }
        return null;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.SPATIAL_DIMENSION;
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.SPATIAL_DIMENSION) {
            return (T)this;
        }
        return null;
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound ret = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (final Map.Entry<Integer, StorageCellData> entry : this.spatialData.entrySet()) {
            final NBTTagCompound nbt = entry.getValue().serializeNBT();
            nbt.func_74768_a("id", (int)entry.getKey());
            list.func_74742_a((NBTBase)nbt);
        }
        ret.func_74782_a("spatial_data", (NBTBase)list);
        return ret;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("spatial_data")) {
            final NBTTagList list = (NBTTagList)nbt.func_74781_a("spatial_data");
            this.spatialData.clear();
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound entry = list.func_150305_b(i);
                final StorageCellData data = new StorageCellData();
                final int id = entry.func_74762_e("id");
                data.deserializeNBT(entry);
                this.spatialData.put(id, data);
            }
        }
    }
    
    private int getNextId() {
        return this.spatialData.keySet().stream().max(Integer::compare).orElse(-1) + 1;
    }
    
    private BlockPos getBlockPosFromId(final int id) {
        final int signBits = id & 0x3;
        int offsetBits = id >> 2;
        int offsetScale = 1;
        int posx = 256;
        int posz = 256;
        while (offsetBits != 0) {
            posx += 512 * offsetScale * (offsetBits & 0x1);
            posz += 512 * offsetScale * (offsetBits >> 1 & 0x1);
            offsetBits >>= 2;
            offsetScale <<= 1;
        }
        if ((signBits & 0x1) == 0x0) {
            posx *= -1;
        }
        if ((signBits & 0x2) == 0x0) {
            posz *= -1;
        }
        posx -= 64;
        posz -= 64;
        return new BlockPos(posx, 64, posz);
    }
    
    private void clearCellArea(final int cellId, final StorageCellData cell) {
    }
    
    private static class StorageCellData implements INBTSerializable<NBTTagCompound>
    {
        private static final String NBT_OWNER_KEY = "owner";
        private static final String NBT_DIM_X_KEY = "dim_x";
        private static final String NBT_DIM_Y_KEY = "dim_y";
        private static final String NBT_DIM_Z_KEY = "dim_z";
        public BlockPos contentDimension;
        public int owner;
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74768_a("dim_x", this.contentDimension.func_177958_n());
            nbt.func_74768_a("dim_y", this.contentDimension.func_177956_o());
            nbt.func_74768_a("dim_z", this.contentDimension.func_177952_p());
            nbt.func_74768_a("owner", this.owner);
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.contentDimension = new BlockPos(nbt.func_74762_e("dim_x"), nbt.func_74762_e("dim_y"), nbt.func_74762_e("dim_z"));
            this.owner = nbt.func_74762_e("owner");
        }
    }
}
