// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.infuse;

import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;

public final class InfuseType
{
    public String name;
    public ResourceLocation iconResource;
    public TextureAtlasSprite sprite;
    public String unlocalizedName;
    
    public InfuseType(final String s, final ResourceLocation res) {
        this.name = s;
        this.iconResource = res;
    }
    
    public void setIcon(final TextureAtlasSprite tex) {
        this.sprite = tex;
    }
    
    @Deprecated
    public InfuseType setUnlocalizedName(final String name) {
        return this.setTranslationKey(name);
    }
    
    public InfuseType setTranslationKey(final String name) {
        this.unlocalizedName = "infuse." + name;
        return this;
    }
    
    public String getLocalizedName() {
        return I18n.func_74838_a(this.unlocalizedName);
    }
}
