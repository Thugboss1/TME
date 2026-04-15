// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorEnergyInjector;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorStabilizer;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.model.ModelReactorEnergyInjector;
import com.brandon3055.draconicevolution.client.model.ModelReactorStabilizerRing;
import com.brandon3055.draconicevolution.client.model.ModelReactorStabilizerCore;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorComponent;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileReactorComponent extends TESRBase<TileReactorComponent>
{
    public static ModelReactorStabilizerCore stabilizerModel;
    public static ModelReactorStabilizerRing stabilizerRingModel;
    public static ModelReactorEnergyInjector injectorModel;
    
    public void render(final TileReactorComponent te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float a) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        if (te.facing.value == EnumFacing.SOUTH) {
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (te.facing.value == EnumFacing.EAST) {
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (te.facing.value == EnumFacing.WEST) {
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
        }
        else if (te.facing.value == EnumFacing.UP) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        }
        else if (te.facing.value == EnumFacing.DOWN) {
            GlStateManager.func_179114_b(-90.0f, 1.0f, 0.0f, 0.0f);
        }
        if (te instanceof TileReactorStabilizer) {
            final float coreRotation = te.animRotation + partialTicks * te.animRotationSpeed;
            final float ringRotation = coreRotation * -0.5f;
            renderStabilizer(coreRotation, ringRotation, te.animRotationSpeed / 15.0f, partialTicks, false, destroyStage);
        }
        else if (te instanceof TileReactorEnergyInjector) {
            renderInjector(te.animRotationSpeed / 15.0f, partialTicks, false, destroyStage);
        }
        GlStateManager.func_179121_F();
    }
    
    public static void renderStabilizer(final float coreRotation, final float ringRotation, final float brightness, final float partialTicks, final boolean invRender, final int destroyStage) {
        if (destroyStage >= 0) {
            ResourceHelperDE.bindTexture(RenderTileReactorComponent.field_178460_a[destroyStage]);
        }
        else {
            ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_core.png");
        }
        RenderTileReactorComponent.stabilizerModel.func_78088_a(null, coreRotation, brightness, invRender ? 1.0f : 0.0f, 0.0f, 0.0f, 0.0625f);
        ResourceHelperDE.bindTexture("textures/models/reactor_stabilizer_ring.png");
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179137_b(0.0, -0.58, 0.0);
        GlStateManager.func_179139_a(0.95, 0.95, 0.95);
        GlStateManager.func_179114_b(ringRotation, 0.0f, 1.0f, 0.0f);
        RenderTileReactorComponent.stabilizerRingModel.func_78088_a(null, -70.0f, brightness, invRender ? 1.0f : 0.0f, 0.0f, 0.0f, 0.0625f);
    }
    
    public static void renderInjector(final float brightness, final float partialTicks, final boolean invRender, final int destroyStage) {
        if (destroyStage >= 0) {
            ResourceHelperDE.bindTexture(RenderTileReactorComponent.field_178460_a[destroyStage]);
        }
        else {
            ResourceHelperDE.bindTexture("textures/models/model_reactor_power_injector.png");
        }
        RenderTileReactorComponent.injectorModel.func_78088_a(null, brightness, invRender ? 1.0f : 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
    }
    
    static {
        RenderTileReactorComponent.stabilizerModel = new ModelReactorStabilizerCore();
        RenderTileReactorComponent.stabilizerRingModel = new ModelReactorStabilizerRing();
        RenderTileReactorComponent.injectorModel = new ModelReactorEnergyInjector();
    }
}
