// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import noppes.npcs.ModelPartData;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.constants.EnumParts;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.client.renderer.RenderNPCInterface;
import noppes.npcs.client.model.Model2DRenderer;

public class LayerArms extends LayerInterface
{
    private Model2DRenderer lClaw;
    private Model2DRenderer rClaw;
    
    public LayerArms(final RenderNPCInterface render) {
        super(render);
        this.createParts();
    }
    
    private void createParts() {
        (this.lClaw = new Model2DRenderer((ModelBase)this.model, 0.0f, 16.0f, 4, 4)).func_78793_a(3.0f, 14.0f, -2.0f);
        this.lClaw.field_78796_g = -1.5707964f;
        this.lClaw.setScale(0.25f);
        (this.rClaw = new Model2DRenderer((ModelBase)this.model, 0.0f, 16.0f, 4, 4)).func_78793_a(-2.0f, 14.0f, -2.0f);
        this.rClaw.field_78796_g = -1.5707964f;
        this.rClaw.setScale(0.25f);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        final ModelPartData data = this.playerdata.getPartData(EnumParts.CLAWS);
        if (data == null) {
            return;
        }
        this.preRender(data);
        if (data.pattern == 0 || data.pattern == 1) {
            GlStateManager.func_179094_E();
            this.model.field_178724_i.func_78794_c(0.0625f);
            this.lClaw.func_78785_a(par7);
            GlStateManager.func_179121_F();
        }
        if (data.pattern == 0 || data.pattern == 2) {
            GlStateManager.func_179094_E();
            this.model.field_178723_h.func_78794_c(0.0625f);
            this.rClaw.func_78785_a(par7);
            GlStateManager.func_179121_F();
        }
    }
    
    @Override
    public void rotate(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
    }
}
