// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.render.item;

import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import codechicken.lib.vec.Matrix4;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.render.RenderUtils;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Rotation;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.CCModel;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemChaosCrystal implements IItemRenderer
{
    private static RenderItemChaosCrystal crystalRenderer;
    private static CCModel model;
    
    public RenderItemChaosCrystal() {
        if (RenderItemChaosCrystal.model == null) {
            final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/chaos_crystal.obj"));
            RenderItemChaosCrystal.model = CCModel.combine((Collection)map.values());
        }
    }
    
    public boolean func_177555_b() {
        return false;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public void renderItem(final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        if (stack.func_77973_b().equals(Item.func_150898_a((Block)DAFeatures.chaosCrystalStable))) {
            GlStateManager.func_179094_E();
            GlStateTracker.pushState();
            final CCRenderState ccrs = CCRenderState.instance();
            ResourceHelperDE.bindTexture("textures/models/chaos_crystal.png");
            ccrs.startDrawing(4, DefaultVertexFormats.field_181707_g);
            final Rotation rotation = new Rotation((double)(ClientEventHandler.elapsedTicks / 80.0f), 0.0, 1.0, 0.0);
            final Matrix4 mat = RenderUtils.getMatrix(new Vector3(0.5, 0.5, 0.5), rotation, 0.34);
            RenderItemChaosCrystal.model.render(ccrs, new IVertexOperation[] { (IVertexOperation)mat });
            ccrs.draw();
            GlStateTracker.popState();
            GlStateManager.func_179121_F();
        }
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    static {
        RenderItemChaosCrystal.crystalRenderer = new RenderItemChaosCrystal();
        RenderItemChaosCrystal.model = null;
    }
}
