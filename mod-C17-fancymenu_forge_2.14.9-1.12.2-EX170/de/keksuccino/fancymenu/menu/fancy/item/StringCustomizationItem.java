// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.item;

import java.io.IOException;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderParser;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;

public class StringCustomizationItem extends CustomizationItemBase
{
    public float scale;
    public boolean shadow;
    public Alignment alignment;
    public String valueRaw;
    
    public StringCustomizationItem(final PropertiesSection item) {
        super(item);
        this.scale = 1.0f;
        this.shadow = false;
        this.alignment = Alignment.LEFT;
        if (this.action != null && this.action.equalsIgnoreCase("addtext")) {
            this.valueRaw = item.getEntryValue("value");
            this.updateValue();
            final String sh = item.getEntryValue("shadow");
            if (sh != null && sh.equalsIgnoreCase("true")) {
                this.shadow = true;
            }
            final String sc = item.getEntryValue("scale");
            if (sc != null && MathUtils.isFloat(sc)) {
                this.scale = Float.parseFloat(sc);
            }
            final String al = item.getEntryValue("alignment");
            if (al != null) {
                if (al.equalsIgnoreCase("right")) {
                    this.alignment = Alignment.RIGHT;
                }
                if (al.equalsIgnoreCase("centered")) {
                    this.alignment = Alignment.CENTERED;
                }
            }
        }
    }
    
    protected void updateValue() {
        if (this.valueRaw != null) {
            if (!CustomizationItemBase.isEditorActive()) {
                this.value = PlaceholderParser.replacePlaceholders(this.valueRaw);
            }
            else {
                this.value = StringUtils.convertFormatCodes(this.valueRaw, "&", "§");
            }
        }
        this.setWidth((int)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.value) * this.scale));
        this.setHeight((int)(Minecraft.func_71410_x().field_71466_p.field_78288_b * this.scale));
    }
    
    @Override
    public void render(final GuiScreen menu) throws IOException {
        if (!this.shouldRender()) {
            return;
        }
        this.updateValue();
        final int x = this.getPosX(menu);
        final int y = this.getPosY(menu);
        final FontRenderer font = Minecraft.func_71410_x().field_71466_p;
        GlStateManager.func_179147_l();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(this.scale, this.scale, this.scale);
        if (this.shadow) {
            font.func_175063_a("§f" + this.value, (float)x, (float)y, 0x0 | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
        }
        else {
            font.func_78276_b("§f" + this.value, x, y, 0x0 | MathHelper.func_76123_f(this.opacity * 255.0f) << 24);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
    }
    
    @Override
    public int getPosX(final GuiScreen menu) {
        int x = super.getPosX(menu);
        if (this.value != null) {
            if (this.alignment == Alignment.CENTERED) {
                x -= (int)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.value) / 2 * this.scale);
            }
            else if (this.alignment == Alignment.RIGHT) {
                x -= (int)(Minecraft.func_71410_x().field_71466_p.func_78256_a(this.value) * this.scale);
            }
        }
        x /= (int)this.scale;
        return x;
    }
    
    @Override
    public int getPosY(final GuiScreen menu) {
        return (int)(super.getPosY(menu) / this.scale);
    }
}
