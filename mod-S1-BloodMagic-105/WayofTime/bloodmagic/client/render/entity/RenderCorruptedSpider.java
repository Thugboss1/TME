// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import WayofTime.bloodmagic.client.render.entity.layer.LayerWill;
import WayofTime.bloodmagic.client.render.model.ModelCorruptedSpider;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.client.render.entity.layer.LayerCorruptedSpiderEyes;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelSpider;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSpider;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCorruptedSpider extends RenderLiving<EntityCorruptedSpider>
{
    private static final ResourceLocation SPIDER_TEXTURES;
    
    public RenderCorruptedSpider(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBase)new ModelSpider(), 1.0f);
        this.func_177094_a((LayerRenderer)new LayerCorruptedSpiderEyes(this));
        this.func_177094_a((LayerRenderer)new LayerWill((net.minecraft.client.renderer.entity.RenderLiving<EntityDemonBase>)this, new ModelCorruptedSpider(1.1f)));
    }
    
    protected float getDeathMaxRotation(final EntityCorruptedSpider entityLivingBaseIn) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityCorruptedSpider entity) {
        return RenderCorruptedSpider.SPIDER_TEXTURES;
    }
    
    static {
        SPIDER_TEXTURES = new ResourceLocation("textures/entity/spider/spider.png");
    }
}
