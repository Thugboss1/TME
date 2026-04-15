// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.layer;

import noppes.npcs.entity.EntityCustomNpc;
import noppes.npcs.client.ClientProxy;
import net.minecraft.client.renderer.GlStateManager;
import noppes.npcs.CustomNpcs;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import noppes.npcs.client.model.part.head.ModelHeadwear;

public class LayerHeadwear extends LayerInterface implements LayerPreRender
{
    private ModelHeadwear headwear;
    
    public LayerHeadwear(final RenderLiving render) {
        super(render);
        this.headwear = new ModelHeadwear((ModelBase)this.model);
    }
    
    @Override
    public void render(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        if (CustomNpcs.HeadWearType != 1) {
            return;
        }
        if (this.npc.field_70737_aN <= 0 && this.npc.field_70725_aQ <= 0) {
            final int color = this.npc.display.getTint();
            final float red = (color >> 16 & 0xFF) / 255.0f;
            final float green = (color >> 8 & 0xFF) / 255.0f;
            final float blue = (color & 0xFF) / 255.0f;
            GlStateManager.func_179131_c(red, green, blue, 1.0f);
        }
        ClientProxy.bindTexture(this.npc.textureLocation);
        this.model.field_78116_c.func_78794_c(par7);
        this.headwear.func_78785_a(par7);
    }
    
    @Override
    public void rotate(final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
    }
    
    @Override
    public void preRender(final EntityCustomNpc player) {
        this.model.field_178720_f.field_78807_k = (CustomNpcs.HeadWearType == 1);
        this.headwear.config = null;
    }
}
