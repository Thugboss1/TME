// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import net.minecraftforge.client.model.pipeline.ForgeBlockModelRenderer;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.Minecraft;
import org.lwjgl.util.Color;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.pipeline.BlockInfo;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.EntityRenderer;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import com.creativemd.creativecore.client.mods.optifine.OptifineHelper;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.client.model.pipeline.VertexLighterFlat;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.VertexLighterSmoothAo;
import net.minecraftforge.client.model.pipeline.VertexBufferConsumer;
import net.minecraftforge.common.ForgeModContainer;
import com.creativemd.creativecore.client.rendering.RenderBox;
import java.util.BitSet;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import java.lang.reflect.InvocationTargetException;
import net.minecraft.client.renderer.block.model.BakedQuad;
import com.creativemd.creativecore.common.utils.type.SingletonList;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.BlockModelRenderer;

public class CreativeModelPipeline
{
    public static BlockModelRenderer renderer;
    private static BlockColors blockColors;
    private static Class ambientOcclusionFaceClass;
    private static Constructor ambientOcclusionFaceClassConstructor;
    private static Method renderQuadsSmoothMethod;
    private static Method renderQuadsFlatMethod;
    private static Field vertexColorMultiplierField;
    private static Field lighterFlatField;
    private static Field lighterSmoothField;
    private static Field wrFlatField;
    private static Field wrSmoothField;
    private static Method setBufferMethod;
    private static Field blockInfoField;
    private static Field fullBlockInfoField;
    public static ThreadLocal<SingletonList<BakedQuad>> singletonList;
    
    public static Object createAmbientOcclusionFace() {
        try {
            return CreativeModelPipeline.ambientOcclusionFaceClassConstructor.newInstance(CreativeModelPipeline.renderer);
        }
        catch (final InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
            throw new RuntimeException("Could not create ambient occlusion face!");
        }
    }
    
    public static void renderBlockFaceSmooth(final IBlockAccess world, final IBlockState state, final BlockPos pos, final BufferBuilder buffer, final BlockRenderLayer layer, final List<BakedQuad> quads, final float[] afloat, final EnumFacing facing, final BitSet set, final Object ambientOcclusionFace, final RenderBox cube) {
        try {
            final SingletonList<BakedQuad> list = CreativeModelPipeline.singletonList.get();
            if (ForgeModContainer.forgeLightPipelineEnabled) {
                final ThreadLocal<VertexBufferConsumer> wrSmooth = (ThreadLocal<VertexBufferConsumer>)CreativeModelPipeline.wrSmoothField.get(CreativeModelPipeline.renderer);
                final ThreadLocal<VertexLighterSmoothAo> lighterSmooth = (ThreadLocal<VertexLighterSmoothAo>)CreativeModelPipeline.lighterSmoothField.get(CreativeModelPipeline.renderer);
                VertexBufferConsumer newCons = wrSmooth.get();
                if (CreativeModelPipeline.setBufferMethod == null) {
                    newCons = new VertexBufferConsumer(buffer);
                    wrSmooth.set(newCons);
                }
                else {
                    CreativeModelPipeline.setBufferMethod.invoke(newCons, buffer);
                }
                lighterSmooth.get().setParent((IVertexConsumer)newCons);
                wrSmooth.get().setOffset(pos);
                final VertexLighterSmoothAo lighter = lighterSmooth.get();
                lighter.setWorld(world);
                lighter.setState(state);
                lighter.setBlockPos(pos);
                lighter.updateBlockInfo();
                CreativeModelPipeline.fullBlockInfoField.setBoolean(CreativeModelPipeline.blockInfoField.get(lighter), false);
                for (int i = 0; i < quads.size(); ++i) {
                    quads.get(i).pipe((IVertexConsumer)lighter);
                    overwriteColor(world, state, pos, buffer, layer, quads.get(i), cube, null, (VertexLighterFlat)lighter);
                }
            }
            else {
                for (int j = 0; j < quads.size(); ++j) {
                    final SingletonList<BakedQuad> singleQuad = (quads instanceof SingletonList) ? ((SingletonList)quads) : list.setElement(quads.get(j));
                    if (FMLClientHandler.instance().hasOptifine()) {
                        CreativeModelPipeline.renderQuadsSmoothMethod.invoke(CreativeModelPipeline.renderer, world, state, pos, buffer, singleQuad, ambientOcclusionFace);
                    }
                    else {
                        CreativeModelPipeline.renderQuadsSmoothMethod.invoke(CreativeModelPipeline.renderer, world, state, pos, buffer, singleQuad, afloat, set, ambientOcclusionFace);
                    }
                    overwriteColor(world, state, pos, buffer, layer, singleQuad.get(0), cube, ambientOcclusionFace, null);
                }
            }
            list.setElement(null);
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    public static void renderBlockFaceFlat(final IBlockAccess world, final IBlockState state, final BlockPos pos, final BufferBuilder buffer, final BlockRenderLayer layer, final List<BakedQuad> quads, final EnumFacing facing, final BitSet set, final RenderBox cube, final Object renderEnv) {
        final int light = state.func_185889_a(world, pos.func_177972_a(facing));
        try {
            if (ForgeModContainer.forgeLightPipelineEnabled) {
                final ThreadLocal<VertexBufferConsumer> wrFlat = (ThreadLocal<VertexBufferConsumer>)CreativeModelPipeline.wrFlatField.get(CreativeModelPipeline.renderer);
                final ThreadLocal<VertexLighterFlat> lighterFlat = (ThreadLocal<VertexLighterFlat>)CreativeModelPipeline.lighterFlatField.get(CreativeModelPipeline.renderer);
                VertexBufferConsumer newCons = wrFlat.get();
                if (CreativeModelPipeline.setBufferMethod == null) {
                    newCons = new VertexBufferConsumer(buffer);
                    wrFlat.set(newCons);
                }
                else {
                    CreativeModelPipeline.setBufferMethod.invoke(newCons, buffer);
                }
                lighterFlat.get().setParent((IVertexConsumer)newCons);
                wrFlat.get().setOffset(pos);
                final VertexLighterFlat lighter = lighterFlat.get();
                lighter.setWorld(world);
                lighter.setState(state);
                lighter.setBlockPos(pos);
                lighter.updateBlockInfo();
                CreativeModelPipeline.fullBlockInfoField.setBoolean(CreativeModelPipeline.blockInfoField.get(lighter), false);
                for (int i = 0; i < quads.size(); ++i) {
                    quads.get(i).pipe((IVertexConsumer)lighter);
                    overwriteColor(world, state, pos, buffer, layer, quads.get(i), cube, null, null);
                }
            }
            else {
                for (int j = 0; j < quads.size(); ++j) {
                    final SingletonList<BakedQuad> list = CreativeModelPipeline.singletonList.get();
                    final List<BakedQuad> singleQuad = (quads instanceof SingletonList) ? quads : list.setElement(quads.get(j));
                    if (FMLClientHandler.instance().hasOptifine()) {
                        CreativeModelPipeline.renderQuadsFlatMethod.invoke(CreativeModelPipeline.renderer, world, state, pos, light, false, buffer, singleQuad, renderEnv);
                    }
                    else {
                        CreativeModelPipeline.renderQuadsFlatMethod.invoke(CreativeModelPipeline.renderer, world, state, pos, light, false, buffer, singleQuad, set);
                    }
                    overwriteColor(world, state, pos, buffer, layer, singleQuad.get(0), cube, null, null);
                    list.setElement(null);
                }
            }
        }
        catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
            e.printStackTrace();
        }
    }
    
    public static void overwriteColor(final IBlockAccess world, final IBlockState state, final BlockPos pos, final BufferBuilder buffer, final BlockRenderLayer layer, final BakedQuad quad, final RenderBox cube, Object ambientOcclusionFace, final VertexLighterFlat lighter) {
        if (FMLClientHandler.instance().hasOptifine() && ambientOcclusionFace != null) {
            ambientOcclusionFace = OptifineHelper.getAoFace(ambientOcclusionFace);
        }
        float[] vertexColorMultiplier = null;
        try {
            vertexColorMultiplier = (float[])((ambientOcclusionFace != null) ? CreativeModelPipeline.vertexColorMultiplierField.get(ambientOcclusionFace) : null);
        }
        catch (final IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }
        final VertexFormat format = buffer.func_178973_g();
        int tint = quad.func_178211_c();
        int multiplier = -1;
        if (OptifineHelper.isActive()) {
            multiplier = OptifineHelper.getColorMultiplier(quad, state, world, pos);
            if (multiplier != -1) {
                tint = 0;
            }
        }
        if (tint != -1 && (cube.color == -1 || ColorUtils.isWhite(cube.color))) {
            if (multiplier == -1) {
                multiplier = CreativeModelPipeline.blockColors.func_186724_a(state, world, pos, tint);
            }
            final Color tempColor = ColorUtils.IntToRGBA(multiplier);
            if (cube.color != -1) {
                tempColor.setAlpha(ColorUtils.getAlpha(cube.color));
            }
            else {
                tempColor.setAlpha(255);
            }
            multiplier = ColorUtils.RGBAToInt(tempColor);
        }
        else {
            if (layer == BlockRenderLayer.CUTOUT_MIPPED && state.func_177230_c().func_180664_k() != BlockRenderLayer.CUTOUT_MIPPED) {
                tint = 0;
            }
            if (layer != BlockRenderLayer.CUTOUT_MIPPED || state.func_177230_c().canRenderInLayer(state, BlockRenderLayer.CUTOUT)) {
                tint = 0;
            }
            multiplier = cube.color;
            if (EntityRenderer.field_78517_a) {
                multiplier = TextureUtil.func_177054_c(multiplier);
            }
        }
        if (tint != -1 && cube.color != -1) {
            float r = (multiplier >> 16 & 0xFF) / 255.0f;
            float g = (multiplier >> 8 & 0xFF) / 255.0f;
            float b = (multiplier & 0xFF) / 255.0f;
            final int a = ColorUtils.getAlpha(multiplier);
            if (vertexColorMultiplier != null || lighter != null) {
                if (ForgeModContainer.forgeLightPipelineEnabled) {
                    try {
                        final BlockInfo info = (BlockInfo)CreativeModelPipeline.blockInfoField.get(lighter);
                        final int oldMultiplier = info.getColorMultiplier(quad.func_178211_c());
                        for (int i = 1; i <= 4; ++i) {
                            final int exisiting = BufferBuilderUtils.get(buffer, buffer.func_78909_a(i));
                            float ao = (ColorUtils.getRed(oldMultiplier) > 0) ? (ColorUtils.getRed(exisiting) / (float)ColorUtils.getRed(oldMultiplier)) : ((ColorUtils.getGreen(oldMultiplier) > 0) ? (ColorUtils.getGreen(exisiting) / (float)ColorUtils.getGreen(oldMultiplier)) : (ColorUtils.getBlue(exisiting) / (float)ColorUtils.getBlue(oldMultiplier)));
                            if (!Float.isFinite(ao)) {
                                ao = 1.0f;
                            }
                            buffer.putColorRGBA(buffer.func_78909_a(i), (int)(r * ao * 255.0f), (int)(g * ao * 255.0f), (int)(b * ao * 255.0f), a);
                        }
                    }
                    catch (final IllegalArgumentException | IllegalAccessException e2) {
                        e2.printStackTrace();
                    }
                }
                else {
                    buffer.putColorRGBA(buffer.func_78909_a(4), (int)(vertexColorMultiplier[0] * r * 255.0f), (int)(vertexColorMultiplier[0] * g * 255.0f), (int)(vertexColorMultiplier[0] * b * 255.0f), a);
                    buffer.putColorRGBA(buffer.func_78909_a(3), (int)(vertexColorMultiplier[1] * r * 255.0f), (int)(vertexColorMultiplier[1] * g * 255.0f), (int)(vertexColorMultiplier[1] * b * 255.0f), a);
                    buffer.putColorRGBA(buffer.func_78909_a(2), (int)(vertexColorMultiplier[2] * r * 255.0f), (int)(vertexColorMultiplier[2] * g * 255.0f), (int)(vertexColorMultiplier[2] * b * 255.0f), a);
                    buffer.putColorRGBA(buffer.func_78909_a(1), (int)(vertexColorMultiplier[3] * r * 255.0f), (int)(vertexColorMultiplier[3] * g * 255.0f), (int)(vertexColorMultiplier[3] * b * 255.0f), a);
                }
            }
            else {
                if (quad.shouldApplyDiffuseLighting()) {
                    final float diffuse = LightUtil.diffuseLight(quad.func_178210_d());
                    r *= diffuse;
                    g *= diffuse;
                    b *= diffuse;
                }
                buffer.putColorRGBA(buffer.func_78909_a(4), (int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), a);
                buffer.putColorRGBA(buffer.func_78909_a(3), (int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), a);
                buffer.putColorRGBA(buffer.func_78909_a(2), (int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), a);
                buffer.putColorRGBA(buffer.func_78909_a(1), (int)(r * 255.0f), (int)(g * 255.0f), (int)(b * 255.0f), a);
            }
        }
    }
    
    static {
        try {
            CreativeModelPipeline.renderer = Minecraft.func_71410_x().func_175602_ab().func_175019_b();
            CreativeModelPipeline.blockColors = Minecraft.func_71410_x().func_184125_al();
            for (final Class<?> clazz : BlockModelRenderer.class.getDeclaredClasses()) {
                if (clazz.getName().equals("net.minecraft.client.renderer.BlockModelRenderer$AmbientOcclusionFace")) {
                    CreativeModelPipeline.ambientOcclusionFaceClass = clazz;
                    break;
                }
            }
            CreativeModelPipeline.ambientOcclusionFaceClassConstructor = ReflectionHelper.findConstructor(CreativeModelPipeline.ambientOcclusionFaceClass, new Class[] { BlockModelRenderer.class });
            CreativeModelPipeline.vertexColorMultiplierField = ReflectionHelper.findField(CreativeModelPipeline.ambientOcclusionFaceClass, new String[] { "vertexColorMultiplier", "field_178206_b" });
            if (FMLClientHandler.instance().hasOptifine()) {
                CreativeModelPipeline.renderQuadsSmoothMethod = ReflectionHelper.findMethod((Class)BlockModelRenderer.class, "renderQuadsSmooth", "renderQuadsSmooth", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class, BufferBuilder.class, List.class, OptifineHelper.renderEnvClass });
                CreativeModelPipeline.renderQuadsFlatMethod = ReflectionHelper.findMethod((Class)BlockModelRenderer.class, "renderQuadsFlat", "renderQuadsFlat", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class, Integer.TYPE, Boolean.TYPE, BufferBuilder.class, List.class, OptifineHelper.renderEnvClass });
            }
            else {
                CreativeModelPipeline.renderQuadsSmoothMethod = ReflectionHelper.findMethod((Class)BlockModelRenderer.class, "renderQuadsSmooth", "func_187492_a", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class, BufferBuilder.class, List.class, float[].class, BitSet.class, CreativeModelPipeline.ambientOcclusionFaceClass });
                CreativeModelPipeline.renderQuadsFlatMethod = ReflectionHelper.findMethod((Class)BlockModelRenderer.class, "renderQuadsFlat", "func_187496_a", new Class[] { IBlockAccess.class, IBlockState.class, BlockPos.class, Integer.TYPE, Boolean.TYPE, BufferBuilder.class, List.class, BitSet.class });
            }
            CreativeModelPipeline.lighterFlatField = ReflectionHelper.findField((Class)ForgeBlockModelRenderer.class, new String[] { "lighterFlat" });
            CreativeModelPipeline.lighterSmoothField = ReflectionHelper.findField((Class)ForgeBlockModelRenderer.class, new String[] { "lighterSmooth" });
            CreativeModelPipeline.wrFlatField = ReflectionHelper.findField((Class)ForgeBlockModelRenderer.class, new String[] { "wrFlat", "consumerFlat" });
            CreativeModelPipeline.wrSmoothField = ReflectionHelper.findField((Class)ForgeBlockModelRenderer.class, new String[] { "wrSmooth", "consumerSmooth" });
            try {
                CreativeModelPipeline.setBufferMethod = ReflectionHelper.findMethod((Class)VertexBufferConsumer.class, "setBuffer", "setBuffer", new Class[] { BufferBuilder.class });
            }
            catch (final ReflectionHelper.UnableToFindMethodException e) {
                CreativeModelPipeline.setBufferMethod = null;
            }
            CreativeModelPipeline.blockInfoField = ReflectionHelper.findField((Class)VertexLighterFlat.class, new String[] { "blockInfo" });
            CreativeModelPipeline.fullBlockInfoField = ReflectionHelper.findField((Class)BlockInfo.class, new String[] { "full" });
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        CreativeModelPipeline.singletonList = ThreadLocal.withInitial(() -> new SingletonList(null));
    }
}
