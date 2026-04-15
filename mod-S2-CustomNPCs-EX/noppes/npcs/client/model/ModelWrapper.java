// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.model.ModelBase;

public class ModelWrapper extends ModelBase
{
    public ModelBase wrapped;
    public ResourceLocation texture;
    public ModelBase mainModelOld;
    
    public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        Minecraft.func_71410_x().func_175598_ae().field_78724_e.func_110577_a(this.texture);
        this.wrapped.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
    }
}
