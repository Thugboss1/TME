// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.equipment.bauble;

import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.ForgeHooksClient;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;

public class ItemBaubleCosmetic extends ItemBauble implements ICosmeticBauble
{
    public static final int SUBTYPES;
    private ItemStack renderStack;
    
    public ItemBaubleCosmetic() {
        super("cosmetic");
        this.func_77627_a(true);
        this.renderStack = new ItemStack((Item)this);
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> list) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < ItemBaubleCosmetic.SUBTYPES; ++i) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addHiddenTooltip(final ItemStack stack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        this.addStringToTooltip(I18n.func_135052_a((stack.func_77952_i() == 32) ? "botaniamisc.cosmeticThinking" : "botaniamisc.cosmeticBauble", new Object[0]), stacks);
        super.addHiddenTooltip(stack, world, stacks, flags);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, ItemBaubleCosmetic.SUBTYPES, "cosmetic");
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.TRINKET;
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        this.renderStack = stack;
        if (stack.func_77952_i() >= ItemBaubleCosmetic.SUBTYPES || stack.func_77952_i() < 0) {
            return;
        }
        final Variants variant = Variants.values()[stack.func_77952_i()];
        if (type == IBaubleRender.RenderType.HEAD) {
            IBaubleRender.Helper.translateToHeadLevel(player);
            IBaubleRender.Helper.translateToFace();
            IBaubleRender.Helper.defaultTransforms();
            switch (variant) {
                case RED_GLASSES: {
                    GlStateManager.func_179139_a(1.25, 1.25, 1.25);
                    GlStateManager.func_179109_b(0.0f, -0.085f, 0.045f);
                    this.renderItem();
                    break;
                }
                case ENGINEER_GOGGLES: {
                    GlStateManager.func_179139_a(1.25, 1.25, 1.25);
                    GlStateManager.func_179109_b(0.0f, -0.085f, 0.045f);
                    this.renderItem();
                    break;
                }
                case EYEPATCH: {
                    this.scale(0.55f);
                    GlStateManager.func_179109_b(-0.45f, -0.25f, 0.0f);
                    this.renderItem();
                    break;
                }
                case WICKED_EYEPATCH: {
                    this.scale(0.55f);
                    GlStateManager.func_179109_b(0.45f, -0.25f, 0.0f);
                    this.renderItem();
                    break;
                }
                case RED_RIBBONS: {
                    this.scale(0.9f);
                    GlStateManager.func_179109_b(0.0f, 0.75f, 1.0f);
                    this.renderItem();
                    break;
                }
                case PINK_FLOWER_BUD: {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.4f, 0.6f, 0.45f);
                    this.renderItem();
                    break;
                }
                case POLKA_DOTTED_BOWS: {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.65f, 0.3f, 0.5f);
                    this.renderItem();
                    GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f);
                    this.renderItem();
                    break;
                }
                case BLUE_BUTTERFLY: {
                    GlStateManager.func_179109_b(-0.75f, 0.1f, 1.0f);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179114_b(45.0f, 0.0f, 1.0f, 0.0f);
                    this.renderItem();
                    GlStateManager.func_179121_F();
                    GlStateManager.func_179109_b(0.0f, 0.0f, -0.75f);
                    GlStateManager.func_179114_b(-45.0f, 0.0f, 1.0f, 0.0f);
                    this.renderItem();
                    break;
                }
                case CAT_EARS: {
                    GlStateManager.func_179109_b(0.0f, 0.25f, 0.25f);
                    this.renderItem();
                    break;
                }
                case GOOGLY_EYES: {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179152_a(1.5f, 1.5f, 1.0f);
                    GlStateManager.func_179109_b(0.0f, -0.05f, 0.0f);
                    this.renderItem();
                    break;
                }
                case CLOCK_EYE: {
                    this.scale(0.75f);
                    GlStateManager.func_179109_b(-0.25f, -0.1f, 0.0f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                    this.renderItem();
                    break;
                }
                case UNICORN_HORN: {
                    this.scale(1.25f);
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
                    this.renderItem();
                    break;
                }
                case DEVIL_HORNS: {
                    GlStateManager.func_179109_b(0.0f, 0.2f, 0.25f);
                    this.renderItem();
                    break;
                }
                case HYPER_PLUS: {
                    this.scale(0.35f);
                    GlStateManager.func_179109_b(-0.7f, 1.0f, -0.5f);
                    this.renderItem();
                    GlStateManager.func_179109_b(1.45f, 0.0f, 0.0f);
                    this.renderItem();
                    break;
                }
                case ANCIENT_MASK: {
                    this.scale(1.25f);
                    GlStateManager.func_179109_b(0.0f, 0.025f, 0.01f);
                    this.renderItem();
                    break;
                }
                case EERIE_MASK: {
                    this.renderItem();
                    break;
                }
                case ALIEN_ANTENNA: {
                    this.scale(0.9f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.0f, 0.75f, -1.0f);
                    this.renderItem();
                    break;
                }
                case ANAGLYPH_GLASSES: {
                    this.scale(1.25f);
                    GlStateManager.func_179109_b(0.0f, -0.025f, 0.0f);
                    this.renderItem();
                    break;
                }
                case ORANGE_SHADES: {
                    this.scale(1.25f);
                    GlStateManager.func_179109_b(0.0f, 0.04f, 0.0f);
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179112_b(770, 771);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.7f);
                    this.renderItem();
                    break;
                }
                case GROUCHO_GLASSES: {
                    this.scale(1.5f);
                    GlStateManager.func_179109_b(0.0f, -0.2125f, 0.0f);
                    this.renderItem();
                    break;
                }
                case THICK_EYEBROWS: {
                    this.scale(0.5f);
                    GlStateManager.func_179109_b(-0.4f, 0.05f, 0.0f);
                    this.renderItem();
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(-0.775f, 0.0f, 0.0f);
                    this.renderItem();
                    break;
                }
                case TINY_POTATO_MASK: {
                    this.scale(1.25f);
                    GlStateManager.func_179109_b(0.0f, 0.025f, 0.0f);
                    this.renderItem();
                    break;
                }
                case QUESTGIVER_MARK: {
                    this.scale(0.8f);
                    GlStateManager.func_179109_b(0.0f, 1.0f, 0.3f);
                    this.renderItem();
                    break;
                }
                case THINKING_HAND: {
                    this.scale(0.9f);
                    GlStateManager.func_179109_b(0.2f, -0.5f, 0.0f);
                    GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
                    GlStateManager.func_179114_b(15.0f, 0.0f, 0.0f, 1.0f);
                    this.renderItem();
                    break;
                }
            }
        }
        else {
            IBaubleRender.Helper.rotateIfSneaking(player);
            IBaubleRender.Helper.translateToChest();
            IBaubleRender.Helper.defaultTransforms();
            switch (variant) {
                case BLACK_BOWTIE: {
                    GlStateManager.func_179109_b(0.0f, 0.15f, 0.0f);
                    this.renderItem();
                    break;
                }
                case BLACK_TIE: {
                    GlStateManager.func_179109_b(0.0f, -0.15f, 0.0f);
                    this.renderItem();
                    break;
                }
                case PUFFY_SCARF: {
                    GlStateManager.func_179109_b(0.0f, -0.15f, 0.0f);
                    this.renderItem();
                    break;
                }
                case WITCH_PIN: {
                    this.scale(0.35f);
                    GlStateManager.func_179109_b(-0.35f, 0.35f, 0.15f);
                    this.renderItem();
                    break;
                }
                case DEVIL_TAIL: {
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.5f, -0.75f, 0.0f);
                    this.renderItem();
                    break;
                }
                case KAMUI_EYE: {
                    this.scale(0.9f);
                    GlStateManager.func_179109_b(0.9f, 0.35f, 0.0f);
                    this.renderItem();
                    GlStateManager.func_179109_b(-1.3f, -0.5f, 0.5f);
                    GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
                    GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
                    this.renderKamuiBlack();
                    break;
                }
                case FOUR_LEAF_CLOVER: {
                    this.scale(0.5f);
                    GlStateManager.func_179109_b(0.35f, 0.3f, -0.075f);
                    this.renderItem();
                    break;
                }
                case BOTANIST_EMBLEM: {
                    this.scale(0.5f);
                    GlStateManager.func_179109_b(0.0f, -0.75f, 0.0f);
                    this.renderItem();
                    break;
                }
                case LUSITANIC_SHIELD: {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                    GlStateManager.func_179109_b(0.035f, -0.2f, 0.55f);
                    GlStateManager.func_179114_b(8.0f, 0.0f, 0.0f, 1.0f);
                    this.renderItem();
                    break;
                }
            }
        }
    }
    
    public void scale(final float f) {
        GlStateManager.func_179152_a(f, f, f);
    }
    
    public void renderItem() {
        GlStateManager.func_179094_E();
        Minecraft.func_71410_x().func_175599_af().func_181564_a(this.renderStack, ItemCameraTransforms.TransformType.NONE);
        GlStateManager.func_179121_F();
    }
    
    public void renderKamuiBlack() {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        Minecraft.func_71410_x().field_71446_o.func_110581_b(TextureMap.field_110575_b).func_174936_b(false, false);
        IBakedModel model = Minecraft.func_71410_x().func_175599_af().func_175037_a().func_178089_a(this.renderStack);
        GlStateManager.func_179091_B();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179120_a(770, 771, 1, 0);
        GlStateManager.func_179094_E();
        model = ForgeHooksClient.handleCameraTransforms(model, ItemCameraTransforms.TransformType.NONE, false);
        this.renderModel(model, this.renderStack, -16777140);
        GlStateManager.func_187407_a(GlStateManager.CullFace.BACK);
        GlStateManager.func_179121_F();
        GlStateManager.func_179101_C();
        GlStateManager.func_179084_k();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        Minecraft.func_71410_x().field_71446_o.func_110581_b(TextureMap.field_110575_b).func_174935_a();
    }
    
    private void renderModel(final IBakedModel model, final ItemStack stack, final int color) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_176599_b);
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            this.renderQuads(worldrenderer, model.func_188616_a((IBlockState)null, enumfacing, 0L), color, stack);
        }
        this.renderQuads(worldrenderer, model.func_188616_a((IBlockState)null, (EnumFacing)null, 0L), color, stack);
        tessellator.func_78381_a();
    }
    
    private void renderQuads(final BufferBuilder renderer, final List<BakedQuad> quads, final int color, final ItemStack stack) {
        final boolean flag = color == -1 && !stack.func_190926_b();
        for (int i = 0, j = quads.size(); i < j; ++i) {
            final BakedQuad bakedquad = quads.get(i);
            int k = color;
            if (flag && bakedquad.func_178212_b()) {
                k = Minecraft.func_71410_x().getItemColors().func_186728_a(stack, bakedquad.func_178211_c());
                if (EntityRenderer.field_78517_a) {
                    k = TextureUtil.func_177054_c(k);
                }
                k |= 0xFF000000;
            }
            LightUtil.renderQuadColor(renderer, bakedquad, k);
        }
    }
    
    static {
        SUBTYPES = Variants.values().length;
    }
    
    public enum Variants
    {
        BLACK_BOWTIE, 
        BLACK_TIE, 
        RED_GLASSES, 
        PUFFY_SCARF, 
        ENGINEER_GOGGLES, 
        EYEPATCH, 
        WICKED_EYEPATCH, 
        RED_RIBBONS, 
        PINK_FLOWER_BUD, 
        POLKA_DOTTED_BOWS, 
        BLUE_BUTTERFLY, 
        CAT_EARS, 
        WITCH_PIN, 
        DEVIL_TAIL, 
        KAMUI_EYE, 
        GOOGLY_EYES, 
        FOUR_LEAF_CLOVER, 
        CLOCK_EYE, 
        UNICORN_HORN, 
        DEVIL_HORNS, 
        HYPER_PLUS, 
        BOTANIST_EMBLEM, 
        ANCIENT_MASK, 
        EERIE_MASK, 
        ALIEN_ANTENNA, 
        ANAGLYPH_GLASSES, 
        ORANGE_SHADES, 
        GROUCHO_GLASSES, 
        THICK_EYEBROWS, 
        LUSITANIC_SHIELD, 
        TINY_POTATO_MASK, 
        QUESTGIVER_MARK, 
        THINKING_HAND;
    }
}
