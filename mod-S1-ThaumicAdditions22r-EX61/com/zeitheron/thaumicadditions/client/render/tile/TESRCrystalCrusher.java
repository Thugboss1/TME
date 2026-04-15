// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.FrictionRotator;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.client.models.ModelCrystalCrusher;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileCrystalCrusher;
import com.zeitheron.hammercore.client.render.tesr.TESR;

public class TESRCrystalCrusher extends TESR<TileCrystalCrusher>
{
    public ResourceLocation texture;
    public ModelCrystalCrusher model;
    
    public TESRCrystalCrusher() {
        this.texture = new ResourceLocation("thaumadditions", "textures/models/crystal_crusher.png");
        this.model = new ModelCrystalCrusher();
    }
    
    public void renderTileEntityAt(final TileCrystalCrusher te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        float lift = te.craftTime / 100.0f * 180.0f;
        lift = (float)Math.sin(Math.toRadians(lift));
        final FrictionRotator cr = te.rotator;
        for (int i = 0; i < ((destroyStage != null) ? 2 : 1); ++i) {
            GL11.glPushMatrix();
            GL11.glTranslated(x + 0.5, y + 1.5, z + 0.5);
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
            this.func_147499_a((i == 1) ? destroyStage : this.texture);
            this.model.shape1.func_78785_a(0.0625f);
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, 0.125f * lift, 0.0f);
            GL11.glRotatef(cr.getActualRotation(partialTicks), 0.0f, 1.0f, 0.0f);
            this.model.shape3.func_78785_a(0.0625f);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
    }
    
    public void renderItem(final ItemStack item) {
        GL11.glPushMatrix();
        GL11.glTranslated(0.5, 1.5, 0.5);
        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        this.func_147499_a(this.texture);
        this.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GL11.glPopMatrix();
    }
}
