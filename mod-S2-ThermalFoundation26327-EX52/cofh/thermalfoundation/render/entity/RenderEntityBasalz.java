// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import cofh.core.util.helpers.HolidayHelper;
import net.minecraft.client.model.ModelBase;
import cofh.thermalfoundation.render.model.ModelElemental;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalfoundation.entity.monster.EntityBasalz;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEntityBasalz extends RenderLiving<EntityBasalz>
{
    private static ResourceLocation texture;
    private static ResourceLocation textureXmas;
    
    public RenderEntityBasalz(final RenderManager renderManager) {
        super(renderManager, (ModelBase)ModelElemental.INSTANCE, 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBasalz entity) {
        return HolidayHelper.isChristmas(5, 3) ? RenderEntityBasalz.textureXmas : RenderEntityBasalz.texture;
    }
    
    public void doRender(final EntityBasalz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.doRenderBasalz(entity, x, y, z, entityYaw, partialTicks);
    }
    
    private void doRenderBasalz(final EntityBasalz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    static {
        RenderEntityBasalz.texture = new ResourceLocation("thermalfoundation:textures/entity/basalz.png");
        RenderEntityBasalz.textureXmas = new ResourceLocation("thermalfoundation:textures/entity/basalz_xmas.png");
    }
}
