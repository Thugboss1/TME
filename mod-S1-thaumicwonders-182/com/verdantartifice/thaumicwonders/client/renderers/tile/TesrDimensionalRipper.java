// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.tile;

import thaumcraft.client.lib.UtilsFX;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import thaumcraft.client.lib.ender.ShaderHelper;
import org.lwjgl.opengl.GL11;
import thaumcraft.common.lib.utils.BlockStateUtils;
import net.minecraft.tileentity.TileEntity;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import thaumcraft.client.lib.ender.ShaderCallback;
import net.minecraft.util.ResourceLocation;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileDimensionalRipper;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TesrDimensionalRipper extends TileEntitySpecialRenderer<TileDimensionalRipper>
{
    private static final ResourceLocation STARS_TEXTURE;
    private final ShaderCallback shaderCallback;
    
    public TesrDimensionalRipper() {
        this.shaderCallback = new ShaderCallback() {
            public void call(final int shader) {
                final Minecraft mc = Minecraft.func_71410_x();
                final int x = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"yaw");
                ARBShaderObjects.glUniform1fARB(x, (float)(mc.field_71439_g.field_70177_z * 3.141592653589793 / 180.0));
                final int z = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"pitch");
                ARBShaderObjects.glUniform1fARB(z, -(float)(mc.field_71439_g.field_70125_A * 3.141592653589793 / 180.0));
            }
        };
    }
    
    public void render(final TileDimensionalRipper te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        if (BlockStateUtils.isEnabled(te.func_145832_p())) {
            GL11.glPushMatrix();
            this.func_147499_a(TesrDimensionalRipper.STARS_TEXTURE);
            ShaderHelper.useShader(ShaderHelper.endShader, this.shaderCallback);
            GL11.glPushMatrix();
            GL11.glTranslated(x + 0.5, y + 0.5, z + 0.5);
            switch (BlockStateUtils.getFacing(te.func_145832_p())) {
                case DOWN: {
                    GL11.glRotated(180.0, 1.0, 0.0, 0.0);
                    break;
                }
                case NORTH: {
                    GL11.glRotated(90.0, -1.0, 0.0, 0.0);
                    break;
                }
                case SOUTH: {
                    GL11.glRotated(90.0, 1.0, 0.0, 0.0);
                    break;
                }
                case WEST: {
                    GL11.glRotated(90.0, 0.0, 0.0, 1.0);
                    break;
                }
                case EAST: {
                    GL11.glRotated(90.0, 0.0, 0.0, -1.0);
                    break;
                }
            }
            GL11.glPushMatrix();
            GL11.glTranslated(0.0, 0.375, 0.0);
            GlStateManager.func_179132_a(false);
            for (final EnumFacing face : EnumFacing.values()) {
                GL11.glPushMatrix();
                GL11.glRotatef(90.0f, (float)(-face.func_96559_d()), (float)face.func_82601_c(), (float)(-face.func_82599_e()));
                if (face.func_82599_e() < 0) {
                    GL11.glTranslated(0.0, 0.0, 0.126);
                    GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                }
                else {
                    GL11.glTranslated(0.0, 0.0, -0.126);
                }
                GL11.glRotatef(90.0f, 0.0f, 0.0f, -1.0f);
                GL11.glScaled(0.25, 0.25, 0.25);
                UtilsFX.renderQuadCentered(1, 1, 0, 1.0f, 1.0f, 1.0f, 1.0f, 200, 1, 1.0f);
                GL11.glPopMatrix();
            }
            GL11.glPopMatrix();
            GL11.glPopMatrix();
            GlStateManager.func_179132_a(true);
            ShaderHelper.releaseShader();
            GL11.glPopMatrix();
        }
    }
    
    static {
        STARS_TEXTURE = new ResourceLocation("textures/entity/end_portal.png");
    }
}
