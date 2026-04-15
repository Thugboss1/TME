// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import net.minecraft.client.resources.I18n;
import vazkii.botania.client.core.helper.RenderHelper;
import vazkii.botania.client.core.helper.ShaderHelper;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.common.core.handler.ConfigHandler;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.internal.ShaderCallback;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import net.minecraft.util.ResourceLocation;

public class GuiButtonCategory extends GuiButtonLexicon
{
    private static final ResourceLocation fallbackResource;
    private static final ResourceLocation stencilResource;
    private static boolean boundStencil;
    final GuiLexicon gui;
    private final LexiconCategory category;
    private ResourceLocation resource;
    private float ticksHovered;
    private final float time = 12.0f;
    private final ShaderCallback shaderCallback;
    int activeTex;
    
    public GuiButtonCategory(final int id, final int x, final int y, final GuiLexicon gui, final LexiconCategory category) {
        super(id, x, y, 16, 16, "");
        this.resource = null;
        this.ticksHovered = 0.0f;
        this.shaderCallback = (shader -> {
            final TextureManager r = Minecraft.func_71410_x().field_71446_o;
            final int heightMatchUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"heightMatch");
            final int imageUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"image");
            final int maskUniform = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"mask");
            final float heightMatch = this.ticksHovered / 12.0f;
            OpenGlHelper.func_77473_a(33984);
            GL11.glBindTexture(3553, r.func_110581_b(this.resource).func_110552_b());
            ARBShaderObjects.glUniform1iARB(imageUniform, 0);
            OpenGlHelper.func_77473_a(33984 + ConfigHandler.glSecondaryTextureUnit);
            GlStateManager.func_179098_w();
            GL11.glGetInteger(32873);
            GL11.glBindTexture(3553, r.func_110581_b(GuiButtonCategory.stencilResource).func_110552_b());
            ARBShaderObjects.glUniform1iARB(maskUniform, ConfigHandler.glSecondaryTextureUnit);
            ARBShaderObjects.glUniform1fARB(heightMatchUniform, heightMatch);
            return;
        });
        this.activeTex = 0;
        this.gui = gui;
        this.category = category;
    }
    
    public void func_191745_a(@Nonnull final Minecraft mc, final int mx, final int my, final float partialTicks) {
        final boolean inside = mx >= this.field_146128_h && my >= this.field_146129_i && mx < this.field_146128_h + this.field_146120_f && my < this.field_146129_i + this.field_146121_g;
        if (inside) {
            this.ticksHovered = Math.min(12.0f, this.ticksHovered + this.gui.timeDelta);
        }
        else {
            this.ticksHovered = Math.max(0.0f, this.ticksHovered - this.gui.timeDelta);
        }
        if (this.resource == null) {
            if (this.category == null) {
                this.resource = GuiButtonCategory.fallbackResource;
            }
            else {
                this.resource = this.category.getIcon();
            }
            if (this.resource == null) {
                this.resource = GuiButtonCategory.fallbackResource;
            }
        }
        final float s = 0.03125f;
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (!GuiButtonCategory.boundStencil) {
            mc.field_71446_o.func_110577_a(GuiButtonCategory.stencilResource);
            GuiButtonCategory.boundStencil = true;
        }
        mc.field_71446_o.func_110577_a(this.resource);
        int texture = 0;
        final boolean shaders = ShaderHelper.useShaders();
        if (shaders) {
            OpenGlHelper.func_77473_a(33984 + ConfigHandler.glSecondaryTextureUnit);
            texture = GL11.glGetInteger(32873);
        }
        ShaderHelper.useShader(ShaderHelper.categoryButton, this.shaderCallback);
        RenderHelper.drawTexturedModalRect(this.field_146128_h * 2, this.field_146129_i * 2, this.field_73735_i * 2.0f, 0, 0, 32, 32, s, s);
        ShaderHelper.releaseShader();
        if (shaders) {
            OpenGlHelper.func_77473_a(33984 + ConfigHandler.glSecondaryTextureUnit);
            GL11.glBindTexture(3553, texture);
            OpenGlHelper.func_77473_a(33984);
        }
        GlStateManager.func_179121_F();
        if (inside) {
            this.gui.categoryHighlight = I18n.func_135052_a(this.getTooltipText(), new Object[0]);
        }
    }
    
    private String getTooltipText() {
        if (this.category == null) {
            return "botaniamisc.lexiconIndex";
        }
        return this.category.getUnlocalizedName();
    }
    
    public LexiconCategory getCategory() {
        return this.category;
    }
    
    static {
        fallbackResource = new ResourceLocation("botania:textures/gui/categories/index.png");
        stencilResource = new ResourceLocation("botania:textures/gui/stencil.png");
        GuiButtonCategory.boundStencil = false;
    }
}
