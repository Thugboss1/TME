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

public class ModelObsidianSkull extends ModelBase
{
    public ModelRenderer belt;
    public ModelRenderer skull1;
    public ModelRenderer skull2;
    public ModelRenderer skull3;
    public ModelRenderer skull4;
    public ModelRenderer skull5;
    public ModelRenderer skull6;
    public ModelRenderer skull7;
    public ModelRenderer skull8;
    public ModelRenderer skull9;
    
    public ModelObsidianSkull() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.belt = new ModelRenderer((ModelBase)this, 0, 0);
        this.skull1 = new ModelRenderer((ModelBase)this, 0, 16);
        this.skull2 = new ModelRenderer((ModelBase)this, 0, 28);
        this.skull3 = new ModelRenderer((ModelBase)this, 24, 0);
        this.skull4 = new ModelRenderer((ModelBase)this, 24, 3);
        this.skull5 = new ModelRenderer((ModelBase)this, 24, 6);
        this.skull6 = new ModelRenderer((ModelBase)this, 16, 28);
        this.skull7 = new ModelRenderer((ModelBase)this, 24, 9);
        this.skull8 = new ModelRenderer((ModelBase)this, 24, 13);
        this.skull9 = new ModelRenderer((ModelBase)this, 24, 17);
        this.belt.func_78789_a(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.skull1.func_78789_a(0.0f, 0.0f, 1.0f, 7, 6, 6);
        this.skull2.func_78789_a(0.0f, 0.0f, 0.0f, 7, 2, 1);
        this.skull3.func_78789_a(0.0f, 2.0f, 0.0f, 1, 2, 1);
        this.skull4.func_78789_a(3.0f, 2.0f, 0.0f, 1, 2, 1);
        this.skull5.func_78789_a(6.0f, 2.0f, 0.0f, 1, 2, 1);
        this.skull6.func_78789_a(0.0f, 4.0f, 0.0f, 7, 2, 1);
        this.skull7.func_78789_a(1.0f, 6.0f, 0.0f, 1, 1, 3);
        this.skull8.func_78789_a(3.0f, 6.0f, 0.0f, 1, 1, 3);
        this.skull9.func_78789_a(5.0f, 6.0f, 0.0f, 1, 1, 3);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float scale) {
        final boolean hasPants = !((EntityPlayer)entity).func_184582_a(EntityEquipmentSlot.LEGS).func_190926_b();
        GlStateManager.func_179152_a(1.1666666f, 1.1666666f, 1.1666666f);
        GlStateManager.func_179152_a(1.0f, 1.0f, hasPants ? 1.2f : 1.1f);
        this.belt.func_78785_a(scale);
        GlStateManager.func_179152_a(1.0f, 1.0f, hasPants ? 0.8333333f : 0.9090909f);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179109_b(0.0f, 1.0f, -0.5f);
        GlStateManager.func_179109_b(0.2f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(-25.0f, 0.0f, 1.0f, 0.0f);
        this.skull1.func_78785_a(scale);
        this.skull2.func_78785_a(scale);
        this.skull3.func_78785_a(scale);
        this.skull4.func_78785_a(scale);
        this.skull5.func_78785_a(scale);
        this.skull6.func_78785_a(scale);
        this.skull7.func_78785_a(scale);
        this.skull8.func_78785_a(scale);
        this.skull9.func_78785_a(scale);
    }
}
