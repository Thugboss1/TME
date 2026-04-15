// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import java.util.List;
import java.util.Collection;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.FontRenderer;
import slimeknights.mantle.client.book.data.SectionData;

public class ElementSection extends SizedBookElement
{
    public static final int IMG_SIZE = 32;
    public static final int WIDTH = 42;
    public static final int HEIGHT = 42;
    private SectionData section;
    
    public ElementSection(final int x, final int y, final SectionData section) {
        super(x, y, 42, 42);
        this.section = section;
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        final boolean unlocked = this.section.isUnlocked(this.parent.advancementCache);
        final boolean hover = this.isHovered(mouseX, mouseY);
        if (this.section.icon != null) {
            final int iconX = this.x + 21 - 16;
            final int iconY = this.y + 21 - 16;
            if (hover) {
                func_73734_a(iconX, iconY, iconX + 32, iconY + 32, this.parent.book.appearance.hoverColor);
            }
            if (unlocked) {
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, hover ? 1.0f : 0.5f);
            }
            else {
                final float r = (this.parent.book.appearance.lockedSectionColor >> 16 & 0xFF) / 255.0f;
                final float g = (this.parent.book.appearance.lockedSectionColor >> 8 & 0xFF) / 255.0f;
                final float b = (this.parent.book.appearance.lockedSectionColor & 0xFF) / 255.0f;
                GlStateManager.func_179131_c(r, g, b, 0.75f);
            }
            if (this.section.icon.item == null) {
                if (this.section.icon.location != null) {
                    this.renderEngine.func_110577_a(this.section.icon.location);
                    func_152125_a(iconX, iconY, (float)this.section.icon.u, (float)this.section.icon.v, this.section.icon.uw, this.section.icon.vh, 32, 32, (float)this.section.icon.texWidth, (float)this.section.icon.texHeight);
                }
            }
            else {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b((float)iconX, (float)iconY, 0.0f);
                GlStateManager.func_179152_a(2.0f, 2.0f, 1.0f);
                RenderHelper.func_74520_c();
                this.mc.func_175599_af().func_180450_b((ItemStack)this.section.icon.item.getItems().get(0), 0, 0);
                RenderHelper.func_74518_a();
                GlStateManager.func_179121_F();
            }
        }
        if (this.section.parent.appearance.drawSectionListText) {
            final int textW = fontRenderer.func_78256_a(this.section.getTitle());
            final int textX = this.x + 21 - textW / 2;
            final int textY = this.y + 42 - fontRenderer.field_78288_b / 2;
            fontRenderer.func_78276_b(this.section.getTitle(), textX, textY, hover ? -16777216 : 2130706432);
        }
    }
    
    @Override
    public void drawOverlay(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        if (this.section != null && this.isHovered(mouseX, mouseY)) {
            final List<String> text = new ArrayList<String>();
            text.add(this.section.getTitle());
            if (!this.section.isUnlocked(this.parent.advancementCache)) {
                text.add(TextFormatting.RED + "Locked");
                text.add("Requirements:");
                text.addAll(this.section.requirements);
            }
            this.drawHoveringText(text, mouseX, mouseY, fontRenderer);
        }
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 0 && this.section != null && this.section.isUnlocked(this.parent.advancementCache) && this.isHovered(mouseX, mouseY)) {
            this.parent.openPage(this.parent.book.getFirstPageNumber(this.section, this.parent.advancementCache));
        }
    }
}
