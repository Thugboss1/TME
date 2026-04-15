// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;

public enum TextureFXManager
{
    INSTANCE;
    
    private Map<String, TextureAtlasSprite> iconMap;
    
    private TextureFXManager() {
        this.iconMap = Maps.newHashMap();
    }
    
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    public void registerIcon(final String path, final TextureAtlasSprite sprite) {
        if (!this.iconMap.containsKey(path)) {
            this.iconMap.put(path, sprite);
        }
    }
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent event) {
        for (final TextureAtlasSprite s : this.iconMap.values()) {
            if (s instanceof TextureSpriteCustom) {
                ((TextureSpriteCustom)s).resetFX((event instanceof TextureStitchEvent.Pre) ? 0 : ((event instanceof TextureStitchEvent.Post) ? 1 : 2));
            }
        }
        event.getMap().field_94252_e.putAll(this.iconMap);
    }
}
