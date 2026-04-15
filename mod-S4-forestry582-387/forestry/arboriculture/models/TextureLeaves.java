// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.models;

import java.util.EnumMap;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.EnumLeafType;
import java.util.Map;

public class TextureLeaves
{
    private static final Map<EnumLeafType, TextureLeaves> leafTextures;
    private final ResourceLocation plain;
    private final ResourceLocation fancy;
    private final ResourceLocation pollinatedPlain;
    private final ResourceLocation pollinatedFancy;
    
    public static TextureLeaves get(final EnumLeafType leafType) {
        return TextureLeaves.leafTextures.get(leafType);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerAllSprites() {
        for (final TextureLeaves leafTexture : TextureLeaves.leafTextures.values()) {
            leafTexture.registerSprites();
        }
    }
    
    private TextureLeaves(final EnumLeafType enumLeafType) {
        final String ident = enumLeafType.toString().toLowerCase(Locale.ENGLISH);
        this.plain = new ResourceLocation("forestry", "blocks/leaves/" + ident + ".plain");
        this.fancy = new ResourceLocation("forestry", "blocks/leaves/" + ident + ".fancy");
        this.pollinatedPlain = new ResourceLocation("forestry", "blocks/leaves/" + ident + ".changed.plain");
        this.pollinatedFancy = new ResourceLocation("forestry", "blocks/leaves/" + ident + ".changed");
    }
    
    @SideOnly(Side.CLIENT)
    private void registerSprites() {
        final TextureMap textureMapBlocks = Minecraft.func_71410_x().func_147117_R();
        textureMapBlocks.func_174942_a(this.plain);
        textureMapBlocks.func_174942_a(this.fancy);
        textureMapBlocks.func_174942_a(this.pollinatedPlain);
        textureMapBlocks.func_174942_a(this.pollinatedFancy);
    }
    
    public ResourceLocation getSprite(final boolean pollinated, final boolean fancy) {
        if (pollinated) {
            if (fancy) {
                return this.pollinatedFancy;
            }
            return this.pollinatedPlain;
        }
        else {
            if (fancy) {
                return this.fancy;
            }
            return this.plain;
        }
    }
    
    static {
        leafTextures = new EnumMap<EnumLeafType, TextureLeaves>(EnumLeafType.class);
        for (final EnumLeafType leafType : EnumLeafType.values()) {
            TextureLeaves.leafTextures.put(leafType, new TextureLeaves(leafType));
        }
    }
}
