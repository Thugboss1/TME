// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.resource;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.base.Preconditions;
import binnie.core.Binnie;
import binnie.core.AbstractMod;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.core.api.gui.IBinnieSprite;

public class BinnieSprite extends BinnieResource implements IBinnieSprite
{
    @Nullable
    private TextureAtlasSprite sprite;
    
    public BinnieSprite(final AbstractMod mod, final ResourceType type, final String path) {
        this(mod.getModId(), type, path);
    }
    
    public BinnieSprite(final String modid, final ResourceType type, final String path) {
        super(modid, type, path);
        this.sprite = null;
        Binnie.RESOURCE.registerSprite(this);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        Preconditions.checkState(this.sprite != null, (Object)"Tried to get sprite before it is registered.");
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites() {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        this.sprite = textureMap.func_174942_a(this.getResourceLocation());
    }
}
