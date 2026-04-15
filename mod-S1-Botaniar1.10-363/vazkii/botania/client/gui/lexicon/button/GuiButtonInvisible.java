// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui.lexicon.button;

import vazkii.botania.common.lib.LibMisc;
import net.minecraft.util.text.TextFormatting;
import vazkii.botania.client.core.helper.FontHelper;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.ClientTickHandler;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.core.handler.PersistentVariableHelper;
import net.minecraft.item.ItemStack;
import vazkii.botania.client.gui.lexicon.GuiLexiconIndex;
import net.minecraft.util.ResourceLocation;

public class GuiButtonInvisible extends GuiButtonLexicon
{
    private static final ResourceLocation dogResource;
    final GuiLexiconIndex gui;
    public ItemStack displayStack;
    public boolean dog;
    float timeHover;
    boolean enableDog;
    double dogPos;
    
    public GuiButtonInvisible(final GuiLexiconIndex gui, final int par1, final int par2, final int par3, final int par4, final int par5, final String par6Str) {
        super(par1, par2, par3, par4, par5, par6Str);
        this.displayStack = ItemStack.field_190927_a;
        this.dog = false;
        this.timeHover = 0.0f;
        this.enableDog = false;
        this.dogPos = 0.0;
        this.gui = gui;
    }
    
    public void click() {
        this.enableDog = true;
        PersistentVariableHelper.dog = true;
        PersistentVariableHelper.saveSafe();
    }
    
    public void func_191745_a(@Nonnull final Minecraft par1Minecraft, final int par2, final int par3, final float partialTicks) {
        if (this.enableDog) {
            this.dogPos += ClientTickHandler.delta * 10.0f;
            par1Minecraft.field_71446_o.func_110577_a(GuiButtonInvisible.dogResource);
            final float f = 0.015625f;
            GlStateManager.func_179137_b(this.dogPos, 0.0, 0.0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            RenderHelper.drawTexturedModalRect(0, this.field_146129_i, this.field_73735_i + 10.0f, (this.dogPos % 100.0 < 50.0) ? 23 : 0, 0, 23, 19, f, f);
            this.field_146128_h = (int)Math.max(this.field_146128_h, this.dogPos + 10.0);
            GlStateManager.func_179137_b(-this.dogPos, 0.0, 0.0);
        }
        this.field_146123_n = (par2 >= this.field_146128_h && par3 >= this.field_146129_i && par2 < this.field_146128_h + this.field_146120_f && par3 < this.field_146129_i + this.field_146121_g);
        final int k = this.func_146114_a(this.field_146123_n);
        final boolean showStack = !this.displayStack.func_190926_b() && !this.field_146126_j.isEmpty();
        if (!this.field_146126_j.isEmpty() && k == 2) {
            this.timeHover = Math.min(5.0f, this.timeHover + this.gui.timeDelta);
            this.gui.setHoveredButton(this);
        }
        else {
            this.timeHover = Math.max(0.0f, this.timeHover - this.gui.timeDelta);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179118_c();
        int color = 0;
        final String format = FontHelper.getFormatFromString(this.field_146126_j);
        if (format.length() > 1) {
            char key = format.charAt(format.length() - 1);
            if (key == 'o' && format.length() > 3) {
                key = format.charAt(1);
            }
            for (TextFormatting ecf : TextFormatting.class.getEnumConstants()) {
                if (ecf.toString().indexOf(ecf.toString().length() - 1) == key) {
                    if (ecf.ordinal() > 15) {
                        ecf = TextFormatting.BLACK;
                    }
                    color = LibMisc.CONTROL_CODE_COLORS[ecf.ordinal()];
                    break;
                }
            }
        }
        final int maxalpha = 34;
        final int alpha = Math.min(maxalpha, (int)(this.timeHover / 4.0f * maxalpha));
        func_73734_a(this.field_146128_h - 5, this.field_146129_i, (int)(this.field_146128_h - 5 + this.timeHover * 24.0f), this.field_146129_i + this.field_146121_g, alpha << 24 | color);
        GlStateManager.func_179141_d();
        final boolean unicode = par1Minecraft.field_71466_p.func_82883_a();
        par1Minecraft.field_71466_p.func_78264_a(true);
        par1Minecraft.field_71466_p.func_78276_b(this.field_146126_j, this.field_146128_h + (showStack ? 7 : 0), this.field_146129_i + (this.field_146121_g - 8) / 2, 0);
        par1Minecraft.field_71466_p.func_78264_a(unicode);
        if (showStack) {
            GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
            net.minecraft.client.renderer.RenderHelper.func_74520_c();
            GlStateManager.func_179091_B();
            par1Minecraft.func_175599_af().func_175042_a(this.displayStack, this.field_146128_h * 2 - 6, this.field_146129_i * 2 + 4);
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
            GlStateManager.func_179147_l();
        }
        GlStateManager.func_179121_F();
    }
    
    static {
        dogResource = new ResourceLocation("botania:textures/gui/dog.png");
    }
}
