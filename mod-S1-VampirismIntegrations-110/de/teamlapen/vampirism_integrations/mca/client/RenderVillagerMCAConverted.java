// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.mca.client;

import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism_integrations.mca.EntityConvertedVillagerMCA;
import mca.client.render.RenderVillagerMCA;

@SideOnly(Side.CLIENT)
public class RenderVillagerMCAConverted extends RenderVillagerMCA<EntityConvertedVillagerMCA>
{
    private final ResourceLocation overlay;
    
    public RenderVillagerMCAConverted(final RenderManager manager) {
        super(manager);
        this.overlay = new ResourceLocation("vampirism_integrations", "textures/mca/overlay.png");
        this.func_177094_a((LayerRenderer)new LayerVampireFace(this, this.overlay));
    }
}
