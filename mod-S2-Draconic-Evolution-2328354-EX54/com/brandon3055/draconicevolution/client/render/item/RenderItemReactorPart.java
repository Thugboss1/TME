// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.item;

import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import codechicken.lib.util.TransformUtils;
import net.minecraftforge.common.model.IModelState;
import com.brandon3055.draconicevolution.client.model.ModelReactorStabilizerRing;
import com.brandon3055.draconicevolution.client.model.ModelReactorStabilizerCore;
import codechicken.lib.render.item.IItemRenderer;

public class RenderItemReactorPart implements IItemRenderer
{
    public static ModelReactorStabilizerCore modelBase;
    public static ModelReactorStabilizerCore modelBaseRotors;
    public static ModelReactorStabilizerRing modelRing;
    
    public RenderItemReactorPart() {
        RenderItemReactorPart.modelBaseRotors.rotor1R.field_78805_m.clear();
        RenderItemReactorPart.modelBaseRotors.rotor2R.field_78805_m.clear();
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public IModelState getTransforms() {
        return (IModelState)TransformUtils.DEFAULT_BLOCK;
    }
    
    public void renderItem(final ItemStack item, final ItemCameraTransforms.TransformType transformType) {
        GlStateManager.func_179094_E();
        GlStateTracker.pushState();
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        switch (item.func_77952_i()) {
            case 0: {
                ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_core.png");
                RenderItemReactorPart.modelBase.basePlate.func_78785_a(0.0625f);
                break;
            }
            case 1: {
                ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_core.png");
                RenderItemReactorPart.modelBaseRotors.rotor1R.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor1R_1.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor1R_2.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor1R_3.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor1R_4.func_78785_a(0.0625f);
                break;
            }
            case 2: {
                ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_core.png");
                RenderItemReactorPart.modelBaseRotors.rotor2R.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor2R_1.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor2R_2.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor2R_3.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBaseRotors.rotor2R_4.func_78785_a(0.0625f);
                break;
            }
            case 3: {
                ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_core.png");
                GlStateManager.func_179114_b(30.0f, 0.0f, 0.0f, 1.0f);
                RenderItemReactorPart.modelBase.rotor1R.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBase.hub1.func_78785_a(0.0625f);
                GlStateManager.func_179114_b(60.0f, 0.0f, 0.0f, -1.0f);
                RenderItemReactorPart.modelBase.hub2.func_78785_a(0.0625f);
                RenderItemReactorPart.modelBase.rotor2R.func_78785_a(0.0625f);
                break;
            }
            case 4: {
                ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_ring.png");
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                RenderItemReactorPart.modelRing.func_78088_a(null, -30.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0625f);
                break;
            }
        }
        GlStateTracker.popState();
        GlStateManager.func_179121_F();
    }
    
    static {
        RenderItemReactorPart.modelBase = new ModelReactorStabilizerCore();
        RenderItemReactorPart.modelBaseRotors = new ModelReactorStabilizerCore();
        RenderItemReactorPart.modelRing = new ModelReactorStabilizerRing();
    }
}
