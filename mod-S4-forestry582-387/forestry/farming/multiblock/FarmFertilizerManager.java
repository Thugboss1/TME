// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public class FarmFertilizerManager implements INbtWritable, INbtReadable, IStreamable
{
    private static final int BUFFER_FERTILIZER = 200;
    private int storedFertilizer;
    
    public FarmFertilizerManager() {
        this.storedFertilizer = 0;
    }
    
    public boolean hasFertilizer(final IFarmInventoryInternal inventory, final int amount) {
        return inventory.getFertilizerValue() < 0 || this.storedFertilizer >= amount;
    }
    
    public void removeFertilizer(final IFarmInventoryInternal inventory, final int amount) {
        if (inventory.getFertilizerValue() < 0) {
            return;
        }
        this.storedFertilizer -= amount;
        if (this.storedFertilizer < 0) {
            this.storedFertilizer = 0;
        }
    }
    
    public boolean maintainFertilizer(final IFarmInventoryInternal inventory) {
        if (this.storedFertilizer <= 200) {
            final int fertilizerValue = inventory.getFertilizerValue();
            if (fertilizerValue < 0) {
                this.storedFertilizer += 2000;
            }
            else if (inventory.useFertilizer()) {
                this.storedFertilizer += fertilizerValue;
            }
        }
        return this.storedFertilizer > 0;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound data) {
        this.storedFertilizer = data.func_74762_e("StoredFertilizer");
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound data) {
        data.func_74768_a("StoredFertilizer", this.storedFertilizer);
        return data;
    }
    
    public int getStoredFertilizerScaled(final IFarmInventoryInternal inventory, final int scale) {
        if (this.storedFertilizer == 0) {
            return 0;
        }
        return this.storedFertilizer * scale / (inventory.getFertilizerValue() + 200);
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.storedFertilizer);
    }
    
    @Override
    public void readData(final PacketBufferForestry data) {
        this.storedFertilizer = data.func_150792_a();
    }
}
