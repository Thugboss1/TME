// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import de.teamlapen.vampirism.client.render.LayerVampireEntity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderVillager;

@SideOnly(Side.CLIENT)
public class RenderConvertedVillager extends RenderVillager
{
    private final ResourceLocation overlay;
    
    public RenderConvertedVillager(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.overlay = new ResourceLocation("vampirism", "textures/entity/vanilla/villager_overlay.png");
        this.func_177094_a((LayerRenderer)new LayerVampireEntity((RenderLivingBase)this, this.overlay, false));
    }
}
