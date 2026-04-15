// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.integration.buildcraft;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import buildcraft.api.core.render.ISprite;

public class TASprite implements ISprite
{
    private final TextureAtlasSprite sprite;
    
    public TASprite(final TextureAtlasSprite sprite) {
        this.sprite = sprite;
    }
    
    public void bindTexture() {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
    }
    
    public double getInterpU(final double u) {
        return this.sprite.func_94214_a(u * 16.0);
    }
    
    public double getInterpV(final double v) {
        return this.sprite.func_94207_b(v * 16.0);
    }
}
