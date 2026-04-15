// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.IStringSerializable;

public interface IWoodType extends IStringSerializable
{
    int getMetadata();
    
    float getHardness();
    
    String getPlankTexture();
    
    String getDoorLowerTexture();
    
    String getDoorUpperTexture();
    
    String getBarkTexture();
    
    String getHeartTexture();
}
