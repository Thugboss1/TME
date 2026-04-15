// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.BlockCarpet;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import java.awt.Color;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.client.model.ModelSpreader;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.mana.TileSpreader;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileSpreader extends TileEntitySpecialRenderer<TileSpreader>
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureRs;
    private static final ResourceLocation textureDw;
    private static final ResourceLocation textureG;
    private static final ResourceLocation textureHalloween;
    private static final ResourceLocation textureRsHalloween;
    private static final ResourceLocation textureDwHalloween;
    private static final ResourceLocation textureGHalloween;
    private static final ModelSpreader model;
    
    public void render(@Nonnull final TileSpreader spreader, final double d0, final double d1, final double d2, final float ticks, final int digProgress, final float unused) {
        if (!spreader.func_145831_w().func_175668_a(spreader.func_174877_v(), false) || spreader.func_145831_w().func_180495_p(spreader.func_174877_v()).func_177230_c() != ModBlocks.spreader) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179114_b(spreader.rotationX + 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(spreader.rotationY, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
        ResourceLocation r = spreader.isRedstone() ? RenderTileSpreader.textureRs : (spreader.isDreamwood() ? RenderTileSpreader.textureDw : (spreader.isULTRA_SPREADER() ? RenderTileSpreader.textureG : RenderTileSpreader.texture));
        if (ClientProxy.dootDoot) {
            r = (spreader.isRedstone() ? RenderTileSpreader.textureRsHalloween : (spreader.isDreamwood() ? RenderTileSpreader.textureDwHalloween : (spreader.isULTRA_SPREADER() ? RenderTileSpreader.textureGHalloween : RenderTileSpreader.textureHalloween)));
        }
        Minecraft.func_71410_x().field_71446_o.func_110577_a(r);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        final double time = ClientTickHandler.ticksInGame + ticks;
        if (spreader.isULTRA_SPREADER()) {
            final Color color = Color.getHSBColor((float)((time * 5.0 + new Random(spreader.func_174877_v().hashCode()).nextInt(10000)) % 360.0) / 360.0f, 0.4f, 0.9f);
            GlStateManager.func_179124_c(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f);
        }
        RenderTileSpreader.model.render();
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        final double worldTicks = (spreader.func_145831_w() == null) ? 0.0 : time;
        GlStateManager.func_179114_b((float)worldTicks % 360.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, (float)Math.sin(worldTicks / 20.0) * 0.05f, 0.0f);
        RenderTileSpreader.model.renderCube();
        GlStateManager.func_179121_F();
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        final ItemStack stack = spreader.getItemHandler().getStackInSlot(0);
        if (!stack.func_190926_b()) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            stack.func_77973_b();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, -1.0f, -0.4675f);
            GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.NONE);
            GlStateManager.func_179121_F();
        }
        if (spreader.paddingColor != -1) {
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final IBlockState carpet = Blocks.field_150404_cg.func_176223_P().func_177226_a((IProperty)BlockCarpet.field_176330_a, (Comparable)EnumDyeColor.func_176764_b(spreader.paddingColor));
            GlStateManager.func_179109_b(-0.5f, -0.5f, 0.5f);
            final float f = 0.0625f;
            GlStateManager.func_179137_b(0.0, -f - 0.001, 0.0);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(carpet, 1.0f);
            GlStateManager.func_179137_b(0.0, f + 0.001, 0.0);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-0.001, 0.0, 0.0);
            GlStateManager.func_179114_b(270.0f, 0.0f, 0.0f, 1.0f);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(carpet, 1.0f);
            GlStateManager.func_179137_b(0.0, 0.001, 0.0);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, 15.0f * f + 0.001, -0.001);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(carpet, 1.0f);
            GlStateManager.func_179137_b(0.0, -0.001, 0.001);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(15.0f * f + 0.001, (double)f, 0.001);
            GlStateManager.func_179114_b(270.0f, 0.0f, 0.0f, 1.0f);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(carpet, 1.0f);
            GlStateManager.func_179137_b(-0.001, 0.0, -0.001);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-0.001, -1.0f + f + 0.001, -f + 0.001);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            Minecraft.func_71410_x().func_175602_ab().func_175016_a(carpet, 1.0f);
        }
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/spreader_mana.png");
        textureRs = new ResourceLocation("botania:textures/model/spreader_redstone.png");
        textureDw = new ResourceLocation("botania:textures/model/spreader_dreamwood.png");
        textureG = new ResourceLocation("botania:textures/model/spreader_gaia.png");
        textureHalloween = new ResourceLocation("botania:textures/model/spreader_mana_halloween.png");
        textureRsHalloween = new ResourceLocation("botania:textures/model/spreader_redstone_halloween.png");
        textureDwHalloween = new ResourceLocation("botania:textures/model/spreader_dreamwood_halloween.png");
        textureGHalloween = new ResourceLocation("botania:textures/model/spreader_gaia_halloween.png");
        model = new ModelSpreader();
    }
}
