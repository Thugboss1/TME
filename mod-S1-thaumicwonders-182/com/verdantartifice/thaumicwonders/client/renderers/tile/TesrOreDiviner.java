// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.tile;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.item.EntityItem;
import org.lwjgl.opengl.GL11;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class TesrOreDiviner extends TileEntitySpecialRenderer<TileOreDiviner>
{
    public void render(final TileOreDiviner te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        if (te != null && te.func_145831_w() != null && te.getSearchStack() != null && !te.getSearchStack().func_190926_b()) {
            final int rem = (int)(te.func_145831_w().func_72820_D() % 360L);
            GL11.glPushMatrix();
            GL11.glTranslated(x + 0.5, y + 0.0625, z + 0.5);
            GL11.glScaled(0.75, 0.75, 0.75);
            GL11.glRotated((double)rem, 0.0, 1.0, 0.0);
            final ItemStack stack = te.getSearchStack().func_77946_l();
            stack.func_190920_e(1);
            final EntityItem ei = new EntityItem(te.func_145831_w(), 0.0, 0.0, 0.0, stack);
            ei.field_70290_d = 0.0f;
            final RenderManager renderManager = Minecraft.func_71410_x().func_175598_ae();
            renderManager.func_188391_a((Entity)ei, 0.0, 0.0, 0.0, 0.0f, 0.0f, false);
            GL11.glPopMatrix();
        }
    }
}
