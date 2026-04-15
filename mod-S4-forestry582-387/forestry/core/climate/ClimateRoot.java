// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraft.world.biome.Biome;
import forestry.api.climate.IWorldClimateHolder;
import forestry.api.climate.IClimateState;
import forestry.core.DefaultClimateProvider;
import forestry.api.climate.IClimateProvider;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.climate.ClimateCapabilities;
import forestry.api.climate.IClimateListener;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.api.climate.IClimateManager;

public class ClimateRoot implements IClimateManager
{
    private static final ClimateRoot INSTANCE;
    
    public static ClimateRoot getInstance() {
        return ClimateRoot.INSTANCE;
    }
    
    @Nullable
    @Override
    public IClimateListener getListener(final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (tileEntity != null && tileEntity.hasCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null)) {
            return (IClimateListener)tileEntity.getCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null);
        }
        return null;
    }
    
    @Override
    public IClimateProvider getDefaultClimate(final World world, final BlockPos pos) {
        return new DefaultClimateProvider(world, pos);
    }
    
    @Override
    public IClimateState getState(final World world, final BlockPos pos) {
        final IWorldClimateHolder climateHolder = this.getWorldClimate(world);
        return climateHolder.getState(pos);
    }
    
    @Override
    public IClimateState getBiomeState(final World worldObj, final BlockPos coordinates) {
        final Biome biome = worldObj.func_180494_b(coordinates);
        return ClimateStateHelper.of(biome.func_180626_a(coordinates), biome.func_76727_i());
    }
    
    @Override
    public IWorldClimateHolder getWorldClimate(final World world) {
        final MapStorage storage = world.getPerWorldStorage();
        WorldClimateHolder holder = (WorldClimateHolder)storage.func_75742_a((Class)WorldClimateHolder.class, "forestry_climate");
        if (holder == null) {
            holder = new WorldClimateHolder("forestry_climate");
            storage.func_75745_a("forestry_climate", (WorldSavedData)holder);
        }
        holder.setWorld(world);
        return holder;
    }
    
    static {
        INSTANCE = new ClimateRoot();
    }
}
