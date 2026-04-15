// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.gui;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import java.io.IOException;
import net.minecraft.client.gui.toasts.IToast;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.gui.toasts.SystemToast;
import org.lwjgl.input.Keyboard;
import java.util.Iterator;
import java.util.Comparator;
import java.util.Collection;
import java.util.HashMap;
import java.util.ArrayList;
import com.latmod.mods.itemfilters.api.StringValueFilterVariant;
import java.util.Map;
import net.minecraft.client.gui.GuiTextField;
import com.latmod.mods.itemfilters.api.IStringValueFilter;
import net.minecraft.client.gui.GuiScreen;

public class GuiEditStringValueFilter extends GuiScreen
{
    public final IStringValueFilter filter;
    public final Runnable save;
    private GuiTextField nameField;
    private final Map<String, StringValueFilterVariant> variants;
    private final ArrayList<StringValueFilterVariant> visibleVariants;
    private int selectedVariant;
    
    public GuiEditStringValueFilter(final IStringValueFilter f, final Runnable s) {
        this.selectedVariant = -1;
        this.filter = f;
        this.save = s;
        this.variants = new HashMap<String, StringValueFilterVariant>();
        for (final StringValueFilterVariant variant : this.filter.getValueVariants()) {
            this.variants.put(variant.id, variant);
        }
        (this.visibleVariants = new ArrayList<StringValueFilterVariant>(this.variants.values())).sort(null);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        Keyboard.enableRepeatEvents(true);
        final int i = this.field_146294_l / 2;
        final int j = this.field_146295_m / 2;
        (this.nameField = new GuiTextField(0, this.field_146289_q, i - 52, j - 6, 104, 12)).func_146193_g(-1);
        this.nameField.func_146204_h(-1);
        this.nameField.func_146185_a(false);
        this.nameField.func_146180_a(this.filter.getValue());
        this.nameField.func_146195_b(true);
        this.updateVariants();
    }
    
    public void func_146281_b() {
        Keyboard.enableRepeatEvents(false);
    }
    
    private void updateVariants() {
        if (!this.variants.isEmpty()) {
            this.visibleVariants.clear();
            final String txt = this.nameField.func_146179_b().toLowerCase();
            if (txt.isEmpty()) {
                this.visibleVariants.addAll(this.variants.values());
            }
            else {
                for (final StringValueFilterVariant variant : this.variants.values()) {
                    if (variant.id.toLowerCase().contains(txt) || variant.title.toLowerCase().contains(txt)) {
                        this.visibleVariants.add(variant);
                    }
                }
            }
            this.visibleVariants.sort(null);
            this.selectedVariant = -1;
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 28) {
            final String text = (this.visibleVariants.size() == 1) ? this.visibleVariants.get(0).id : ((this.selectedVariant == -1) ? this.nameField.func_146179_b() : this.visibleVariants.get(this.selectedVariant).id);
            if (this.variants.isEmpty() || text.isEmpty() || this.variants.containsKey(text)) {
                this.filter.setValue(text);
                this.save.run();
                this.field_146297_k.func_147108_a((GuiScreen)null);
                if (this.field_146297_k.field_71462_r == null) {
                    this.field_146297_k.func_71381_h();
                }
                final StringValueFilterVariant variant = this.variants.get(text);
                this.field_146297_k.func_193033_an().func_192988_a((IToast)new SystemToast(SystemToast.Type.TUTORIAL_HINT, (ITextComponent)new TextComponentString("Value changed!"), (ITextComponent)(text.isEmpty() ? null : new TextComponentString((variant == null) ? text : variant.getTitle()))));
            }
            else {
                this.field_146297_k.func_193033_an().func_192988_a((IToast)new SystemToast(SystemToast.Type.TUTORIAL_HINT, (ITextComponent)new TextComponentString("Invalid string!"), (ITextComponent)null));
            }
        }
        else if (keyCode == 15) {
            ++this.selectedVariant;
            if (this.selectedVariant == this.visibleVariants.size() || 14 + this.selectedVariant * 10 >= this.field_146295_m) {
                this.selectedVariant = 0;
            }
        }
        else if (this.nameField.func_146201_a(typedChar, keyCode)) {
            this.updateVariants();
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseButton == 1) {
            this.nameField.func_146180_a("");
            this.updateVariants();
        }
        else {
            this.nameField.func_146192_a(mouseX, mouseY, mouseButton);
        }
        if (!this.nameField.func_146206_l()) {
            this.nameField.func_146195_b(true);
        }
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
        if (!this.variants.isEmpty()) {
            this.func_73731_b(this.field_146289_q, "Variants [" + this.visibleVariants.size() + "]:", 4, 4, -1);
            for (int i = 0; i < this.visibleVariants.size(); ++i) {
                final StringValueFilterVariant variant = this.visibleVariants.get(i);
                this.func_73731_b(this.field_146289_q, variant.getTitle(), variant.icon.func_190926_b() ? 4 : 14, 14 + i * 10, (i == this.selectedVariant) ? -256 : -1);
                if (!variant.icon.func_190926_b()) {
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(4.0f, (float)(14 + i * 10), 0.0f);
                    GlStateManager.func_179152_a(0.5f, 0.5f, 1.0f);
                    this.field_73735_i = 100.0f;
                    this.field_146296_j.field_77023_b = 100.0f;
                    GlStateManager.func_179126_j();
                    RenderHelper.func_74520_c();
                    this.field_146296_j.func_184391_a((EntityLivingBase)this.field_146297_k.field_71439_g, variant.icon, 0, 0);
                    this.field_146296_j.func_180453_a(this.field_146289_q, variant.icon, 0, 0, "");
                    this.field_146296_j.field_77023_b = 0.0f;
                    this.field_73735_i = 0.0f;
                    GlStateManager.func_179121_F();
                }
                if (14 + i * 10 >= this.field_146295_m) {
                    break;
                }
            }
        }
        this.nameField.func_146194_f();
    }
}
