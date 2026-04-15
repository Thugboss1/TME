// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

@SideOnly(Side.CLIENT)
public class UnlistedSpriteProperty extends UnlistedPropertyBase<TextureAtlasSprite>
{
    public UnlistedSpriteProperty(final String name) {
        super(name);
    }
    
    public Class<TextureAtlasSprite> getType() {
        return TextureAtlasSprite.class;
    }
    
    public String valueToString(final TextureAtlasSprite value) {
        return value.toString();
    }
}
