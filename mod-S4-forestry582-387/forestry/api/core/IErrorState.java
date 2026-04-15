// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IErrorState
{
    short getID();
    
    String getUniqueName();
    
    String getUnlocalizedDescription();
    
    String getUnlocalizedHelp();
    
    @SideOnly(Side.CLIENT)
    void registerSprite();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite();
}
