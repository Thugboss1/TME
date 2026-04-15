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
import cofh.thermalfoundation.entity.monster.EntityBlizz;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEntityBlizz extends RenderLiving<EntityBlizz>
{
    private static ResourceLocation texture;
    private static ResourceLocation textureXmas;
    
    public RenderEntityBlizz(final RenderManager renderManager) {
        super(renderManager, (ModelBase)ModelElemental.INSTANCE, 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBlizz par1Entity) {
        return HolidayHelper.isChristmas(5, 3) ? RenderEntityBlizz.textureXmas : RenderEntityBlizz.texture;
    }
    
    public void doRender(final EntityBlizz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.doRenderBlizz(entity, x, y, z, entityYaw, partialTicks);
    }
    
    private void doRenderBlizz(final EntityBlizz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    static {
        RenderEntityBlizz.texture = new ResourceLocation("thermalfoundation:textures/entity/blizz.png");
        RenderEntityBlizz.textureXmas = new ResourceLocation("thermalfoundation:textures/entity/blizz_xmas.png");
    }
}
