// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood.planks;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.IWoodType;
import binnie.design.api.IDesignMaterial;

public interface IPlankType extends IDesignMaterial
{
    String getDescription();
    
    IWoodType getWoodType();
    
    String getPlankTextureName();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite();
    
    @SideOnly(Side.CLIENT)
    void registerSprites(final TextureMap p0);
}
