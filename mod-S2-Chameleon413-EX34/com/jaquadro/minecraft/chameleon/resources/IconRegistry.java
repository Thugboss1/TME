// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources;

import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class IconRegistry
{
    private final Set<ResourceLocation> resources;
    private final Map<ResourceLocation, TextureAtlasSprite> icons;
    
    public IconRegistry() {
        this.resources = new HashSet<ResourceLocation>();
        this.icons = new HashMap<ResourceLocation, TextureAtlasSprite>();
    }
    
    public void registerIcon(final ResourceLocation location) {
        if (location != null && !this.resources.contains(location)) {
            this.resources.add(location);
        }
    }
    
    public TextureAtlasSprite getIcon(final ResourceLocation location) {
        if (location == null) {
            return null;
        }
        final TextureAtlasSprite icon = this.icons.get(location);
        if (icon != null) {
            return icon;
        }
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString());
    }
    
    public void loadIcons(final TextureMap iconRegistry) {
        for (final ResourceLocation resourcelocation : this.resources) {
            final TextureAtlasSprite textureatlassprite = iconRegistry.func_174942_a(resourcelocation);
            this.icons.put(resourcelocation, textureatlassprite);
        }
    }
}
