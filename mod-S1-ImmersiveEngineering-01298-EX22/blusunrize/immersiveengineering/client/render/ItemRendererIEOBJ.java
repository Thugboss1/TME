// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.client.renderer.GLAllocation;
import java.util.Iterator;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.VertexBufferConsumer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Collection;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.shader.ShaderCase;
import net.minecraft.client.renderer.block.model.BakedQuad;
import org.apache.commons.lang3.tuple.Pair;
import java.util.ArrayList;
import net.minecraft.client.renderer.Tessellator;
import java.util.Map;
import java.util.HashMap;
import net.minecraftforge.client.model.obj.OBJModel;
import blusunrize.immersiveengineering.api.shader.IShaderItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.client.models.IESmartObjModel;
import blusunrize.immersiveengineering.client.models.IOBJModelCallback;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;

public class ItemRendererIEOBJ extends TileEntityItemStackRenderer
{
    public static final TileEntityItemStackRenderer INSTANCE;
    private static FloatBuffer transform;
    private static final Matrix4 mat;
    
    public void func_192838_a(final ItemStack stack, float partialTicks) {
        GlStateManager.func_179089_o();
        partialTicks = ClientUtils.mc().func_184121_ak();
        if (stack.func_77973_b() instanceof IOBJModelCallback) {
            final IOBJModelCallback<ItemStack> callback = (IOBJModelCallback<ItemStack>)stack.func_77973_b();
            final World w = (IESmartObjModel.tempEntityStatic != null) ? IESmartObjModel.tempEntityStatic.field_70170_p : null;
            final IBakedModel model = ClientUtils.mc().func_175599_af().func_184393_a(stack, w, IESmartObjModel.tempEntityStatic);
            if (model instanceof IESmartObjModel) {
                GlStateManager.func_179129_p();
                ItemStack shader = ItemStack.field_190927_a;
                ShaderCase sCase = null;
                if (!stack.func_190926_b() && stack.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                    final CapabilityShader.ShaderWrapper wrapper = (CapabilityShader.ShaderWrapper)stack.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
                    if (wrapper != null) {
                        shader = wrapper.getShaderItem();
                        if (!shader.func_190926_b() && shader.func_77973_b() instanceof IShaderItem) {
                            sCase = ((IShaderItem)shader.func_77973_b()).getShaderCase(shader, stack, wrapper.getShaderType());
                        }
                    }
                }
                final IESmartObjModel obj = (IESmartObjModel)model;
                final Map<String, Boolean> visible = new HashMap<String, Boolean>(((OBJModel.OBJState)obj.getState()).getVisibilityMap());
                final Tessellator tes = Tessellator.func_178181_a();
                final BufferBuilder bb = tes.func_178180_c();
                final ItemCameraTransforms.TransformType transformType = obj.lastCameraTransform;
                final List<Pair<BakedQuad, ShaderCase.ShaderLayer>> quads = new ArrayList<Pair<BakedQuad, ShaderCase.ShaderLayer>>();
                for (final String[] groups : callback.getSpecialGroups(stack, transformType, IESmartObjModel.tempEntityStatic)) {
                    GlStateManager.func_179094_E();
                    final Matrix4 mat = callback.getTransformForGroups(stack, groups, transformType, (EntityLivingBase)ClientUtils.mc().field_71439_g, ItemRendererIEOBJ.mat, partialTicks);
                    GlStateManager.func_179110_a(mat.toFloatBuffer(ItemRendererIEOBJ.transform));
                    GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
                    final boolean wasLightmapEnabled = GL11.glIsEnabled(3553);
                    GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
                    final boolean wasLightingEnabled = GL11.glIsEnabled(2896);
                    final boolean bright = callback.areGroupsFullbright(stack, groups);
                    if (bright) {
                        GlStateManager.func_179140_f();
                        ClientUtils.setLightmapDisabled(true);
                    }
                    this.renderQuadsForGroups(groups, callback, obj, quads, stack, sCase, shader, bb, tes, visible, partialTicks);
                    if (bright) {
                        if (wasLightingEnabled) {
                            GlStateManager.func_179145_e();
                        }
                        if (wasLightmapEnabled) {
                            ClientUtils.setLightmapDisabled(false);
                        }
                    }
                    GlStateManager.func_179121_F();
                }
                this.renderQuadsForGroups(visible.keySet().toArray(new String[0]), callback, obj, quads, stack, sCase, shader, bb, tes, visible, partialTicks);
                GlStateManager.func_179089_o();
            }
        }
    }
    
    private void renderQuadsForGroups(final String[] groups, final IOBJModelCallback<ItemStack> callback, final IESmartObjModel model, final List<Pair<BakedQuad, ShaderCase.ShaderLayer>> quadsForGroup, final ItemStack stack, final ShaderCase sCase, final ItemStack shader, final BufferBuilder bb, final Tessellator tes, final Map<String, Boolean> visible, final float partialTicks) {
        quadsForGroup.clear();
        for (final String g : groups) {
            if (visible.getOrDefault(g, Boolean.FALSE) && callback.shouldRenderGroup(stack, g)) {
                quadsForGroup.addAll(model.addQuadsForGroup(callback, stack, g, sCase, shader).stream().filter(Objects::nonNull).collect((Collector<? super Object, ?, Collection<? extends Pair<BakedQuad, ShaderCase.ShaderLayer>>>)Collectors.toList()));
            }
            visible.remove(g);
        }
        if (!callback.areGroupsFullbright(stack, groups)) {
            bb.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        }
        else {
            bb.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        }
        final VertexBufferConsumer vbc = new VertexBufferConsumer(bb);
        ShaderCase.ShaderLayer lastShaderLayer = null;
        for (final Pair<BakedQuad, ShaderCase.ShaderLayer> pair : quadsForGroup) {
            final BakedQuad bq = (BakedQuad)pair.getKey();
            final ShaderCase.ShaderLayer layer = (ShaderCase.ShaderLayer)pair.getValue();
            final boolean switchDynamic = layer != lastShaderLayer;
            if (switchDynamic) {
                tes.func_78381_a();
                if (lastShaderLayer != null) {
                    lastShaderLayer.modifyRender(false, partialTicks);
                }
                lastShaderLayer = layer;
                if (lastShaderLayer != null) {
                    lastShaderLayer.modifyRender(true, partialTicks);
                }
                if (!callback.areGroupsFullbright(stack, groups)) {
                    bb.func_181668_a(7, DefaultVertexFormats.field_176599_b);
                }
                else {
                    bb.func_181668_a(7, DefaultVertexFormats.field_181709_i);
                }
            }
            bq.pipe((IVertexConsumer)vbc);
        }
        tes.func_78381_a();
        if (lastShaderLayer != null) {
            lastShaderLayer.modifyRender(false, partialTicks);
        }
    }
    
    static {
        INSTANCE = new ItemRendererIEOBJ();
        ItemRendererIEOBJ.transform = GLAllocation.func_74529_h(16);
        mat = new Matrix4();
    }
}
