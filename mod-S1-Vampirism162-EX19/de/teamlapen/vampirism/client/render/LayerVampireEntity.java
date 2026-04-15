// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.client.render.entities.RenderConvertedCreature;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityCreature;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerVampireEntity implements LayerRenderer<EntityCreature>
{
    private final RenderLivingBase renderer;
    private final ResourceLocation overlay;
    private final boolean checkIfRender;
    
    public LayerVampireEntity(final RenderLivingBase renderer, final ResourceLocation overlay, final boolean checkIfRender) {
        this.renderer = renderer;
        this.overlay = overlay;
        this.checkIfRender = checkIfRender;
    }
    
    public void doRenderLayer(final EntityCreature entitylivingbaseIn, final float p_177141_2_, final float p_177141_3_, final float partialTicks, final float p_177141_5_, final float p_177141_6_, final float p_177141_7_, final float scale) {
        if (!entitylivingbaseIn.func_82150_aj() && (!this.checkIfRender || RenderConvertedCreature.renderOverlay)) {
            this.renderer.func_110776_a(this.overlay);
            this.renderer.func_177087_b().func_78088_a((Entity)entitylivingbaseIn, p_177141_2_, p_177141_3_, p_177141_5_, p_177141_6_, p_177141_7_, scale);
        }
    }
    
    public boolean func_177142_b() {
        return true;
    }
}
