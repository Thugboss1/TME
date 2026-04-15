// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.resources;

import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import java.awt.image.BufferedImage;
import net.minecraft.client.renderer.texture.DynamicTexture;

public class SelfcleaningDynamicTexture extends DynamicTexture
{
    public SelfcleaningDynamicTexture(final BufferedImage bufferedImage) {
        super(bufferedImage);
    }
    
    public void func_110564_a() {
        super.func_110564_a();
        clearTextureData(this);
    }
    
    private static void clearTextureData(final DynamicTexture texture) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)DynamicTexture.class, "field_110566_b");
            f.set(texture, new int[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
