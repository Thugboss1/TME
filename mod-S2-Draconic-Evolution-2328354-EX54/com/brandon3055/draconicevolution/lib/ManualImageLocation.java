// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.ResourceLocation;

public class ManualImageLocation extends ResourceLocation
{
    private int width;
    private int height;
    
    public ManualImageLocation(final String texturePath, final int width, final int height) {
        super(ResourceHelperDE.RESOURCE_PREFIX, "textures/gui/manualimages/" + texturePath);
        this.width = width;
        this.height = height;
    }
    
    public void bind() {
        ResourceHelperDE.bindTexture(this);
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
}
