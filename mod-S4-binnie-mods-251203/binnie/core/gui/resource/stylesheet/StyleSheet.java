// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.stylesheet;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashMap;
import binnie.core.gui.resource.textures.Texture;
import java.util.Map;

public class StyleSheet implements IStyleSheet
{
    protected final Map<Object, Texture> textures;
    
    public StyleSheet(final Map<String, Texture> textures) {
        (this.textures = new HashMap<Object, Texture>()).putAll(textures);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean hasTexture(final Object key) {
        return this.textures.containsKey(key.toString());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Texture getTexture(final Object key) {
        return this.textures.get(key.toString());
    }
}
