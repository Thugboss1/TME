// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.core.tiles.IClimatised;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;
import forestry.farming.gui.IFarmLedgerDelegate;

public class FarmHydrationManager implements IFarmLedgerDelegate, INbtWritable, INbtReadable, IStreamable
{
    private static final int DELAY_HYDRATION = 100;
    private static final float RAINFALL_MODIFIER_MAX = 15.0f;
    private static final float RAINFALL_MODIFIER_MIN = 0.5f;
    private final IClimatised climatised;
    private int hydrationDelay;
    private int ticksSinceRainfall;
    
    public FarmHydrationManager(final IClimatised climatised) {
        this.hydrationDelay = 0;
        this.ticksSinceRainfall = 0;
        this.climatised = climatised;
    }
    
    public void updateServer(final World world, final BlockPos coordinates) {
        if (world.func_175727_C(coordinates.func_177984_a())) {
            if (this.hydrationDelay > 0) {
                --this.hydrationDelay;
            }
            else {
                this.ticksSinceRainfall = 0;
            }
        }
        else {
            this.hydrationDelay = 100;
            if (this.ticksSinceRainfall < Integer.MAX_VALUE) {
                ++this.ticksSinceRainfall;
            }
        }
    }
    
    @Override
    public float getHydrationModifier() {
        return this.getHydrationTempModifier() * this.getHydrationHumidModifier() * this.getHydrationRainfallModifier();
    }
    
    @Override
    public float getHydrationTempModifier() {
        final float temperature = this.climatised.getExactTemperature();
        return (temperature > 0.8f) ? temperature : 0.8f;
    }
    
    @Override
    public float getHydrationHumidModifier() {
        final float mod = 1.0f / this.climatised.getExactHumidity();
        return (mod < 2.0f) ? mod : 2.0f;
    }
    
    @Override
    public float getHydrationRainfallModifier() {
        final float mod = this.ticksSinceRainfall / 24000.0f;
        if (mod <= 0.5f) {
            return 0.5f;
        }
        if (mod >= 15.0f) {
            return 15.0f;
        }
        return mod;
    }
    
    @Override
    public double getDrought() {
        return Math.round(this.ticksSinceRainfall / 24000.0 * 10.0) / 10.0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74768_a("HydrationDelay", this.hydrationDelay);
        nbttagcompound.func_74768_a("TicksSinceRainfall", this.ticksSinceRainfall);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.hydrationDelay);
        data.func_150787_b(this.ticksSinceRainfall);
    }
    
    @Override
    public void readData(final PacketBufferForestry data) {
        this.hydrationDelay = data.func_150792_a();
        this.ticksSinceRainfall = data.func_150792_a();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.hydrationDelay = nbt.func_74762_e("HydrationDelay");
        this.ticksSinceRainfall = nbt.func_74762_e("TicksSinceRainfall");
    }
}
