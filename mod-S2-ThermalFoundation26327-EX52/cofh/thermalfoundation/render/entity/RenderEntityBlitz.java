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
import cofh.thermalfoundation.entity.monster.EntityBlitz;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEntityBlitz extends RenderLiving<EntityBlitz>
{
    private static ResourceLocation texture;
    private static ResourceLocation textureXmas;
    
    public RenderEntityBlitz(final RenderManager manager) {
        super(manager, (ModelBase)ModelElemental.INSTANCE, 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBlitz par1Entity) {
        return HolidayHelper.isChristmas(5, 3) ? RenderEntityBlitz.textureXmas : RenderEntityBlitz.texture;
    }
    
    public void doRender(final EntityBlitz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.doRenderBlitz(entity, x, y, z, entityYaw, partialTicks);
    }
    
    private void doRenderBlitz(final EntityBlitz entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    static {
        RenderEntityBlitz.texture = new ResourceLocation("thermalfoundation:textures/entity/blitz.png");
        RenderEntityBlitz.textureXmas = new ResourceLocation("thermalfoundation:textures/entity/blitz_xmas.png");
    }
}
