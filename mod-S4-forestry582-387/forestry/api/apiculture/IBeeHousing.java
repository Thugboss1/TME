// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.util.math.Vec3d;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import forestry.api.core.ILocatable;
import forestry.api.climate.IClimateProvider;
import forestry.api.core.IErrorLogicSource;
import forestry.api.genetics.IHousing;

public interface IBeeHousing extends IHousing, IErrorLogicSource, IClimateProvider, ILocatable
{
    Iterable<IBeeModifier> getBeeModifiers();
    
    Iterable<IBeeListener> getBeeListeners();
    
    IBeeHousingInventory getBeeInventory();
    
    IBeekeepingLogic getBeekeepingLogic();
    
    int getBlockLightValue();
    
    boolean canBlockSeeTheSky();
    
    boolean isRaining();
    
    @Nullable
    GameProfile getOwner();
    
    Vec3d getBeeFXCoordinates();
}
