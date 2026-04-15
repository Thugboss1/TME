// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import slimeknights.mantle.client.book.action.StringActionProcessor;
import slimeknights.mantle.client.gui.book.TextDataRenderer;
import net.minecraft.client.gui.FontRenderer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import slimeknights.mantle.client.book.data.element.TextData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ElementText extends SizedBookElement
{
    public TextData[] text;
    private List<String> tooltip;
    private boolean doAction;
    
    public ElementText(final int x, final int y, final int width, final int height, final String text) {
        this(x, y, width, height, new TextData[] { new TextData(text) });
    }
    
    public ElementText(final int x, final int y, final int width, final int height, final Collection<TextData> text) {
        this(x, y, width, height, (TextData[])text.toArray(new TextData[text.size()]));
    }
    
    public ElementText(final int x, final int y, final int width, final int height, final TextData... text) {
        super(x, y, width, height);
        this.tooltip = new ArrayList<String>();
        this.doAction = false;
        this.text = text;
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        final String action = TextDataRenderer.drawText(this.x, this.y, this.width, this.height, this.text, mouseX, mouseY, fontRenderer, this.tooltip);
        if (this.doAction) {
            this.doAction = false;
            StringActionProcessor.process(action, this.parent);
        }
    }
    
    @Override
    public void drawOverlay(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        if (this.tooltip.size() > 0) {
            TextDataRenderer.drawTooltip(this.tooltip, mouseX, mouseY, fontRenderer);
            this.tooltip.clear();
        }
    }
    
    @Override
    public void mouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (mouseButton == 0) {
            this.doAction = true;
        }
    }
}
