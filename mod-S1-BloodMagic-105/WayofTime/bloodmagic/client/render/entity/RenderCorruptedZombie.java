// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelBase;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import net.minecraft.client.renderer.entity.RenderLiving;
import WayofTime.bloodmagic.client.render.entity.layer.LayerWill;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerBipedArmor;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelZombieVillager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedZombie;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderCorruptedZombie extends RenderBiped<EntityCorruptedZombie>
{
    private static final ResourceLocation ZOMBIE_TEXTURES;
    private final ModelZombieVillager zombieVillagerModel;
    
    public RenderCorruptedZombie(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBiped)new ModelZombie(), 0.5f);
        final LayerRenderer<?> layerrenderer = (LayerRenderer<?>)this.field_177097_h.get(0);
        this.zombieVillagerModel = new ModelZombieVillager();
        this.func_177094_a((LayerRenderer)new LayerHeldItem((RenderLivingBase)this));
        final LayerBipedArmor layerbipedarmor = new LayerBipedArmor(this) {
            protected void func_177177_a() {
                this.field_177189_c = (ModelBase)new ModelZombie(0.5f, true);
                this.field_177186_d = (ModelBase)new ModelZombie(1.0f, true);
            }
        };
        this.func_177094_a((LayerRenderer)layerbipedarmor);
        if (layerrenderer instanceof LayerCustomHead) {
            this.field_177097_h.remove(layerrenderer);
            this.func_177094_a((LayerRenderer)new LayerCustomHead(this.zombieVillagerModel.field_78116_c));
        }
        this.field_177097_h.remove(layerbipedarmor);
        this.func_177094_a((LayerRenderer)new LayerWill((net.minecraft.client.renderer.entity.RenderLiving<EntityDemonBase>)this, (ModelBase)new ModelZombie(1.2f, false)));
    }
    
    protected void preRenderCallback(final EntityCorruptedZombie entitylivingbaseIn, final float partialTickTime) {
        super.func_77041_b((EntityLivingBase)entitylivingbaseIn, partialTickTime);
    }
    
    public void doRender(final EntityCorruptedZombie entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityCorruptedZombie entity) {
        return RenderCorruptedZombie.ZOMBIE_TEXTURES;
    }
    
    static {
        ZOMBIE_TEXTURES = new ResourceLocation("textures/entity/zombie/zombie.png");
    }
}
