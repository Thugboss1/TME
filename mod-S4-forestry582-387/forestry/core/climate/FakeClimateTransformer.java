// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.climate;

import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import forestry.api.climate.IClimateManipulatorBuilder;
import forestry.api.climate.ClimateType;
import forestry.api.climate.IClimateHousing;
import forestry.api.climate.IClimateState;
import forestry.api.climate.IClimateTransformer;

public class FakeClimateTransformer implements IClimateTransformer
{
    public static final FakeClimateTransformer INSTANCE;
    
    private FakeClimateTransformer() {
    }
    
    @Override
    public void setCircular(final boolean circular) {
    }
    
    @Override
    public boolean isCircular() {
        return false;
    }
    
    @Override
    public int getRange() {
        return 0;
    }
    
    @Override
    public void setRange(final int range) {
    }
    
    @Override
    public void setTarget(final IClimateState target) {
    }
    
    @Override
    public void setCurrent(final IClimateState state) {
    }
    
    @Override
    public int getArea() {
        return 0;
    }
    
    @Override
    public float getAreaModifier() {
        return 0.0f;
    }
    
    @Override
    public float getCostModifier() {
        return 0.0f;
    }
    
    @Override
    public float getSpeedModifier() {
        return 0.0f;
    }
    
    @Override
    public IClimateState getTarget() {
        return ClimateStateHelper.INSTANCE.absent();
    }
    
    @Override
    public IClimateState getCurrent() {
        return ClimateStateHelper.INSTANCE.absent();
    }
    
    @Override
    public IClimateState getDefault() {
        return ClimateStateHelper.INSTANCE.absent();
    }
    
    @Override
    public void update() {
    }
    
    @Override
    public void removeTransformer() {
    }
    
    @Override
    public IClimateHousing getHousing() {
        return null;
    }
    
    @Override
    public IClimateManipulatorBuilder createManipulator(final ClimateType type) {
        return null;
    }
    
    @Override
    public BlockPos getCoordinates() {
        return BlockPos.field_177992_a;
    }
    
    @Override
    public World getWorldObj() {
        return null;
    }
    
    static {
        INSTANCE = new FakeClimateTransformer();
    }
}
