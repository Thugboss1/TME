// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.opf.block.TileEntityPicFrame;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class PicTileRenderer extends TileEntitySpecialRenderer<TileEntityPicFrame>
{
    public static void applyDirection(final EnumFacing direction) {
        int rotation = 0;
        switch (direction) {
            case EAST: {
                rotation = 0;
                break;
            }
            case NORTH: {
                rotation = 90;
                break;
            }
            case SOUTH: {
                rotation = 270;
                break;
            }
            case WEST: {
                rotation = 180;
                break;
            }
            case UP: {
                GL11.glRotated(90.0, 1.0, 0.0, 0.0);
                GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
                break;
            }
            case DOWN: {
                GL11.glRotated(-90.0, 1.0, 0.0, 0.0);
                GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
                break;
            }
        }
        GL11.glRotated((double)rotation, 0.0, 1.0, 0.0);
    }
    
    public static void renderTileEntityAt(final TileEntityPicFrame frame, final double x, final double y, final double z, final float partialTicks, final int meta, final boolean isLittle) {
        if (!frame.url.equals("")) {
            if (frame.isTextureLoaded()) {
                final int textureID = frame.texture.getTextureID();
                if (textureID != -1 && frame.transparency > 0.0f) {
                    final float sizeX = frame.sizeX;
                    final float sizeY = frame.sizeY;
                    GlStateManager.func_179147_l();
                    OpenGlHelper.func_148821_a(770, 771, 1, 0);
                    GlStateManager.func_179140_f();
                    GlStateManager.func_179131_c(frame.brightness, frame.brightness, frame.brightness, frame.transparency);
                    GlStateManager.func_179144_i(textureID);
                    GL11.glTexParameteri(3553, 10241, 9728);
                    GL11.glTexParameteri(3553, 10240, 9728);
                    GlStateManager.func_179094_E();
                    GL11.glTranslated(x + 0.5, y + 0.5, z + 0.5);
                    final EnumFacing direction = EnumFacing.func_82600_a(meta);
                    applyDirection(direction);
                    if (direction == EnumFacing.UP || direction == EnumFacing.DOWN) {
                        GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    }
                    double posX = -0.5 + sizeX / 2.0;
                    if (frame.posX == 1) {
                        posX = 0.0;
                    }
                    else if (frame.posX == 2) {
                        posX = -posX;
                    }
                    double posY = -0.5 + sizeY / 2.0;
                    if (frame.posY == 1) {
                        posY = 0.0;
                    }
                    else if (frame.posY == 2) {
                        posY = -posY;
                    }
                    if ((frame.rotation == 1 || frame.rotation == 3) && (frame.posX == 2 ^ frame.posY == 2)) {
                        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
                    }
                    GL11.glRotated((double)(frame.rotation * 90), 1.0, 0.0, 0.0);
                    GL11.glRotated((double)frame.rotationX, 0.0, 1.0, 0.0);
                    GL11.glRotated((double)frame.rotationY, 0.0, 0.0, 1.0);
                    GL11.glTranslated(-0.945, posY, posX);
                    GlStateManager.func_179091_B();
                    GL11.glScaled(1.0, (double)frame.sizeY, (double)frame.sizeX);
                    GL11.glBegin(9);
                    GL11.glNormal3f(1.0f, 0.0f, 0.0f);
                    GL11.glTexCoord3f(frame.flippedY ? 0.0f : 1.0f, frame.flippedX ? 0.0f : 1.0f, 0.0f);
                    GL11.glVertex3f(0.5f, -0.5f, -0.5f);
                    GL11.glTexCoord3f(frame.flippedY ? 0.0f : 1.0f, frame.flippedX ? 1.0f : 0.0f, 0.0f);
                    GL11.glVertex3f(0.5f, 0.5f, -0.5f);
                    GL11.glTexCoord3f(frame.flippedY ? 1.0f : 0.0f, frame.flippedX ? 1.0f : 0.0f, 0.0f);
                    GL11.glVertex3f(0.5f, 0.5f, 0.5f);
                    GL11.glTexCoord3f(frame.flippedY ? 1.0f : 0.0f, frame.flippedX ? 0.0f : 1.0f, 0.0f);
                    GL11.glVertex3f(0.5f, -0.5f, 0.5f);
                    GL11.glEnd();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179101_C();
                    GlStateManager.func_179084_k();
                    GlStateManager.func_179145_e();
                }
            }
            else {
                frame.loadTexture();
            }
        }
    }
    
    public void render(final TileEntityPicFrame frame, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        renderTileEntityAt(frame, x, y, z, partialTicks, frame.func_145832_p(), false);
    }
    
    public boolean isGlobalRenderer(final TileEntityPicFrame te) {
        return te.sizeX > 16.0f || te.sizeY > 16.0f;
    }
}
