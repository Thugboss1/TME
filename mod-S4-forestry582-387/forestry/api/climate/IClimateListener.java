// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.climate;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.ILocatable;

public interface IClimateListener extends ILocatable, IClimateProvider
{
    IClimateState getClimateState();
    
    float getExactTemperature();
    
    float getExactHumidity();
    
    @SideOnly(Side.CLIENT)
    void updateClientSide(final boolean p0);
    
    @SideOnly(Side.CLIENT)
    void setClimateState(final IClimateState p0);
    
    void syncToClient();
    
    void syncToClient(final EntityPlayerMP p0);
    
    void markLocatableDirty();
}
