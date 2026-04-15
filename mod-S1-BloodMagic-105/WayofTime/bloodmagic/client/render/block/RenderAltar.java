// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.block;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.client.entity.EntityPlayerSP;
import WayofTime.bloodmagic.util.handler.event.ClientHandler;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.altar.AltarComponent;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.altar.AltarTier;
import net.minecraft.client.renderer.GlStateManager;
import WayofTime.bloodmagic.tile.TileAltar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderAltar extends TileEntitySpecialRenderer<TileAltar>
{
    private static final float MIN_HEIGHT = 0.499f;
    private static final float MAX_HEIGHT = 0.745f;
    
    public void render(final TileAltar tileAltar, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final ItemStack inputStack = tileAltar.func_70301_a(0);
        final float level = tileAltar.getCurrentBlood() / (float)tileAltar.getCapacity();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        if (level > 0.0f) {
            this.renderFluid(level);
        }
        this.renderItem(inputStack);
        GlStateManager.func_179121_F();
        if (tileAltar.getCurrentTierDisplayed() != AltarTier.ONE) {
            this.renderHologram(tileAltar, tileAltar.getCurrentTierDisplayed(), partialTicks);
        }
    }
    
    private void renderFluid(final float fluidLevel) {
        GlStateManager.func_179094_E();
        final Fluid fluid = BlockLifeEssence.getLifeEssence();
        final FluidStack fluidStack = new FluidStack(fluid, 1000);
        GlStateManager.func_179137_b(0.5, (double)(0.499f + fluidLevel * 0.24599999f), 0.5);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        final float size = 0.8f;
        final TextureAtlasSprite fluidStillSprite = Minecraft.func_71410_x().func_147117_R().getTextureExtry(fluid.getStill().toString());
        final int fluidColor = fluid.getColor(fluidStack);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        setGLColorFromInt(fluidColor);
        final double uMin = fluidStillSprite.func_94209_e();
        final double uMax = fluidStillSprite.func_94212_f();
        final double vMin = fluidStillSprite.func_94206_g();
        final double vMax = fluidStillSprite.func_94210_h();
        wr.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        wr.func_181662_b((double)(size / 2.0f), 0.0, (double)(size / 2.0f)).func_187315_a(uMax, vMax).func_181675_d();
        wr.func_181662_b((double)(size / 2.0f), 0.0, (double)(-size / 2.0f)).func_187315_a(uMax, vMin).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), 0.0, (double)(-size / 2.0f)).func_187315_a(uMin, vMin).func_181675_d();
        wr.func_181662_b((double)(-size / 2.0f), 0.0, (double)(size / 2.0f)).func_187315_a(uMin, vMax).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
    }
    
    private void renderItem(final ItemStack stack) {
        final RenderItem itemRenderer = Minecraft.func_71410_x().func_175599_af();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179137_b(0.5, 1.0, 0.5);
            GlStateManager.func_179094_E();
            GlStateManager.func_179140_f();
            final float rotation = (float)(720.0 * (System.currentTimeMillis() & 0x3FFFL) / 16383.0);
            GlStateManager.func_179114_b(rotation, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
            GlStateManager.func_179123_a();
            RenderHelper.func_74519_b();
            itemRenderer.func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
            RenderHelper.func_74518_a();
            GlStateManager.func_179099_b();
            GlStateManager.func_179145_e();
            GlStateManager.func_179121_F();
        }
    }
    
    private void renderHologram(final TileAltar altar, final AltarTier tier, final float partialTicks) {
        final EntityPlayerSP player = Minecraft.func_71410_x().field_71439_g;
        final World world = player.field_70170_p;
        if (tier == AltarTier.ONE) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.6125f);
        final BlockPos vec3 = altar.func_174877_v();
        final double posX = player.field_70142_S + (player.field_70165_t - player.field_70142_S) * partialTicks;
        final double posY = player.field_70137_T + (player.field_70163_u - player.field_70137_T) * partialTicks;
        final double posZ = player.field_70136_U + (player.field_70161_v - player.field_70136_U) * partialTicks;
        for (final AltarComponent altarComponent : tier.getAltarComponents()) {
            final BlockPos vX = vec3.func_177971_a((Vec3i)altarComponent.getOffset());
            final double minX = vX.func_177958_n() - posX;
            final double minY = vX.func_177956_o() - posY;
            final double minZ = vX.func_177952_p() - posZ;
            if (!world.func_180495_p(vX).func_185914_p()) {
                TextureAtlasSprite texture = null;
                switch (altarComponent.getComponent()) {
                    case BLOODRUNE: {
                        texture = ClientHandler.blankBloodRune;
                        break;
                    }
                    case NOTAIR: {
                        texture = ClientHandler.stoneBrick;
                        break;
                    }
                    case GLOWSTONE: {
                        texture = ClientHandler.glowstone;
                        break;
                    }
                    case BLOODSTONE: {
                        texture = ClientHandler.bloodStoneBrick;
                        break;
                    }
                    case BEACON: {
                        texture = ClientHandler.beacon;
                        break;
                    }
                    case CRYSTAL: {
                        texture = ClientHandler.crystalCluster;
                        break;
                    }
                }
                RenderFakeBlocks.drawFakeBlock(texture, minX, minY, minZ);
            }
        }
        GlStateManager.func_179121_F();
    }
    
    private static void setGLColorFromInt(final int color) {
        final float red = (color >> 16 & 0xFF) / 255.0f;
        final float green = (color >> 8 & 0xFF) / 255.0f;
        final float blue = (color & 0xFF) / 255.0f;
        GlStateManager.func_179131_c(red, green, blue, 1.0f);
    }
}
