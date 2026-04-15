// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public enum EnumTemperature
{
    NONE("None", "habitats/ocean", 8421504), 
    ICY("Icy", "habitats/snow", 11206640), 
    COLD("Cold", "habitats/taiga", 7527927), 
    NORMAL("Normal", "habitats/plains", 16764947), 
    WARM("Warm", "habitats/jungle", 16484900), 
    HOT("Hot", "habitats/desert", 14029881), 
    HELLISH("Hellish", "habitats/nether", 8454957);
    
    public static EnumTemperature[] VALUES;
    public final String name;
    public final String iconIndex;
    public final int color;
    
    private EnumTemperature(final String name, final String iconIndex, final int color) {
        this.name = name;
        this.iconIndex = iconIndex;
        this.color = color;
    }
    
    public String getName() {
        return this.name;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getSprite() {
        return ForestryAPI.textureManager.getDefault(this.iconIndex);
    }
    
    public static EnumTemperature getFromValue(final float rawTemp) {
        if (rawTemp > 1.0f) {
            return EnumTemperature.HOT;
        }
        if (rawTemp > 0.85f) {
            return EnumTemperature.WARM;
        }
        if (rawTemp > 0.35f) {
            return EnumTemperature.NORMAL;
        }
        if (rawTemp > 0.0f) {
            return EnumTemperature.COLD;
        }
        return EnumTemperature.ICY;
    }
    
    public static EnumTemperature getFromBiome(final Biome biome) {
        if (BiomeHelper.isBiomeHellish(biome)) {
            return EnumTemperature.HELLISH;
        }
        return getFromValue(biome.func_185353_n());
    }
    
    @Deprecated
    public static EnumTemperature getFromBiome(final Biome biome, final World world, final BlockPos pos) {
        return getFromBiome(biome, pos);
    }
    
    public static EnumTemperature getFromBiome(final Biome biome, final BlockPos pos) {
        if (BiomeHelper.isBiomeHellish(biome)) {
            return EnumTemperature.HELLISH;
        }
        final float temperature = biome.func_180626_a(pos);
        return getFromValue(temperature);
    }
    
    static {
        EnumTemperature.VALUES = values();
    }
}
