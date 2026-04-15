// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.client.models.ModelCrystalBore;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileCrystalBore;
import com.zeitheron.hammercore.client.render.tesr.TESR;

public class TESRCrystalBore extends TESR<TileCrystalBore>
{
    public ResourceLocation texture;
    public ModelCrystalBore model;
    
    public TESRCrystalBore() {
        this.texture = new ResourceLocation("thaumadditions", "textures/models/crystal_bore.png");
        this.model = new ModelCrystalBore();
    }
    
    public void renderTileEntityAt(final TileCrystalBore te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        if (te.face == null) {
            return;
        }
        GL11.glPushMatrix();
        this.translateFromOrientation(x, y, z, te.face.func_176734_d());
        GL11.glTranslatef(0.0f, -0.5f, 0.0f);
        for (int i = 0; i < ((destroyStage != null) ? 2 : 1); ++i) {
            this.func_147499_a((i == 1) ? destroyStage : this.texture);
            this.model.render(te.rotator.getActualRotation(partialTicks));
        }
        GL11.glPopMatrix();
    }
    
    public void renderItem(final ItemStack item) {
        GL11.glPushMatrix();
        GL11.glTranslated(0.5, 1.5, 0.5);
        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        this.func_147499_a(this.texture);
        this.model.render(0.0f);
        GL11.glPopMatrix();
    }
}
