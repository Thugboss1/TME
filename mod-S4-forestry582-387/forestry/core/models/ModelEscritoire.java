// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.models;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelEscritoire extends ModelBase
{
    private final ModelRenderer desk;
    private final ModelRenderer standRB;
    private final ModelRenderer standRF;
    private final ModelRenderer standLB;
    private final ModelRenderer standLF;
    private final ModelRenderer drawers;
    private final ModelRenderer standLowLF;
    private final ModelRenderer standLowRB;
    private final ModelRenderer standLowRF;
    private final ModelRenderer standLowLB;
    
    public ModelEscritoire() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.desk = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-8.0f, 3.0f, -7.8f, 16, 2, 15);
        this.desk.func_78793_a(0.0f, 0.0f, 0.0f);
        this.desk.func_78787_b(64, 32);
        this.desk.field_78809_i = true;
        setRotation(this.desk, 0.0872665f, 0.0f, 0.0f);
        (this.standRB = new ModelRenderer((ModelBase)this, 38, 18)).func_78789_a(5.0f, 4.0f, 5.0f, 2, 6, 2);
        this.standRB.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standRB.func_78787_b(64, 32);
        this.standRB.field_78809_i = true;
        setRotation(this.standRB, 0.0f, 0.0f, 0.0f);
        (this.standRF = new ModelRenderer((ModelBase)this, 38, 18)).func_78789_a(5.0f, 4.0f, -7.0f, 2, 6, 2);
        this.standRF.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standRF.func_78787_b(64, 32);
        this.standRF.field_78809_i = true;
        setRotation(this.standRF, 0.0f, 0.0f, 0.0f);
        (this.standLB = new ModelRenderer((ModelBase)this, 38, 18)).func_78789_a(-7.0f, 4.0f, 5.0f, 2, 6, 2);
        this.standLB.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLB.func_78787_b(64, 32);
        this.standLB.field_78809_i = true;
        setRotation(this.standLB, 0.0f, 0.0f, 0.0f);
        (this.standLF = new ModelRenderer((ModelBase)this, 38, 18)).func_78789_a(-7.0f, 4.0f, -7.0f, 2, 6, 2);
        this.standLF.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLF.func_78787_b(64, 32);
        this.standLF.field_78809_i = true;
        setRotation(this.standLF, 0.0f, 0.0f, 0.0f);
        (this.drawers = new ModelRenderer((ModelBase)this, 0, 18)).func_78789_a(-7.5f, -2.0f, 4.5f, 15, 5, 3);
        this.drawers.func_78793_a(0.0f, 0.0f, 0.0f);
        this.drawers.func_78787_b(64, 32);
        this.drawers.field_78809_i = true;
        setRotation(this.drawers, 0.0f, 0.0f, 0.0f);
        (this.standLowLF = new ModelRenderer((ModelBase)this, 0, 26)).func_78789_a(-6.5f, 10.0f, -6.5f, 1, 4, 1);
        this.standLowLF.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLowLF.func_78787_b(64, 32);
        this.standLowLF.field_78809_i = true;
        setRotation(this.standLowLF, 0.0f, 0.0f, 0.0f);
        (this.standLowRB = new ModelRenderer((ModelBase)this, 0, 26)).func_78789_a(5.5f, 10.0f, 5.5f, 1, 4, 1);
        this.standLowRB.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLowRB.func_78787_b(64, 32);
        this.standLowRB.field_78809_i = true;
        setRotation(this.standLowRB, 0.0f, 0.0f, 0.0f);
        (this.standLowRF = new ModelRenderer((ModelBase)this, 0, 26)).func_78789_a(5.5f, 10.0f, -6.5f, 1, 4, 1);
        this.standLowRF.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLowRF.func_78787_b(64, 32);
        this.standLowRF.field_78809_i = true;
        setRotation(this.standLowRF, 0.0f, 0.0f, 0.0f);
        (this.standLowLB = new ModelRenderer((ModelBase)this, 0, 26)).func_78789_a(-6.5f, 10.0f, 5.5f, 1, 4, 1);
        this.standLowLB.func_78793_a(0.0f, 0.0f, 0.0f);
        this.standLowLB.func_78787_b(64, 32);
        this.standLowLB.field_78809_i = true;
        setRotation(this.standLowLB, 0.0f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(@Nullable final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.desk.func_78785_a(f5);
        this.standRB.func_78785_a(f5);
        this.standRF.func_78785_a(f5);
        this.standLB.func_78785_a(f5);
        this.standLF.func_78785_a(f5);
        this.drawers.func_78785_a(f5);
        this.standLowLF.func_78785_a(f5);
        this.standLowRB.func_78785_a(f5);
        this.standLowRF.func_78785_a(f5);
        this.standLowLB.func_78785_a(f5);
    }
    
    private static void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        setRotation(this.desk, f + 0.0872665f, f1, f2);
        setRotation(this.standRB, f, f1, f2);
        setRotation(this.standRF, f, f1, f2);
        setRotation(this.standLB, f, f1, f2);
        setRotation(this.standLF, f, f1, f2);
        setRotation(this.drawers, f, f1, f2);
        setRotation(this.standLowLF, f, f1, f2);
        setRotation(this.standLowRB, f, f1, f2);
        setRotation(this.standLowRF, f, f1, f2);
        setRotation(this.standLowLB, f, f1, f2);
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
    }
}
