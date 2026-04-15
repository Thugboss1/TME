// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.tails;

import net.minecraft.entity.Entity;
import noppes.npcs.client.model.ModelPlaneRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelDragonTail extends ModelRenderer
{
    public ModelDragonTail(final ModelBiped base) {
        super((ModelBase)base);
        final int x = 52;
        final int y = 16;
        final ModelRenderer dragon = new ModelRenderer((ModelBase)base, x, y);
        dragon.func_78793_a(0.0f, 0.0f, 3.0f);
        this.func_78792_a(dragon);
        final ModelRenderer DragonTail2 = new ModelRenderer((ModelBase)base, x, y);
        DragonTail2.func_78793_a(0.0f, 2.0f, 2.0f);
        final ModelRenderer DragonTail3 = new ModelRenderer((ModelBase)base, x, y);
        DragonTail3.func_78793_a(0.0f, 4.5f, 4.0f);
        final ModelRenderer DragonTail4 = new ModelRenderer((ModelBase)base, x, y);
        DragonTail4.func_78793_a(0.0f, 7.0f, 5.75f);
        final ModelRenderer DragonTail5 = new ModelRenderer((ModelBase)base, x, y);
        DragonTail5.func_78793_a(0.0f, 9.0f, 8.0f);
        final ModelPlaneRenderer planeLeft = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeLeft.addSidePlane(-1.5f, -1.5f, -1.5f, 3, 3);
        final ModelPlaneRenderer planeRight = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeRight.addSidePlane(-1.5f, -1.5f, -1.5f, 3, 3);
        this.setRotation(planeRight, 3.1415927f, 3.1415927f, 0.0f);
        final ModelPlaneRenderer planeTop = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeTop.addTopPlane(-1.5f, -1.5f, -1.5f, 3, 3);
        this.setRotation(planeTop, 0.0f, -1.5707964f, 0.0f);
        final ModelPlaneRenderer planeBottom = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeBottom.addTopPlane(-1.5f, -1.5f, -1.5f, 3, 3);
        this.setRotation(planeBottom, 0.0f, -1.5707964f, 3.1415927f);
        final ModelPlaneRenderer planeBack = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeBack.addBackPlane(-1.5f, -1.5f, -1.5f, 3, 3);
        this.setRotation(planeBack, 0.0f, 0.0f, 1.5707964f);
        final ModelPlaneRenderer planeFront = new ModelPlaneRenderer((ModelBase)base, x, y);
        planeFront.addBackPlane(-1.5f, -1.5f, -1.5f, 3, 3);
        this.setRotation(planeFront, 0.0f, 3.1415927f, -1.5707964f);
        dragon.func_78792_a((ModelRenderer)planeLeft);
        dragon.func_78792_a((ModelRenderer)planeRight);
        dragon.func_78792_a((ModelRenderer)planeTop);
        dragon.func_78792_a((ModelRenderer)planeBottom);
        dragon.func_78792_a((ModelRenderer)planeFront);
        dragon.func_78792_a((ModelRenderer)planeBack);
        DragonTail2.func_78792_a((ModelRenderer)planeLeft);
        DragonTail2.func_78792_a((ModelRenderer)planeRight);
        DragonTail2.func_78792_a((ModelRenderer)planeTop);
        DragonTail2.func_78792_a((ModelRenderer)planeBottom);
        DragonTail2.func_78792_a((ModelRenderer)planeFront);
        DragonTail2.func_78792_a((ModelRenderer)planeBack);
        DragonTail3.func_78792_a((ModelRenderer)planeLeft);
        DragonTail3.func_78792_a((ModelRenderer)planeRight);
        DragonTail3.func_78792_a((ModelRenderer)planeTop);
        DragonTail3.func_78792_a((ModelRenderer)planeBottom);
        DragonTail3.func_78792_a((ModelRenderer)planeFront);
        DragonTail3.func_78792_a((ModelRenderer)planeBack);
        DragonTail4.func_78792_a((ModelRenderer)planeLeft);
        DragonTail4.func_78792_a((ModelRenderer)planeRight);
        DragonTail4.func_78792_a((ModelRenderer)planeTop);
        DragonTail4.func_78792_a((ModelRenderer)planeBottom);
        DragonTail4.func_78792_a((ModelRenderer)planeFront);
        DragonTail4.func_78792_a((ModelRenderer)planeBack);
        dragon.func_78792_a(DragonTail2);
        dragon.func_78792_a(DragonTail3);
        dragon.func_78792_a(DragonTail4);
    }
    
    public void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
