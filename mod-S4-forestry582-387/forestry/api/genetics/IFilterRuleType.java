// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface IFilterRuleType extends IFilterRule
{
    void addLogic(final IFilterRule p0);
    
    boolean isContainer();
    
    String getUID();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSprite();
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getTextureMap();
}
