// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.blocks;

import java.util.Locale;
import net.minecraft.client.renderer.texture.TextureMap;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.List;
import net.minecraft.util.IStringSerializable;

public enum EnumFarmBlockType implements IStringSerializable
{
    PLAIN, 
    BAND, 
    GEARBOX, 
    HATCH, 
    VALVE, 
    CONTROL;
    
    public static final EnumFarmBlockType[] VALUES;
    private static final int TYPE_PLAIN = 0;
    private static final int TYPE_REVERSE = 1;
    private static final int TYPE_TOP = 2;
    private static final int TYPE_BAND = 3;
    private static final int TYPE_GEARS = 4;
    private static final int TYPE_HATCH = 5;
    private static final int TYPE_VALVE = 6;
    private static final int TYPE_CONTROL = 7;
    @SideOnly(Side.CLIENT)
    private static List<TextureAtlasSprite> sprites;
    
    @SideOnly(Side.CLIENT)
    public static void registerSprites() {
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        EnumFarmBlockType.sprites = Arrays.asList(map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/plain")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/reverse")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/top")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/band")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/gears")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/hatch")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/valve")), map.func_174942_a(new ResourceLocation("forestry", "blocks/farm/control")));
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getSprite(final EnumFarmBlockType type, final int side) {
        switch (type) {
            case PLAIN: {
                if (side == 2) {
                    return EnumFarmBlockType.sprites.get(1);
                }
                if (side == 0 || side == 1) {
                    return EnumFarmBlockType.sprites.get(2);
                }
                return EnumFarmBlockType.sprites.get(0);
            }
            case BAND: {
                return EnumFarmBlockType.sprites.get(3);
            }
            case GEARBOX: {
                return EnumFarmBlockType.sprites.get(4);
            }
            case HATCH: {
                return EnumFarmBlockType.sprites.get(5);
            }
            case VALVE: {
                return EnumFarmBlockType.sprites.get(6);
            }
            case CONTROL: {
                return EnumFarmBlockType.sprites.get(7);
            }
            default: {
                return EnumFarmBlockType.sprites.get(0);
            }
        }
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }
    
    static {
        VALUES = values();
    }
}
