// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.client.model.ModelBase;
import mekanism.client.model.ModelRobit;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.entity.EntityRobit;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderRobit extends RenderLiving<EntityRobit>
{
    public RenderRobit(final RenderManager renderManager) {
        super(renderManager, (ModelBase)new ModelRobit(), 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(@Nonnull final EntityRobit robit) {
        if (Math.abs(robit.field_70165_t - robit.field_70169_q) + Math.abs(robit.field_70165_t - robit.field_70169_q) > 0.001 && robit.field_70173_aa % 3 == 0) {
            robit.texTick = !robit.texTick;
        }
        return MekanismUtils.getResource(MekanismUtils.ResourceType.RENDER, "Robit" + (robit.texTick ? "2" : "") + ".png");
    }
}
