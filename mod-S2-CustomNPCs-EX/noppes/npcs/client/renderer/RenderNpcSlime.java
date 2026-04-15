// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.client.layer.LayerSlimeNpc;
import net.minecraft.client.model.ModelBase;

public class RenderNpcSlime extends RenderNPCInterface
{
    private ModelBase scaleAmount;
    
    public RenderNpcSlime(final ModelBase par1ModelBase, final ModelBase par2ModelBase, final float par3) {
        super(par1ModelBase, par3);
        this.scaleAmount = par2ModelBase;
        this.func_177094_a((LayerRenderer)new LayerSlimeNpc(this));
    }
}
