// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.item.TinyPotatoRenderEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.common.item.equipment.bauble.ItemFlightTiara;
import vazkii.botania.client.core.handler.MiscellaneousIcons;
import vazkii.botania.client.core.handler.ContributorFancinessHandler;
import vazkii.botania.common.item.block.ItemBlockTinyPotato;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureMap;
import vazkii.botania.client.core.helper.ShaderHelper;
import vazkii.botania.client.core.proxy.ClientProxy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import vazkii.botania.common.item.ModItems;
import java.util.Arrays;
import vazkii.botania.common.item.equipment.bauble.ItemBaubleCosmetic;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.model.ModelTinyPotato;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.common.block.tile.TileTinyPotato;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileTinyPotato extends TileEntitySpecialRenderer<TileTinyPotato>
{
    private static final ResourceLocation texture;
    private static final ResourceLocation textureGrayscale;
    private static final ResourceLocation textureHalloween;
    private static final ModelTinyPotato model;
    private final ItemStack[] cosmetics;
    
    public RenderTileTinyPotato() {
        this.cosmetics = Arrays.stream(ItemBaubleCosmetic.Variants.values()).map(v -> new ItemStack(ModItems.cosmetic, 1, v.ordinal())).toArray(ItemStack[]::new);
    }
    
    private static boolean matches(final String name, final String match) {
        return name.equals(match) || name.startsWith(match + " ");
    }
    
    private static String removeFromFront(final String name, final String match) {
        return name.substring(match.length()).trim();
    }
    
    public void render(@Nonnull final TileTinyPotato potato, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float unused) {
        if (!potato.func_145831_w().func_175668_a(potato.func_174877_v(), false) || potato.func_145831_w().func_180495_p(potato.func_174877_v()).func_177230_c() != ModBlocks.tinyPotato) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(x, y, z);
        final Minecraft mc = Minecraft.func_71410_x();
        mc.field_71446_o.func_110577_a(ClientProxy.dootDoot ? RenderTileTinyPotato.textureHalloween : RenderTileTinyPotato.texture);
        String name = potato.name.toLowerCase().trim();
        boolean usedShader = false;
        if (matches(name, "gaia")) {
            ShaderHelper.useShader(ShaderHelper.doppleganger);
            name = removeFromFront(name, "gaia");
            usedShader = true;
        }
        else if (matches(name, "hot")) {
            ShaderHelper.useShader(ShaderHelper.halo);
            name = removeFromFront(name, "hot");
            usedShader = true;
        }
        else if (matches(name, "magic")) {
            ShaderHelper.useShader(ShaderHelper.enchanterRune);
            name = removeFromFront(name, "magic");
            usedShader = true;
        }
        else if (matches(name, "gold")) {
            ShaderHelper.useShader(ShaderHelper.gold);
            name = removeFromFront(name, "gold");
            usedShader = true;
        }
        else if (matches(name, "snoop")) {
            ShaderHelper.useShader(ShaderHelper.terraPlateRune);
            name = removeFromFront(name, "snoop");
            usedShader = true;
        }
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        final int meta = (potato.func_145831_w() == null) ? 3 : potato.func_145832_p();
        final float rotY = meta * 90.0f - 180.0f;
        GlStateManager.func_179114_b(rotY, 0.0f, 1.0f, 0.0f);
        float jump = (float)potato.jumpTicks;
        if (jump > 0.0f) {
            jump -= partialTicks;
        }
        final float up = (float)(-Math.abs(Math.sin(jump / 10.0f * 3.141592653589793))) * 0.2f;
        final float rotZ = (float)Math.sin(jump / 10.0f * 3.141592653589793) * 2.0f;
        GlStateManager.func_179109_b(0.0f, up, 0.0f);
        GlStateManager.func_179114_b(rotZ, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179094_E();
        final String s2 = name;
        switch (s2) {
            case "pahimar": {
                GlStateManager.func_179152_a(1.0f, 0.3f, 1.0f);
                GlStateManager.func_179109_b(0.0f, 3.5f, 0.0f);
                break;
            }
            case "kyle hyde": {
                mc.field_71446_o.func_110577_a(RenderTileTinyPotato.textureGrayscale);
                break;
            }
            case "dinnerbone":
            case "grumm": {
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(0.0f, -2.625f, 0.0f);
                break;
            }
            case "aureylian": {
                GlStateManager.func_179124_c(1.0f, 0.5f, 1.0f);
                break;
            }
        }
        final boolean render = !name.equals("mami") && !name.equals("soaryn") && (!name.equals("eloraam") || jump == 0.0f);
        if (render) {
            RenderTileTinyPotato.model.render();
        }
        if (name.equals("kingdaddydmac")) {
            GlStateManager.func_179109_b(0.5f, 0.0f, 0.0f);
            RenderTileTinyPotato.model.render();
        }
        if (usedShader) {
            ShaderHelper.releaseShader();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        final float s = 0.2857143f;
        GlStateManager.func_179152_a(s, s, s);
        final EnumFacing potatoFacing = (EnumFacing)potato.func_145831_w().func_180495_p(potato.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.CARDINALS);
        for (int i = 0; i < potato.getSizeInventory(); ++i) {
            final ItemStack stack = potato.getItemHandler().getStackInSlot(i);
            if (!stack.func_190926_b()) {
                GlStateManager.func_179094_E();
                EnumFacing side = EnumFacing.class.getEnumConstants()[i];
                if (side.func_176740_k() != EnumFacing.Axis.Y) {
                    final float sideAngle = side.func_185119_l() - potatoFacing.func_185119_l();
                    side = EnumFacing.func_176733_a((double)sideAngle);
                }
                final boolean block = stack.func_77973_b() instanceof ItemBlock;
                final boolean mySon = stack.func_77973_b() instanceof ItemBlockTinyPotato;
                switch (side) {
                    case UP: {
                        if (mySon) {
                            GlStateManager.func_179109_b(0.0f, 0.6f, 0.5f);
                        }
                        else if (block) {
                            GlStateManager.func_179109_b(0.0f, 0.3f, 0.5f);
                        }
                        GlStateManager.func_179109_b(0.0f, -0.5f, -0.4f);
                        break;
                    }
                    case DOWN: {
                        GlStateManager.func_179137_b(0.0, -2.3, -0.88);
                        if (mySon) {
                            GlStateManager.func_179137_b(0.0, 0.65, 0.6);
                            break;
                        }
                        if (block) {
                            GlStateManager.func_179137_b(0.0, 1.0, 0.6);
                            break;
                        }
                        break;
                    }
                    case NORTH: {
                        GlStateManager.func_179137_b(0.0, -1.9, 0.02);
                        if (mySon) {
                            GlStateManager.func_179137_b(0.0, 1.0, 0.6);
                            break;
                        }
                        if (block) {
                            GlStateManager.func_179137_b(0.0, 1.0, 0.6);
                            break;
                        }
                        break;
                    }
                    case SOUTH: {
                        GlStateManager.func_179137_b(0.0, -1.6, -0.89);
                        if (mySon) {
                            GlStateManager.func_179137_b(0.0, 1.4, 0.5);
                            break;
                        }
                        if (block) {
                            GlStateManager.func_179137_b(0.0, 1.0, 0.5);
                            break;
                        }
                        break;
                    }
                    case EAST: {
                        if (mySon) {
                            GlStateManager.func_179109_b(-0.4f, 0.65f, 0.0f);
                        }
                        else if (block) {
                            GlStateManager.func_179109_b(-0.4f, 0.8f, 0.0f);
                        }
                        else {
                            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                        }
                        GlStateManager.func_179109_b(-0.3f, -1.9f, 0.04f);
                        break;
                    }
                    case WEST: {
                        if (mySon) {
                            GlStateManager.func_179109_b(1.0f, 0.65f, 1.0f);
                        }
                        else if (block) {
                            GlStateManager.func_179109_b(1.0f, 0.8f, 1.0f);
                        }
                        else {
                            GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                        }
                        GlStateManager.func_179109_b(-0.3f, -1.9f, -0.92f);
                        break;
                    }
                }
                if (mySon) {
                    GlStateManager.func_179139_a(1.1, 1.1, 1.1);
                }
                else if (block) {
                    GlStateManager.func_179139_a(0.5, 0.5, 0.5);
                }
                if (block && side != EnumFacing.NORTH) {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                this.renderItem(stack);
                GlStateManager.func_179121_F();
            }
        }
        GlStateManager.func_179121_F();
        if (!name.isEmpty()) {
            ContributorFancinessHandler.firstStart();
            final float scale = 0.25f;
            GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(scale, scale, scale);
            if (name.equals("phi") || name.equals("vazkii")) {
                GlStateManager.func_179109_b(0.45f, 0.0f, 0.4f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 1.0f);
                this.renderIcon(MiscellaneousIcons.INSTANCE.phiFlowerIcon);
                if (name.equals("vazkii")) {
                    GlStateManager.func_179114_b(-20.0f, 1.0f, 0.0f, 1.0f);
                    GlStateManager.func_179152_a(1.25f, 1.25f, 1.25f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179109_b(-1.5f, -1.3f, -0.75f);
                    this.renderIcon(MiscellaneousIcons.INSTANCE.nerfBatIcon);
                }
            }
            else if (name.equals("haighyorkie")) {
                GlStateManager.func_179152_a(1.25f, 1.25f, 1.25f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(-0.5f, -1.2f, -0.4f);
                this.renderIcon(MiscellaneousIcons.INSTANCE.goldfishIcon);
            }
            else if (name.equals("martysgames") || name.equals("marty")) {
                GlStateManager.func_179152_a(0.7f, 0.7f, 0.7f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179109_b(-0.3f, -2.7f, -1.2f);
                GlStateManager.func_179114_b(15.0f, 0.0f, 0.0f, 1.0f);
                this.renderItem(new ItemStack(ModItems.infiniteFruit, 1).func_151001_c("das boot"));
            }
            else if (name.equals("jibril")) {
                GlStateManager.func_179152_a(1.5f, 1.5f, 1.5f);
                GlStateManager.func_179109_b(0.0f, -0.8f, 0.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                ItemFlightTiara.renderHalo(null, partialTicks);
                GlStateManager.func_179084_k();
                GlStateManager.func_179140_f();
            }
            else if (name.equals("kingdaddydmac")) {
                GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179109_b(0.0f, -3.0f, 0.65f);
                this.renderItem(new ItemStack(ModItems.manaRing, 1, 0));
                GlStateManager.func_179109_b(0.0f, 0.0f, -4.0f);
                this.renderItem(new ItemStack(ModItems.manaRing, 1, 0));
                GlStateManager.func_179152_a(0.8f, 0.8f, 0.8f);
                GlStateManager.func_179109_b(1.25f, -1.25f, 2.25f);
                mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
                this.renderBlock(Blocks.field_150414_aQ);
            }
            else if (ContributorFancinessHandler.flowerMap != null && ContributorFancinessHandler.flowerMap.containsKey(name)) {
                final ItemStack icon = ContributorFancinessHandler.flowerMap.getOrDefault(name, ItemStack.field_190927_a);
                if (!icon.func_190926_b()) {
                    mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
                    GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.0f, 0.0f, 0.0f);
                    ShaderHelper.useShader(ShaderHelper.gold);
                    this.renderItem(icon);
                    ShaderHelper.releaseShader();
                }
            }
        }
        GlStateManager.func_179121_F();
        MinecraftForge.EVENT_BUS.post((Event)new TinyPotatoRenderEvent(potato, potato.name, x, y, z, partialTicks, destroyStage));
        GlStateManager.func_179114_b(-rotZ, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179114_b(-rotY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        final RayTraceResult pos = mc.field_71476_x;
        if (!name.isEmpty() && pos != null && pos.func_178782_a() != null && potato.func_174877_v().equals((Object)pos.func_178782_a())) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, -0.6f, 0.0f);
            GlStateManager.func_179114_b(-mc.func_175598_ae().field_78735_i, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(mc.func_175598_ae().field_78732_j, 1.0f, 0.0f, 0.0f);
            final float f = 1.6f;
            final float f2 = 0.016666668f * f;
            GlStateManager.func_179152_a(-f2, -f2, f2);
            GlStateManager.func_179140_f();
            GlStateManager.func_179109_b(0.0f, 0.0f / f2, 0.0f);
            GlStateManager.func_179132_a(false);
            GlStateManager.func_179147_l();
            OpenGlHelper.func_148821_a(770, 771, 1, 0);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder worldrenderer = tessellator.func_178180_c();
            GlStateManager.func_179090_x();
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            int j = mc.field_71466_p.func_78256_a(potato.name) / 2;
            worldrenderer.func_181662_b((double)(-j - 1), -1.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
            worldrenderer.func_181662_b((double)(-j - 1), 8.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
            worldrenderer.func_181662_b((double)(j + 1), 8.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
            worldrenderer.func_181662_b((double)(j + 1), -1.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
            GlStateManager.func_179132_a(true);
            mc.field_71466_p.func_78276_b(potato.name, -mc.field_71466_p.func_78256_a(potato.name) / 2, 0, 16777215);
            if (name.equals("pahimar") || name.equals("soaryn")) {
                GlStateManager.func_179109_b(0.0f, 14.0f, 0.0f);
                final String str = name.equals("pahimar") ? "[WIP]" : "(soon)";
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179147_l();
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
                GlStateManager.func_179090_x();
                worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
                j = mc.field_71466_p.func_78256_a(str) / 2;
                worldrenderer.func_181662_b((double)(-j - 1), -1.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
                worldrenderer.func_181662_b((double)(-j - 1), 8.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
                worldrenderer.func_181662_b((double)(j + 1), 8.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
                worldrenderer.func_181662_b((double)(j + 1), -1.0, 0.0).func_181666_a(0.0f, 0.0f, 0.0f, 0.25f).func_181675_d();
                tessellator.func_78381_a();
                GlStateManager.func_179098_w();
                GlStateManager.func_179132_a(true);
                mc.field_71466_p.func_78276_b(str, -mc.field_71466_p.func_78256_a(str) / 2, 0, 16777215);
            }
            GlStateManager.func_179145_e();
            GlStateManager.func_179084_k();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179152_a(1.0f / -f2, 1.0f / -f2, 1.0f / f2);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
    }
    
    private void renderIcon(final TextureAtlasSprite icon) {
        final float f = icon.func_94209_e();
        final float f2 = icon.func_94212_f();
        final float f3 = icon.func_94206_g();
        final float f4 = icon.func_94210_h();
        IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.0625f);
    }
    
    private void renderItem(final ItemStack stack) {
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.HEAD);
    }
    
    private void renderBlock(final Block block) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        Minecraft.func_71410_x().func_175602_ab().func_175016_a(block.func_176223_P(), 1.0f);
    }
    
    static {
        texture = new ResourceLocation("botania:textures/model/tiny_potato.png");
        textureGrayscale = new ResourceLocation("botania:textures/model/tiny_potato_gray.png");
        textureHalloween = new ResourceLocation("botania:textures/model/tiny_potato_halloween.png");
        model = new ModelTinyPotato();
    }
}
