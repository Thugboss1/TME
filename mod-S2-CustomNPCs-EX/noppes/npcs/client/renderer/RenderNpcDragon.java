// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.renderer;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import noppes.npcs.entity.EntityNPCInterface;

public class RenderNpcDragon<T extends EntityNPCInterface> extends RenderNPCInterface<T>
{
    public RenderNpcDragon(final ModelBase model, final float f) {
        super(model, f);
    }
    
    @Override
    protected void preRenderCallback(final T npc, final float f) {
        GlStateManager.func_179109_b(0.0f, 0.0f, 0.120000005f * npc.display.getSize());
        super.preRenderCallback(npc, f);
    }
}
