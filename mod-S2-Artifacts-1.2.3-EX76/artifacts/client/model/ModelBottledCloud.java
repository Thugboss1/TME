// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBottledCloud extends ModelBase
{
    public ModelRenderer belt;
    public ModelRenderer jar;
    public ModelRenderer lid;
    public ModelRenderer cloud1;
    public ModelRenderer cloud2;
    
    public ModelBottledCloud() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        this.belt = new ModelRenderer((ModelBase)this, 0, 0);
        this.jar = new ModelRenderer((ModelBase)this, 0, 16);
        this.lid = new ModelRenderer((ModelBase)this, 44, 0);
        this.cloud1 = new ModelRenderer((ModelBase)this, 24, 0);
        this.cloud2 = new ModelRenderer((ModelBase)this, 24, 10);
        this.belt.func_78789_a(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.jar.func_78789_a(0.0f, 0.0f, 0.0f, 7, 9, 7);
        this.lid.func_78789_a(1.0f, -1.0f, 1.0f, 5, 1, 5);
        this.cloud1.func_78789_a(-2.5f, -2.5f, -2.5f, 5, 5, 5);
        this.cloud2.func_78789_a(-1.5f, -1.5f, -1.5f, 3, 3, 3);
    }
    
    public void func_78088_a(final Entity entity, final float partialticks, final float f1, final float f2, final float f3, final float f4, final float scale) {
        final boolean hasPants = !((EntityPlayer)entity).func_184582_a(EntityEquipmentSlot.LEGS).func_190926_b();
        GlStateManager.func_179152_a(1.1666666f, 1.1666666f, 1.1666666f);
        GlStateManager.func_179152_a(1.0f, 1.0f, hasPants ? 1.2f : 1.1f);
        this.belt.func_78785_a(scale);
        GlStateManager.func_179152_a(1.0f, 1.0f, hasPants ? 0.8333333f : 0.9090909f);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179109_b(0.0f, 1.0f, -0.6666667f);
        GlStateManager.func_179109_b(0.2f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-15.0f, 0.0f, 1.0f, 0.0f);
        this.jar.func_78785_a(scale);
        this.lid.func_78785_a(scale);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.func_179109_b(0.21875f, 0.28125f, 0.21875f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(0.0, 0.0625 * Math.sin(0.05 * (entity.field_70173_aa + partialticks)), 0.0);
        GlStateManager.func_179139_a(1.0 + 0.10000000149011612 * Math.sin(0.03 * (entity.field_70173_aa + partialticks)), 0.800000011920929 + 0.10000000149011612 * Math.sin(0.032 * (entity.field_70173_aa + partialticks)), 0.800000011920929 + 0.10000000149011612 * Math.sin(0.034 * (entity.field_70173_aa + partialticks)));
        this.cloud2.func_78785_a(scale);
        GlStateManager.func_179121_F();
        GlStateManager.func_179137_b(0.0, 0.0625 * Math.sin(0.05 * (entity.field_70173_aa + partialticks) + 0.5), 0.0);
        GlStateManager.func_179139_a(1.0 + 0.10000000149011612 * Math.sin(0.033 * (entity.field_70173_aa + partialticks)), 0.800000011920929 + 0.10000000149011612 * Math.sin(0.031 * (entity.field_70173_aa + partialticks)), 0.800000011920929 + 0.10000000149011612 * Math.sin(0.034 * (entity.field_70173_aa + partialticks)));
        this.cloud1.func_78785_a(scale);
        GlStateManager.func_179084_k();
    }
}
