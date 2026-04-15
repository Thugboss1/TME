// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class VoxelModel extends ModelBase
{
    public ModelRenderer voxel;
    
    public VoxelModel() {
        this.field_78090_t = 16;
        this.field_78089_u = 16;
        (this.voxel = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-3.0f, 18.0f, -3.0f);
        this.voxel.func_78790_a(0.0f, 0.0f, 0.0f, 6, 6, 6, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float rotation, final float rotationYaw, final float rotationPitch, final float scale) {
        this.voxel.func_78785_a(scale);
    }
}
