// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.FrictionRotator;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.client.models.ModelAuraCharger;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileAuraCharger;
import com.zeitheron.hammercore.client.render.tesr.TESR;

public class TESRAuraCharger extends TESR<TileAuraCharger>
{
    public ResourceLocation texture;
    public ModelAuraCharger model;
    
    public TESRAuraCharger() {
        this.texture = new ResourceLocation("thaumadditions", "textures/models/aura_charger.png");
        this.model = new ModelAuraCharger();
    }
    
    public void renderTileEntityAt(final TileAuraCharger te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        final FrictionRotator cr = te.rotator;
        for (int i = 0; i < ((destroyStage != null) ? 2 : 1); ++i) {
            GL11.glPushMatrix();
            GL11.glTranslated(x + 0.5, y + 1.5, z + 0.5);
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
            this.func_147499_a((i == 1) ? destroyStage : this.texture);
            this.model.shape1.func_78785_a(0.0625f);
            GL11.glPushMatrix();
            GL11.glRotatef(cr.getActualRotation(partialTicks), 0.0f, 1.0f, 0.0f);
            this.model.shape2.func_78785_a(0.0625f);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
    }
    
    public void renderItem(final ItemStack item) {
        GL11.glPushMatrix();
        GL11.glTranslated(0.5, 2.25, 0.5);
        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        GL11.glScaled(1.5, 1.5, 1.5);
        this.func_147499_a(this.texture);
        this.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GL11.glPopMatrix();
    }
}
