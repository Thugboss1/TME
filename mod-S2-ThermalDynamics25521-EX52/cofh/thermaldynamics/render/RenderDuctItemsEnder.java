// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.render;

import net.minecraft.tileentity.TileEntity;
import codechicken.lib.render.CCModel;
import codechicken.lib.vec.uv.UVTransformation;
import codechicken.lib.render.RenderUtils;
import cofh.thermalfoundation.init.TFFluids;
import cofh.thermaldynamics.block.BlockDuct;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import cofh.core.util.helpers.RenderHelper;
import codechicken.lib.texture.TextureUtils;
import cofh.thermalfoundation.render.shader.ShaderStarfield;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.world.IBlockAccess;
import codechicken.lib.render.CCRenderState;
import cofh.thermaldynamics.duct.item.DuctUnitItem;
import cofh.thermaldynamics.duct.item.GridItem;
import cofh.thermaldynamics.duct.tiles.DuctToken;
import cofh.thermaldynamics.duct.item.DuctUnitItemWarp;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import cofh.core.render.ShaderHelper;
import cofh.thermaldynamics.duct.tiles.TileGrid;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderDuctItemsEnder extends RenderDuctItems
{
    public static final TileEntitySpecialRenderer<TileGrid> INSTANCE;
    private final ShaderHelper.ShaderCallback shaderCallback;
    
    public RenderDuctItemsEnder() {
        this.shaderCallback = new ShaderHelper.ShaderCallback() {
            public void call(final int shader, final boolean newFrame) {
                if (!newFrame) {
                    return;
                }
                final Minecraft mc = Minecraft.func_71410_x();
                final float fov = mc.field_71474_y.field_74334_X * 2.0f;
                ARBShaderObjects.glUniform1fARB(ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"xpos"), mc.field_71439_g.field_70177_z / fov);
                ARBShaderObjects.glUniform1fARB(ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"zpos"), -mc.field_71439_g.field_70125_A / fov);
            }
        };
    }
    
    @Override
    public void render(final TileGrid tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final DuctUnitItemWarp duct = tile.getDuct((DuctToken<DuctUnitItemWarp, GridItem, DuctUnitItem.Cache>)DuctToken.ITEMS);
        if (duct != null && duct.powered) {
            final CCRenderState ccrs = CCRenderState.instance();
            ccrs.reset();
            ccrs.preRenderWorld((IBlockAccess)tile.func_145831_w(), tile.func_174877_v());
            GlStateManager.func_179147_l();
            GlStateManager.func_179120_a(770, 771, 1, 0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int[] connections = RenderDuct.INSTANCE.getDuctConnections(tile);
            drawEnderStarfield(ccrs, x, y, z, connections, partialTicks, duct.centerLine, duct.centerLineSub);
            ccrs.reset();
        }
        else {
            super.render(tile, x, y, z, partialTicks, destroyStage, alpha);
        }
    }
    
    public static void drawEnderStarfield(final CCRenderState ccrs, final double x, final double y, final double z, final int[] connections, final float frame, final int alpha, final int[] alphaSub) {
        if (ShaderHelper.useShaders() || ShaderStarfield.starfieldShader == 0) {
            TextureUtils.changeTexture(ShaderStarfield.starsTexture);
        }
        else {
            TextureUtils.changeTexture(RenderHelper.MC_BLOCK_SHEET);
        }
        final CCModel[] models = RenderDuct.modelFluid[5];
        if (alpha == 0) {
            ShaderStarfield.alpha = 0.0f;
            ShaderHelper.useShader(ShaderStarfield.starfieldShader, (ShaderHelper.ShaderCallback)ShaderStarfield.callback);
            ccrs.startDrawing(7, DefaultVertexFormats.field_176600_a);
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connections[s]].renderDuct() && connections[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal()) {
                    models[s].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(TextureUtils.getBlockTexture(TFFluids.fluidEnder.getStill())));
                }
            }
            models[6].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(TextureUtils.getBlockTexture(TFFluids.fluidEnder.getStill())));
            ccrs.draw();
            ShaderHelper.releaseShader();
        }
        else {
            for (int s = 0; s < 6; ++s) {
                if (BlockDuct.ConnectionType.VALUES[connections[s]].renderDuct() && connections[s] != BlockDuct.ConnectionType.STRUCTURE_CONNECTION.ordinal()) {
                    ShaderStarfield.alpha = RenderDuctItems.getAlphaLevel(alphaSub[s], frame) / 255.0f;
                    ShaderHelper.useShader(ShaderStarfield.starfieldShader, (ShaderHelper.ShaderCallback)ShaderStarfield.callback);
                    ccrs.startDrawing(7, DefaultVertexFormats.field_176600_a);
                    models[s].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(TextureUtils.getBlockTexture(TFFluids.fluidEnder.getStill())));
                    ccrs.draw();
                    ShaderHelper.releaseShader();
                }
            }
            ShaderStarfield.alpha = RenderDuctItems.getAlphaLevel(alpha, frame) / 255.0f;
            ShaderHelper.useShader(ShaderStarfield.starfieldShader, (ShaderHelper.ShaderCallback)ShaderStarfield.callback);
            ccrs.startDrawing(7, DefaultVertexFormats.field_176600_a);
            models[6].render(ccrs, x, y, z, (UVTransformation)RenderUtils.getIconTransformation(TextureUtils.getBlockTexture(TFFluids.fluidEnder.getStill())));
            ccrs.draw();
            ShaderHelper.releaseShader();
        }
    }
    
    static {
        INSTANCE = new RenderDuctItemsEnder();
    }
}
