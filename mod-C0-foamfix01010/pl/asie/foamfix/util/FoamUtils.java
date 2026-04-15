// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.util;

import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import java.lang.invoke.MethodHandle;

public final class FoamUtils
{
    public static final MethodHandle PMW_GET_PARENT;
    public static final MethodHandle MLR_GET_TEXTURES;
    public static final MethodHandle ML_LOAD_BLOCK;
    
    private FoamUtils() {
    }
    
    static {
        MethodHandle MLR_GET_TEXTURES_TMP = null;
        try {
            final Class k = Class.forName("net.minecraftforge.client.model.ModelLoaderRegistry");
            MLR_GET_TEXTURES_TMP = MethodHandleHelper.findMethod(k, "getTextures", "getTextures", (Class<?>[])new Class[0]);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        MLR_GET_TEXTURES = MLR_GET_TEXTURES_TMP;
        MethodHandle PMW_GET_PARENT_TMP = null;
        try {
            final Class i = Class.forName("net.minecraftforge.client.model.PerspectiveMapWrapper");
            PMW_GET_PARENT_TMP = MethodHandleHelper.findFieldGetter(i, "parent");
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        PMW_GET_PARENT = PMW_GET_PARENT_TMP;
        MethodHandle ML_LOAD_BLOCK_TMP = null;
        try {
            final Class j = Class.forName("net.minecraft.client.renderer.block.model.ModelBakery");
            ML_LOAD_BLOCK_TMP = MethodHandleHelper.findMethod(j, "loadBlock", "loadBlock", BlockStateMapper.class, Block.class, ResourceLocation.class);
        }
        catch (final Exception e3) {
            e3.printStackTrace();
        }
        ML_LOAD_BLOCK = ML_LOAD_BLOCK_TMP;
    }
}
