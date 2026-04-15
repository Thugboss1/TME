// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.client.render.entity.layer.LayerAlchemyCircle;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import WayofTime.bloodmagic.client.render.entity.layer.LayerWill;
import WayofTime.bloodmagic.client.render.model.ModelCorruptedSheep;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import WayofTime.bloodmagic.client.render.entity.layer.LayerCorruptedSheepWool;
import net.minecraft.client.model.ModelBase;
import WayofTime.bloodmagic.client.render.model.ModelCorruptedSheep2;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCorruptedSheep extends RenderLiving<EntityCorruptedSheep>
{
    private static final ResourceLocation SHEARED_SHEEP_TEXTURES;
    
    public RenderCorruptedSheep(final RenderManager renderManagerIn) {
        super(renderManagerIn, (ModelBase)new ModelCorruptedSheep2(0.0f), 0.7f);
        this.func_177094_a((LayerRenderer)new LayerCorruptedSheepWool(this));
        this.func_177094_a((LayerRenderer)new LayerWill((net.minecraft.client.renderer.entity.RenderLiving<EntityDemonBase>)this, (ModelBase)new ModelCorruptedSheep(1.1f)));
        this.func_177094_a((LayerRenderer)new LayerWill((net.minecraft.client.renderer.entity.RenderLiving<EntityDemonBase>)this, (ModelBase)new ModelCorruptedSheep2(1.1f)));
        this.func_177094_a((LayerRenderer)new LayerAlchemyCircle());
    }
    
    protected ResourceLocation getEntityTexture(final EntityCorruptedSheep entity) {
        return RenderCorruptedSheep.SHEARED_SHEEP_TEXTURES;
    }
    
    static {
        SHEARED_SHEEP_TEXTURES = new ResourceLocation("textures/entity/sheep/sheep.png");
    }
}
