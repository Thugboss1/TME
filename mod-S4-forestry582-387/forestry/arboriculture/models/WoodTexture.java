// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class WoodTexture
{
    private WoodTexture() {
    }
    
    abstract ImmutableMap<String, String> getLocations(final String p0);
    
    static class SimpleTexture extends WoodTexture
    {
        private final ImmutableMap<String, String> locations;
        
        public SimpleTexture(final ImmutableMap<String, String> locations) {
            super(null);
            this.locations = locations;
        }
        
        @Override
        ImmutableMap<String, String> getLocations(final String kindName) {
            return this.locations;
        }
    }
    
    static class TextureMap extends WoodTexture
    {
        private final ImmutableMap<String, SimpleTexture> textures;
        
        public TextureMap(final ImmutableMap<String, SimpleTexture> textures) {
            super(null);
            this.textures = textures;
        }
        
        @Override
        ImmutableMap<String, String> getLocations(final String kindName) {
            final SimpleTexture texture = (SimpleTexture)this.textures.get((Object)kindName);
            if (texture == null) {
                return (ImmutableMap<String, String>)ImmutableMap.of();
            }
            return texture.getLocations(kindName);
        }
    }
}
