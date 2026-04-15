// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.models;

import binnie.core.AbstractMod;
import binnie.botany.Botany;
import binnie.core.Binnie;
import binnie.core.resource.BinnieSprite;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.botany.api.genetics.IFlowerType;
import java.util.Map;

public class FlowerSpriteManager
{
    private static final Map<IFlowerType, FlowerSprites> flowerSprites;
    
    public static void initSprites(final IFlowerType type) {
        if (FlowerSpriteManager.flowerSprites.containsKey(type)) {
            return;
        }
        FlowerSpriteManager.flowerSprites.put(type, new FlowerSprites(type));
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getStem(final IFlowerType type, final int section, final boolean flowered) {
        final FlowerSprites flower = FlowerSpriteManager.flowerSprites.get(type);
        if (flower == null) {
            return null;
        }
        return flower.getStem(type, section, flowered);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getPetal(final IFlowerType type, final int section, final boolean flowered) {
        final FlowerSprites flower = FlowerSpriteManager.flowerSprites.get(type);
        if (flower == null) {
            return null;
        }
        return flower.getPetal(type, section, flowered);
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getVariant(final IFlowerType type, final int section, final boolean flowered) {
        final FlowerSprites flower = FlowerSpriteManager.flowerSprites.get(type);
        if (flower == null) {
            return null;
        }
        return flower.getVariant(type, section, flowered);
    }
    
    static {
        flowerSprites = new HashMap<IFlowerType, FlowerSprites>();
    }
    
    private static class FlowerSprites
    {
        private final BinnieSprite[] stem;
        private final BinnieSprite[] variant;
        private final BinnieSprite[] petal;
        private final BinnieSprite[] unflowered;
        private final int sections;
        
        public FlowerSprites(final IFlowerType type) {
            this.sections = type.getSections();
            this.stem = new BinnieSprite[this.sections];
            this.petal = new BinnieSprite[this.sections];
            this.variant = new BinnieSprite[this.sections];
            this.unflowered = new BinnieSprite[this.sections];
            for (int section = 0; section < this.sections; ++section) {
                final String suf = (section == 0) ? "" : String.valueOf(section + 1);
                final String pre = (this.sections == 1) ? "" : "double/";
                this.stem[section] = Binnie.RESOURCE.getBlockSprite(Botany.instance, "flowers/" + pre + type.toString().toLowerCase() + suf + ".0");
                this.petal[section] = Binnie.RESOURCE.getBlockSprite(Botany.instance, "flowers/" + pre + type.toString().toLowerCase() + suf + ".1");
                this.variant[section] = Binnie.RESOURCE.getBlockSprite(Botany.instance, "flowers/" + pre + type.toString().toLowerCase() + suf + ".2");
                this.unflowered[section] = Binnie.RESOURCE.getBlockSprite(Botany.instance, "flowers/" + pre + type.toString().toLowerCase() + suf + ".3");
            }
        }
        
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite getStem(final IFlowerType type, final int section, final boolean flowered) {
            return this.stem[section % this.sections].getSprite();
        }
        
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite getPetal(final IFlowerType type, final int section, final boolean flowered) {
            return (flowered ? this.petal[section % this.sections] : this.unflowered[section % this.sections]).getSprite();
        }
        
        @Nullable
        @SideOnly(Side.CLIENT)
        public TextureAtlasSprite getVariant(final IFlowerType type, final int section, final boolean flowered) {
            return flowered ? this.variant[section % this.sections].getSprite() : null;
        }
    }
}
