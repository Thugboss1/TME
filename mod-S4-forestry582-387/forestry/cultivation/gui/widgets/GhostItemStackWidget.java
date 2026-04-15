// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.gui.widgets;

import javax.annotation.Nullable;
import forestry.core.gui.tooltips.ToolTip;
import forestry.core.utils.Translator;
import java.util.Locale;
import forestry.api.farming.FarmDirection;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import forestry.core.render.ColourProperties;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import forestry.core.gui.widgets.WidgetManager;
import net.minecraft.inventory.Slot;
import forestry.core.gui.widgets.ItemStackWidget;

public class GhostItemStackWidget extends ItemStackWidget
{
    private final Slot slot;
    
    public GhostItemStackWidget(final WidgetManager widgetManager, final int xPos, final int yPos, final ItemStack itemStack, final Slot slot) {
        super(widgetManager, xPos, yPos, itemStack);
        this.slot = slot;
    }
    
    @Override
    public void draw(final int startX, final int startY) {
        if (!this.slot.func_75216_d()) {
            super.draw(startX, startY);
        }
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        final String directionString = this.getDirectionString();
        if (!directionString.isEmpty()) {
            final FontRenderer fontRenderer = this.manager.minecraft.field_71466_p;
            fontRenderer.func_175063_a(this.getDirectionString(), (float)(this.xPos + startX + 5), (float)(this.yPos + startY + 4), ColourProperties.INSTANCE.get("gui.screen"));
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.5f);
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        textureManager.func_110577_a(this.manager.gui.textureFile);
        this.manager.gui.func_73729_b(this.xPos + startX, this.yPos + startY, 206, 0, 16, 16);
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
    }
    
    private String getDirectionString() {
        if (this.slot.getSlotIndex() >= 8 || this.slot.getSlotIndex() < 4) {
            return "";
        }
        final int index = this.slot.getSlotIndex() % 4;
        final FarmDirection direction = FarmDirection.values()[index];
        final String directionString = direction.toString().toLowerCase(Locale.ENGLISH);
        return Translator.translateToLocal("for.gui.planter." + directionString);
    }
    
    @Nullable
    @Override
    public ToolTip getToolTip(final int mouseX, final int mouseY) {
        return null;
    }
}
