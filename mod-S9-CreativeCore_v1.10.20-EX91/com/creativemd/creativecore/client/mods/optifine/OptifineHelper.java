// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.mods.optifine;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.creativemd.creativecore.CreativeCore;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.chunk.RenderChunk;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Supplier;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import java.lang.reflect.Field;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;

public class OptifineHelper
{
    private static boolean active;
    private static Minecraft mc;
    private static boolean ltInstalled;
    private static ThreadLocal<Object> renderEnv;
    private static boolean loadedOptifineReflections;
    private static Method getCustomizedQuads;
    private static Method getCustomizedModel;
    public static Class renderEnvClass;
    private static Class blockModelCustomizer;
    private static Constructor<?> renderEnvConstructor;
    private static Method resetEnv;
    private static Method getEnv;
    private static Method getAoFace;
    private static Method getColorMultiplier;
    private static Field isEmissive;
    private static Method getQuadEmissive;
    private static boolean newVersion;
    private static Method isShadersMethod;
    private static Method isRenderRegions;
    private static Field regionX;
    private static Field regionZ;
    
    private static void loadOptifineReflections() {
        try {
            OptifineHelper.loadedOptifineReflections = true;
            OptifineHelper.renderEnvClass = Class.forName("net.optifine.render.RenderEnv");
            try {
                OptifineHelper.renderEnvConstructor = OptifineHelper.renderEnvClass.getConstructor(IBlockAccess.class, IBlockState.class, BlockPos.class);
                OptifineHelper.resetEnv = ReflectionHelper.findMethod(OptifineHelper.renderEnvClass, "reset", "reset", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class });
                OptifineHelper.getEnv = ReflectionHelper.findMethod((Class)BufferBuilder.class, "getRenderEnv", "getRenderEnv", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class });
            }
            catch (final NoSuchMethodException e) {
                OptifineHelper.newVersion = true;
                OptifineHelper.renderEnvConstructor = OptifineHelper.renderEnvClass.getConstructor(IBlockState.class, BlockPos.class);
                OptifineHelper.resetEnv = ReflectionHelper.findMethod(OptifineHelper.renderEnvClass, "reset", "reset", new Class[] { IBlockState.class, BlockPos.class });
                OptifineHelper.getEnv = ReflectionHelper.findMethod((Class)BufferBuilder.class, "getRenderEnv", "getRenderEnv", new Class[] { IBlockState.class, BlockPos.class });
            }
            OptifineHelper.getAoFace = ReflectionHelper.findMethod(OptifineHelper.renderEnvClass, "getAoFace", "getAoFace", new Class[0]);
            OptifineHelper.blockModelCustomizer = Class.forName("net.optifine.model.BlockModelCustomizer");
            OptifineHelper.getCustomizedModel = ReflectionHelper.findMethod(OptifineHelper.blockModelCustomizer, "getRenderModel", "getRenderModel", new Class[] { IBakedModel.class, IBlockState.class, OptifineHelper.renderEnvClass });
            OptifineHelper.getCustomizedQuads = ReflectionHelper.findMethod(OptifineHelper.blockModelCustomizer, "getRenderQuads", "getRenderQuads", new Class[] { List.class, IBlockAccess.class, IBlockState.class, BlockPos.class, EnumFacing.class, BlockRenderLayer.class, Long.TYPE, OptifineHelper.renderEnvClass });
            final Class customColorsClass = Class.forName("net.optifine.CustomColors");
            OptifineHelper.getColorMultiplier = ReflectionHelper.findMethod(customColorsClass, "getColorMultiplier", "getColorMultiplier", new Class[] { BakedQuad.class, IBlockState.class, IBlockAccess.class, BlockPos.class, OptifineHelper.renderEnvClass });
            OptifineHelper.renderEnv = ThreadLocal.withInitial((Supplier<?>)new Supplier<Object>() {
                @Override
                public Object get() {
                    try {
                        if (OptifineHelper.newVersion) {
                            return OptifineHelper.renderEnvConstructor.newInstance(null, null);
                        }
                        return OptifineHelper.renderEnvConstructor.newInstance(null, null, null);
                    }
                    catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            final Class configClass = Class.forName("Config");
            OptifineHelper.isShadersMethod = configClass.getMethod("isShaders", (Class[])new Class[0]);
            OptifineHelper.isRenderRegions = configClass.getMethod("isRenderRegions", (Class[])new Class[0]);
            OptifineHelper.regionX = ReflectionHelper.findField((Class)RenderChunk.class, new String[] { "regionX" });
            OptifineHelper.regionZ = ReflectionHelper.findField((Class)RenderChunk.class, new String[] { "regionZ" });
            OptifineHelper.isEmissive = ReflectionHelper.findField((Class)TextureAtlasSprite.class, new String[] { "isEmissive" });
            OptifineHelper.getQuadEmissive = ReflectionHelper.findMethod((Class)BakedQuad.class, "getQuadEmissive", "getQuadEmissive", new Class[0]);
        }
        catch (final ClassNotFoundException | NoSuchMethodException | SecurityException e2) {
            OptifineHelper.active = false;
            e2.printStackTrace();
        }
    }
    
    public static IBakedModel getRenderModel(final IBakedModel model, final IBlockAccess world, final IBlockState state, final BlockPos pos) {
        if (!OptifineHelper.active) {
            return model;
        }
        try {
            return (IBakedModel)OptifineHelper.getCustomizedModel.invoke(null, model, state, getEnv(world, state, pos));
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static Object getEnv(final BufferBuilder builder, final IBlockAccess world, final IBlockState state, final BlockPos pos) {
        try {
            if (OptifineHelper.newVersion) {
                return OptifineHelper.getEnv.invoke(builder, state, pos);
            }
            return OptifineHelper.getEnv.invoke(builder, world, state, pos);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static Object getEnv(final IBlockAccess world, final IBlockState state, final BlockPos pos) {
        try {
            final Object env = OptifineHelper.renderEnv.get();
            if (OptifineHelper.newVersion) {
                OptifineHelper.resetEnv.invoke(env, state, pos);
            }
            else {
                OptifineHelper.resetEnv.invoke(env, world, state, pos);
            }
            return env;
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static List<BakedQuad> getRenderQuads(List<BakedQuad> quads, final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing facing, final BlockRenderLayer layer, final long rand) {
        if (!OptifineHelper.active || world == null || layer == null || !CreativeCore.config.useOptifineCompat) {
            return quads;
        }
        try {
            if (OptifineHelper.ltInstalled) {
                quads = (List)OptifineHelper.getCustomizedQuads.invoke(null, quads, world, state, pos, facing, layer, rand, getEnv(world, state, pos));
            }
            for (int size = quads.size(), i = 0; i < size; ++i) {
                final BakedQuad emissive = (BakedQuad)OptifineHelper.getQuadEmissive.invoke(quads.get(i), new Object[0]);
                if (emissive != null) {
                    quads.add(emissive);
                }
            }
            return quads;
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static int getColorMultiplier(final BakedQuad quad, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        try {
            return (int)OptifineHelper.getColorMultiplier.invoke(null, quad, state, world, pos, getEnv(world, state, pos));
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    
    public static Object getAoFace(final Object renderEnv) {
        try {
            return OptifineHelper.getAoFace.invoke(renderEnv, new Object[0]);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static boolean isActive() {
        return OptifineHelper.active;
    }
    
    public static boolean isShaders() {
        try {
            return (boolean)OptifineHelper.isShadersMethod.invoke(null, new Object[0]);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static boolean isRenderRegions() {
        try {
            return (boolean)OptifineHelper.isRenderRegions.invoke(null, new Object[0]);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static int getRenderChunkRegionX(final RenderChunk chunk) {
        try {
            return OptifineHelper.regionX.getInt(chunk);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    public static int getRenderChunkRegionZ(final RenderChunk chunk) {
        try {
            return OptifineHelper.regionZ.getInt(chunk);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
            return -1;
        }
    }
    
    public static boolean isEmissive(final TextureAtlasSprite sprite) {
        if (!OptifineHelper.active) {
            return false;
        }
        try {
            return OptifineHelper.isEmissive.getBoolean(sprite);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static BakedQuad getQuadEmissive(final BakedQuad quad) {
        if (!OptifineHelper.active) {
            return quad;
        }
        try {
            final BakedQuad emissive = (BakedQuad)OptifineHelper.getQuadEmissive.invoke(quad, new Object[0]);
            if (emissive != null) {
                return emissive;
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
        return quad;
    }
    
    static {
        OptifineHelper.active = FMLClientHandler.instance().hasOptifine();
        OptifineHelper.mc = Minecraft.func_71410_x();
        OptifineHelper.ltInstalled = Loader.isModLoaded("littletiles");
        OptifineHelper.loadedOptifineReflections = false;
        OptifineHelper.newVersion = false;
        OptifineHelper.isShadersMethod = null;
        OptifineHelper.isRenderRegions = null;
        if (OptifineHelper.active) {
            loadOptifineReflections();
        }
    }
}
