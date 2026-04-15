// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelNpcSlime extends ModelBase
{
    ModelRenderer outerBody;
    ModelRenderer innerBody;
    ModelRenderer slimeRightEye;
    ModelRenderer slimeLeftEye;
    ModelRenderer slimeMouth;
    
    public ModelNpcSlime(final int par1) {
        this.field_78089_u = 64;
        this.field_78090_t = 64;
        this.outerBody = new ModelRenderer((ModelBase)this, 0, 0);
        (this.outerBody = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, 32.0f, -8.0f, 16, 16, 16);
        if (par1 > 0) {
            (this.innerBody = new ModelRenderer((ModelBase)this, 0, 32)).func_78789_a(-3.0f, 17.0f, -3.0f, 6, 6, 6);
            (this.slimeRightEye = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-3.25f, 18.0f, -3.5f, 2, 2, 2);
            (this.slimeLeftEye = new ModelRenderer((ModelBase)this, 0, 4)).func_78789_a(1.25f, 18.0f, -3.5f, 2, 2, 2);
            (this.slimeMouth = new ModelRenderer((ModelBase)this, 0, 8)).func_78789_a(0.0f, 21.0f, -3.5f, 1, 1, 1);
        }
    }
    
    public void func_78088_a(final Entity par1Entity, final float par2, final float par3, final float par4, final float par5, final float par6, final float par7) {
        this.func_78087_a(par2, par3, par4, par5, par6, par7, par1Entity);
        if (this.innerBody != null) {
            this.innerBody.func_78785_a(par7);
        }
        else {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            this.outerBody.func_78785_a(par7);
            GlStateManager.func_179121_F();
        }
        if (this.slimeRightEye != null) {
            this.slimeRightEye.func_78785_a(par7);
            this.slimeLeftEye.func_78785_a(par7);
            this.slimeMouth.func_78785_a(par7);
        }
    }
}
