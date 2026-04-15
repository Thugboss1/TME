// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.cablebus;

import java.util.Arrays;
import java.util.function.Function;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;

public class SmartCableTextures
{
    public static final ResourceLocation[] SMART_CHANNELS_TEXTURES;
    private final TextureAtlasSprite[] textures;
    
    public SmartCableTextures(final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        this.textures = Arrays.stream(SmartCableTextures.SMART_CHANNELS_TEXTURES).map((Function<? super ResourceLocation, ?>)bakedTextureGetter::apply).toArray(TextureAtlasSprite[]::new);
    }
    
    public TextureAtlasSprite getOddTextureForChannels(final int channels) {
        if (channels < 0) {
            return this.textures[0];
        }
        if (channels <= 4) {
            return this.textures[channels];
        }
        return this.textures[4];
    }
    
    public TextureAtlasSprite getEvenTextureForChannels(final int channels) {
        if (channels < 5) {
            return this.textures[5];
        }
        if (channels <= 8) {
            return this.textures[1 + channels];
        }
        return this.textures[9];
    }
    
    static {
        SMART_CHANNELS_TEXTURES = new ResourceLocation[] { new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_00"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_01"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_02"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_03"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_04"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_10"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_11"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_12"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_13"), new ResourceLocation("appliedenergistics2", "parts/cable/smart/channels_14") };
    }
}
