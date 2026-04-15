// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.entities;

import net.minecraft.client.model.ModelBase;
import de.teamlapen.vampirism.client.render.LayerHeldItemVillager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import de.teamlapen.vampirism.client.model.ModelVillagerWithArms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderVillager;

@SideOnly(Side.CLIENT)
public class RenderHunterVillager extends RenderVillager
{
    public RenderHunterVillager(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.field_177097_h.clear();
        this.field_77045_g = (ModelBase)new ModelVillagerWithArms(0.0f);
        this.func_177094_a((LayerRenderer)new LayerCustomHead(this.func_177087_b().field_78191_a));
        this.func_177094_a((LayerRenderer)new LayerHeldItemVillager(this));
    }
}
