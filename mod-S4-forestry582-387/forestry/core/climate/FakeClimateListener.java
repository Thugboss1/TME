// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.climate.IClimateState;
import forestry.api.climate.IClimateListener;

public class FakeClimateListener implements IClimateListener
{
    public static final FakeClimateListener INSTANCE;
    
    private FakeClimateListener() {
    }
    
    @Override
    public IClimateState getClimateState() {
        return AbsentClimateState.INSTANCE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void updateClientSide(final boolean spawnParticles) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void setClimateState(final IClimateState climateState) {
    }
    
    @Override
    public Biome getBiome() {
        return Biomes.field_76772_c;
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
        return 0.0f;
    }
    
    @Override
    public float getExactHumidity() {
        return 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void syncToClient() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void syncToClient(final EntityPlayerMP player) {
    }
    
    @Override
    public BlockPos getCoordinates() {
        return BlockPos.field_177992_a;
    }
    
    @Override
    public World getWorldObj() {
        return null;
    }
    
    @Override
    public void markLocatableDirty() {
    }
    
    static {
        INSTANCE = new FakeClimateListener();
    }
}
