// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.init;

import cofh.core.init.CoreProps;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class TDTextures
{
    private static TextureMap textureMap;
    private static String CB_POSTFIX;
    private static final String BLOCKS_ = "thermaldynamics:blocks/";
    private static final String DUCT_ATTACHMENT_ = "thermaldynamics:blocks/duct/attachment/";
    private static final String SERVO_ = "thermaldynamics:blocks/duct/attachment/servo/servo_base_";
    private static final String RETRIEVER_ = "thermaldynamics:blocks/duct/attachment/retriever/retriever_base_";
    private static final String FILTER_ = "thermaldynamics:blocks/duct/attachment/filter/filter_";
    public static TextureAtlasSprite[][] SERVO_BASE;
    public static TextureAtlasSprite SERVO_BASE_0_0;
    public static TextureAtlasSprite SERVO_BASE_0_1;
    public static TextureAtlasSprite SERVO_BASE_0_2;
    public static TextureAtlasSprite SERVO_BASE_0_3;
    public static TextureAtlasSprite SERVO_BASE_0_4;
    public static TextureAtlasSprite SERVO_BASE_1_0;
    public static TextureAtlasSprite SERVO_BASE_1_1;
    public static TextureAtlasSprite SERVO_BASE_1_2;
    public static TextureAtlasSprite SERVO_BASE_1_3;
    public static TextureAtlasSprite SERVO_BASE_1_4;
    public static TextureAtlasSprite[][] RETRIEVER_BASE;
    public static TextureAtlasSprite RETRIEVER_BASE_0_0;
    public static TextureAtlasSprite RETRIEVER_BASE_0_1;
    public static TextureAtlasSprite RETRIEVER_BASE_0_2;
    public static TextureAtlasSprite RETRIEVER_BASE_0_3;
    public static TextureAtlasSprite RETRIEVER_BASE_0_4;
    public static TextureAtlasSprite RETRIEVER_BASE_1_0;
    public static TextureAtlasSprite RETRIEVER_BASE_1_1;
    public static TextureAtlasSprite RETRIEVER_BASE_1_2;
    public static TextureAtlasSprite RETRIEVER_BASE_1_3;
    public static TextureAtlasSprite RETRIEVER_BASE_1_4;
    public static TextureAtlasSprite[] FILTER_BASE;
    public static TextureAtlasSprite FILTER_BASE_0;
    public static TextureAtlasSprite FILTER_BASE_1;
    public static TextureAtlasSprite FILTER_BASE_2;
    public static TextureAtlasSprite FILTER_BASE_3;
    public static TextureAtlasSprite FILTER_BASE_4;
    public static TextureAtlasSprite SIGNALLER;
    public static TextureAtlasSprite COVER_SIDE;
    public static TextureAtlasSprite SIDE_DUCTS;
    
    private TDTextures() {
    }
    
    public static void registerTextures(final TextureMap map) {
        TDTextures.textureMap = map;
        TDTextures.SERVO_BASE_0_0 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_0_0");
        TDTextures.SERVO_BASE_0_1 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_0_1");
        TDTextures.SERVO_BASE_0_2 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_0_2");
        TDTextures.SERVO_BASE_0_3 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_0_3");
        TDTextures.SERVO_BASE_0_4 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_0_4");
        TDTextures.SERVO_BASE_1_0 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_1_0");
        TDTextures.SERVO_BASE_1_1 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_1_1");
        TDTextures.SERVO_BASE_1_2 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_1_2");
        TDTextures.SERVO_BASE_1_3 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_1_3");
        TDTextures.SERVO_BASE_1_4 = register("thermaldynamics:blocks/duct/attachment/servo/servo_base_1_4");
        TDTextures.RETRIEVER_BASE_0_0 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_0_0");
        TDTextures.RETRIEVER_BASE_0_1 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_0_1");
        TDTextures.RETRIEVER_BASE_0_2 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_0_2");
        TDTextures.RETRIEVER_BASE_0_3 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_0_3");
        TDTextures.RETRIEVER_BASE_0_4 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_0_4");
        TDTextures.RETRIEVER_BASE_1_0 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_1_0");
        TDTextures.RETRIEVER_BASE_1_1 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_1_1");
        TDTextures.RETRIEVER_BASE_1_2 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_1_2");
        TDTextures.RETRIEVER_BASE_1_3 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_1_3");
        TDTextures.RETRIEVER_BASE_1_4 = register("thermaldynamics:blocks/duct/attachment/retriever/retriever_base_1_4");
        TDTextures.FILTER_BASE_0 = register("thermaldynamics:blocks/duct/attachment/filter/filter_0");
        TDTextures.FILTER_BASE_1 = register("thermaldynamics:blocks/duct/attachment/filter/filter_1");
        TDTextures.FILTER_BASE_2 = register("thermaldynamics:blocks/duct/attachment/filter/filter_2");
        TDTextures.FILTER_BASE_3 = register("thermaldynamics:blocks/duct/attachment/filter/filter_3");
        TDTextures.FILTER_BASE_4 = register("thermaldynamics:blocks/duct/attachment/filter/filter_4");
        TDTextures.SIGNALLER = register("thermaldynamics:blocks/duct/attachment/signallers/signaller");
        TDTextures.COVER_SIDE = register("thermaldynamics:blocks/duct/attachment/cover/cover_side");
        TDTextures.SIDE_DUCTS = register("thermaldynamics:blocks/duct/side_ducts");
        TDTextures.SERVO_BASE = new TextureAtlasSprite[][] { { TDTextures.SERVO_BASE_0_0, TDTextures.SERVO_BASE_0_1, TDTextures.SERVO_BASE_0_2, TDTextures.SERVO_BASE_0_3, TDTextures.SERVO_BASE_0_4 }, { TDTextures.SERVO_BASE_1_0, TDTextures.SERVO_BASE_1_1, TDTextures.SERVO_BASE_1_2, TDTextures.SERVO_BASE_1_3, TDTextures.SERVO_BASE_1_4 } };
        TDTextures.RETRIEVER_BASE = new TextureAtlasSprite[][] { { TDTextures.RETRIEVER_BASE_0_0, TDTextures.RETRIEVER_BASE_0_1, TDTextures.RETRIEVER_BASE_0_2, TDTextures.RETRIEVER_BASE_0_3, TDTextures.RETRIEVER_BASE_0_4 }, { TDTextures.RETRIEVER_BASE_1_0, TDTextures.RETRIEVER_BASE_1_1, TDTextures.RETRIEVER_BASE_1_2, TDTextures.RETRIEVER_BASE_1_3, TDTextures.RETRIEVER_BASE_1_4 } };
        TDTextures.FILTER_BASE = new TextureAtlasSprite[] { TDTextures.FILTER_BASE_0, TDTextures.FILTER_BASE_1, TDTextures.FILTER_BASE_2, TDTextures.FILTER_BASE_3, TDTextures.FILTER_BASE_4 };
    }
    
    private static TextureAtlasSprite register(final String sprite) {
        return TDTextures.textureMap.func_174942_a(new ResourceLocation(sprite));
    }
    
    private static TextureAtlasSprite registerCB(String sprite) {
        if (CoreProps.enableColorBlindTextures) {
            sprite += TDTextures.CB_POSTFIX;
        }
        return register(sprite);
    }
    
    static {
        TDTextures.CB_POSTFIX = "_cb";
    }
}
