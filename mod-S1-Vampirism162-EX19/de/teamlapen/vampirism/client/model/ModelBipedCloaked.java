// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBiped;

@SideOnly(Side.CLIENT)
public class ModelBipedCloaked extends ModelBiped
{
    protected ModelRenderer bipedCloak;
    private boolean skipCloakOnce;
    
    public ModelBipedCloaked(final float f1, final float f2, final int texWidth, final int texHeight) {
        this(f1, f2, texWidth, texHeight, 65, 0);
    }
    
    public ModelBipedCloaked(final float f1, final float f2, final int texWidth, final int texHeight, final int capeX, final int capeY) {
        super(f1, f2, texWidth, texHeight);
        this.skipCloakOnce = false;
        (this.bipedCloak = new ModelRenderer((ModelBase)this, capeX, capeY)).func_78789_a(-7.0f, 0.0f, 0.4f, 14, 20, 1);
        this.bipedCloak.func_78793_a(0.0f, 0.0f, 2.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        if (this.skipCloakOnce) {
            this.skipCloakOnce = false;
        }
        else {
            this.bipedCloak.func_78785_a(f5);
        }
    }
    
    public void func_78087_a(final float f1, final float f2, final float f3, final float f4, final float f5, final float f6, final Entity e) {
        super.func_78087_a(f1, f2, f3, f4, f5, f6, e);
        this.bipedCloak.field_78795_f = f2;
    }
    
    public void setSkipCloakOnce() {
        this.skipCloakOnce = true;
    }
    
    public void func_178719_a(final boolean visible) {
        super.func_178719_a(visible);
        this.bipedCloak.field_78806_j = visible;
    }
}
