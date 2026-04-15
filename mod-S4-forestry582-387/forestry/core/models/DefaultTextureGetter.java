// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import net.minecraft.client.Minecraft;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import com.google.common.base.Function;

@SideOnly(Side.CLIENT)
public class DefaultTextureGetter implements Function<ResourceLocation, TextureAtlasSprite>
{
    public static final Function<ResourceLocation, TextureAtlasSprite> INSTANCE;
    
    public TextureAtlasSprite apply(@Nullable final ResourceLocation location) {
        Preconditions.checkNotNull((Object)location);
        return Minecraft.func_71410_x().func_147117_R().func_110572_b(location.toString());
    }
    
    static {
        INSTANCE = (Function)new DefaultTextureGetter();
    }
}
