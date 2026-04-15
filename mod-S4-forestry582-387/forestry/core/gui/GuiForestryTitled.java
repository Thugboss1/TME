// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.core.render.ColourProperties;
import forestry.core.utils.Translator;
import forestry.core.tiles.ITitled;
import net.minecraft.inventory.Container;

public abstract class GuiForestryTitled<C extends Container> extends GuiForestry<C>
{
    private final String unlocalizedTitle;
    
    protected GuiForestryTitled(final String texture, final C container, final ITitled titled) {
        super(texture, container);
        this.unlocalizedTitle = titled.getUnlocalizedTitle();
    }
    
    @Override
    protected void func_146976_a(final float f, final int mouseX, final int mouseY) {
        super.func_146976_a(f, mouseX, mouseY);
        final String name = Translator.translateToLocal(this.unlocalizedTitle);
        this.textLayout.line = 6;
        if (this.centeredTitle()) {
            this.textLayout.drawCenteredLine(name, 0, ColourProperties.INSTANCE.get("gui.title"));
        }
        else {
            this.textLayout.drawLine(name, 8, ColourProperties.INSTANCE.get("gui.title"));
        }
        this.bindTexture(this.textureFile);
    }
    
    protected boolean centeredTitle() {
        return true;
    }
}
