// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.genetics.fruits;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import net.minecraft.util.ResourceLocation;

public enum FruitSprite
{
    TINY, 
    SMALL, 
    AVERAGE, 
    LARGE, 
    LARGER, 
    PEAR;
    
    public static final FruitSprite[] VALUES;
    protected boolean isRegistered;
    private final ResourceLocation location;
    
    private FruitSprite() {
        this.location = new ResourceLocation("extratrees", "blocks/fruit/" + this.name().toLowerCase(Locale.ENGLISH));
    }
    
    public ResourceLocation getLocation() {
        return this.location;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites() {
        if (!this.isRegistered) {
            final TextureMap map = Minecraft.func_71410_x().func_147117_R();
            map.func_174942_a(this.location);
            this.isRegistered = true;
        }
    }
    
    static {
        VALUES = values();
    }
}
