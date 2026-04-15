// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.entity.converted.EntityConvertedCreature;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderConvertedCreature extends Render<EntityConvertedCreature>
{
    public static boolean renderOverlay;
    
    public RenderConvertedCreature(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityConvertedCreature entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        final EntityCreature creature = entity.getOldCreature();
        if (creature != null) {
            creature.field_70128_L = false;
            RenderConvertedCreature.renderOverlay = true;
            this.field_76990_c.func_188391_a((Entity)creature, x, y, z, entityYaw, partialTicks, false);
            RenderConvertedCreature.renderOverlay = false;
            creature.field_70128_L = true;
        }
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityConvertedCreature entity) {
        return null;
    }
    
    static {
        RenderConvertedCreature.renderOverlay = false;
    }
}
