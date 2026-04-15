// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import java.util.HashMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResourceManager;
import net.minecraftforge.client.model.IModel;
import net.minecraftforge.common.model.IModelState;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.client.resources.IResourceManagerReloadListener;

public class ModelUtils implements IResourceManagerReloadListener
{
    public static Map<IBlockState, List<BakedQuad>> quadCache;
    public static Map<ResourceLocation, IBakedModel> bakedModelCache;
    
    public static List<BakedQuad> getModelQuads(final IBlockState state) {
        if (!ModelUtils.quadCache.containsKey(state)) {
            final IBakedModel blockModel = Minecraft.func_71410_x().func_175602_ab().func_184389_a(state);
            final List<BakedQuad> listQuads = new ArrayList<BakedQuad>();
            if (blockModel instanceof OBJModel.OBJBakedModel) {
                listQuads.addAll(blockModel.func_188616_a(state, (EnumFacing)null, 0L));
            }
            else {
                for (final EnumFacing face : EnumFacing.field_82609_l) {
                    listQuads.addAll(blockModel.func_188616_a(state, face, 0L));
                }
            }
            ModelUtils.quadCache.put(state, listQuads);
        }
        if (ModelUtils.quadCache.containsKey(state)) {
            return ModelUtils.quadCache.get(state);
        }
        return new ArrayList<BakedQuad>();
    }
    
    public static void renderQuads(final List<BakedQuad> listQuads) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        int i = 0;
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        for (int j = listQuads.size(); i < j; ++i) {
            final BakedQuad bakedquad = listQuads.get(i);
            vertexbuffer.func_178981_a(bakedquad.func_178209_a());
            vertexbuffer.func_178990_f(1.0f, 1.0f, 1.0f);
            final Vec3i vec3i = bakedquad.func_178210_d().func_176730_m();
            vertexbuffer.func_178975_e((float)vec3i.func_177958_n(), (float)vec3i.func_177956_o(), (float)vec3i.func_177952_p());
        }
        tessellator.func_78381_a();
    }
    
    public static void renderQuadsRGB(final List<BakedQuad> listQuads, final float r, final float g, final float b) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (int i = 0, j = listQuads.size(); i < j; ++i) {
            final BakedQuad bakedquad = listQuads.get(i);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            vertexbuffer.func_178981_a(bakedquad.func_178209_a());
            vertexbuffer.func_178990_f(r, g, b);
            final Vec3i vec3i = bakedquad.func_178210_d().func_176730_m();
            vertexbuffer.func_178975_e((float)vec3i.func_177958_n(), (float)vec3i.func_177956_o(), (float)vec3i.func_177952_p());
            tessellator.func_78381_a();
        }
    }
    
    public static void renderQuadsARGB(final List<BakedQuad> listQuads, final int ARGB_Hex) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (int i = 0, j = listQuads.size(); i < j; ++i) {
            final BakedQuad bakedquad = listQuads.get(i);
            vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
            vertexbuffer.func_178981_a(bakedquad.func_178209_a());
            vertexbuffer.func_178968_d(ARGB_Hex);
            final Vec3i vec3i = bakedquad.func_178210_d().func_176730_m();
            vertexbuffer.func_178975_e((float)vec3i.func_177958_n(), (float)vec3i.func_177956_o(), (float)vec3i.func_177952_p());
            tessellator.func_78381_a();
        }
    }
    
    public static IBakedModel loadBakedModel(final ResourceLocation modelLocation) {
        if (!ModelUtils.bakedModelCache.containsKey(modelLocation)) {
            try {
                final IModel model = ModelLoaderRegistry.getModel(modelLocation);
                final IBakedModel bakedModel = model.bake((IModelState)TRSRTransformation.identity(), DefaultVertexFormats.field_176599_b, input -> Minecraft.func_71410_x().func_147117_R().func_110572_b(input.toString()));
                ModelUtils.bakedModelCache.put(modelLocation, bakedModel);
            }
            catch (final Exception e) {
                LogHelperBC.fatalErrorMessage("Error at ModelUtils.loadBakedModel, Resource: " + modelLocation.toString());
                throw new RuntimeException(e);
            }
        }
        return ModelUtils.bakedModelCache.get(modelLocation);
    }
    
    public void func_110549_a(final IResourceManager resourceManager) {
        ModelUtils.quadCache.clear();
        ModelUtils.bakedModelCache.clear();
    }
    
    static {
        ModelUtils.quadCache = new HashMap<IBlockState, List<BakedQuad>>();
        ModelUtils.bakedModelCache = new HashMap<ResourceLocation, IBakedModel>();
    }
}
