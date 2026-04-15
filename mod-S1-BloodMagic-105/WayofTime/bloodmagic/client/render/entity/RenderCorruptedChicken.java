// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import WayofTime.bloodmagic.client.render.entity.layer.LayerWill;
import net.minecraft.client.model.ModelBase;
import WayofTime.bloodmagic.client.render.model.ModelCorruptedChicken;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCorruptedChicken extends RenderLiving<EntityCorruptedChicken>
{
    private static final ResourceLocation CHICKEN_TEXTURES;
    
    public RenderCorruptedChicken(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBase)new ModelCorruptedChicken(0.0f), 0.3f);
        this.func_177094_a((LayerRenderer)new LayerWill((net.minecraft.client.renderer.entity.RenderLiving<EntityDemonBase>)this, new ModelCorruptedChicken(1.1f)));
    }
    
    protected ResourceLocation getEntityTexture(final EntityCorruptedChicken entity) {
        return RenderCorruptedChicken.CHICKEN_TEXTURES;
    }
    
    protected float handleRotationFloat(final EntityCorruptedChicken livingBase, final float partialTicks) {
        final float f = livingBase.oFlap + (livingBase.wingRotation - livingBase.oFlap) * partialTicks;
        final float f2 = livingBase.oFlapSpeed + (livingBase.destPos - livingBase.oFlapSpeed) * partialTicks;
        return (MathHelper.func_76126_a(f) + 1.0f) * f2;
    }
    
    static {
        CHICKEN_TEXTURES = new ResourceLocation("textures/entity/chicken.png");
    }
}
