// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.util.math.MathHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.client.model.IPylonModel;
import vazkii.botania.client.core.helper.ShaderHelper;
import java.util.Random;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.client.core.handler.MultiblockRenderHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.api.state.enums.PylonVariant;
import vazkii.botania.client.model.ModelPylonGaia;
import vazkii.botania.client.model.ModelPylonNatura;
import vazkii.botania.client.model.ModelPylonMana;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.multiblock.IMultiblockRenderHook;
import vazkii.botania.common.block.tile.TilePylon;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTilePylon extends TileEntitySpecialRenderer<TilePylon> implements IMultiblockRenderHook
{
    private static final ResourceLocation MANA_TEXTURE;
    private static final ResourceLocation NATURA_TEXTURE;
    private static final ResourceLocation GAIA_TEXTURE;
    private final ModelPylonMana manaModel;
    private final ModelPylonNatura naturaModel;
    private final ModelPylonGaia gaiaModel;
    private static PylonVariant forceVariant;
    
    public RenderTilePylon() {
        this.manaModel = new ModelPylonMana();
        this.naturaModel = new ModelPylonNatura();
        this.gaiaModel = new ModelPylonGaia();
    }
    
    public void render(@Nonnull final TilePylon pylon, final double d0, final double d1, final double d2, final float pticks, final int digProgress, final float unused) {
        final boolean renderingItem = pylon == ForwardingTEISR.DUMMY;
        if (!renderingItem && (!pylon.func_145831_w().func_175668_a(pylon.func_174877_v(), false) || pylon.func_145831_w().func_180495_p(pylon.func_174877_v()).func_177230_c() != ModBlocks.pylon)) {
            return;
        }
        this.renderPylon(pylon, d0, d1, d2, pticks, renderingItem);
    }
    
    private void renderPylon(@Nonnull final TilePylon pylon, final double d0, final double d1, final double d2, final float pticks, final boolean renderingItem) {
        final PylonVariant type = (PylonVariant)(renderingItem ? RenderTilePylon.forceVariant : ModBlocks.pylon.func_176203_a(pylon.func_145832_p()).func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT));
        IPylonModel model = null;
        switch (type) {
            default: {
                model = this.manaModel;
                Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTilePylon.MANA_TEXTURE);
                break;
            }
            case NATURA: {
                model = this.naturaModel;
                Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTilePylon.NATURA_TEXTURE);
                break;
            }
            case GAIA: {
                model = this.gaiaModel;
                Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderTilePylon.GAIA_TEXTURE);
                break;
            }
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        final float a = MultiblockRenderHandler.rendering ? 0.6f : 1.0f;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, a);
        double worldTime = ClientTickHandler.ticksInGame + pticks;
        worldTime += (renderingItem ? 0.0 : new Random(pylon.func_174877_v().hashCode()).nextInt(360));
        GlStateManager.func_179137_b(d0, d1 + (renderingItem ? 1.35 : 1.5), d2);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.5f, 0.0f, -0.5f);
        if (!renderingItem) {
            GlStateManager.func_179114_b((float)worldTime * 1.5f, 0.0f, 1.0f, 0.0f);
        }
        model.renderRing();
        if (!renderingItem) {
            GlStateManager.func_179137_b(0.0, Math.sin(worldTime / 20.0) / 20.0 - 0.025, 0.0);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        if (!renderingItem) {
            GlStateManager.func_179137_b(0.0, Math.sin(worldTime / 20.0) / 17.5, 0.0);
        }
        GlStateManager.func_179109_b(0.5f, 0.0f, -0.5f);
        if (!renderingItem) {
            GlStateManager.func_179114_b((float)(-worldTime), 0.0f, 1.0f, 0.0f);
        }
        GlStateManager.func_179129_p();
        GlStateManager.func_179118_c();
        if (!renderingItem) {
            ShaderHelper.useShader(ShaderHelper.pylonGlow);
        }
        model.renderCrystal();
        if (!renderingItem) {
            ShaderHelper.releaseShader();
        }
        GlStateManager.func_179141_d();
        GlStateManager.func_179089_o();
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
    }
    
    public void renderBlockForMultiblock(final IBlockAccess world, final Multiblock mb, final IBlockState state, final MultiblockComponent comp) {
        RenderTilePylon.forceVariant = (PylonVariant)state.func_177229_b((IProperty)BotaniaStateProps.PYLON_VARIANT);
        GlStateManager.func_179137_b(-0.5, -0.25, -0.5);
        this.renderPylon((TilePylon)comp.getTileEntity(), 0.0, 0.0, 0.0, 0.0f, true);
        RenderTilePylon.forceVariant = PylonVariant.MANA;
    }
    
    public boolean needsTranslate(final IBlockState state) {
        return true;
    }
    
    static {
        MANA_TEXTURE = new ResourceLocation("botania:textures/model/pylon_mana.png");
        NATURA_TEXTURE = new ResourceLocation("botania:textures/model/pylon_natura.png");
        GAIA_TEXTURE = new ResourceLocation("botania:textures/model/pylon_gaia.png");
        RenderTilePylon.forceVariant = PylonVariant.MANA;
    }
    
    public static class ForwardingTEISR extends TileEntityItemStackRenderer
    {
        private static final TilePylon DUMMY;
        private final TileEntityItemStackRenderer compose;
        
        public ForwardingTEISR(final TileEntityItemStackRenderer compose) {
            this.compose = compose;
        }
        
        public void func_192838_a(final ItemStack stack, final float partialTicks) {
            if (stack.func_77973_b() == Item.func_150898_a(ModBlocks.pylon)) {
                RenderTilePylon.forceVariant = PylonVariant.values()[MathHelper.func_76125_a(stack.func_77952_i(), 0, PylonVariant.values().length)];
                TileEntityRendererDispatcher.field_147556_a.func_147549_a((TileEntity)ForwardingTEISR.DUMMY, 0.0, 0.0, 0.0, partialTicks);
            }
            else {
                this.compose.func_192838_a(stack, partialTicks);
            }
        }
        
        static {
            DUMMY = new TilePylon();
        }
    }
}
