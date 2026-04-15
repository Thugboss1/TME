// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.gui.elements;

import forestry.climatology.gui.GuiHabitatFormer;
import net.minecraft.client.gui.FontRenderer;
import forestry.core.gui.GuiUtil;
import net.minecraft.client.Minecraft;
import forestry.core.items.EnumElectronTube;
import forestry.core.ModuleCore;
import java.util.function.Consumer;
import net.minecraft.item.ItemStack;
import forestry.core.gui.Drawable;
import forestry.core.gui.elements.ButtonElement;

public class HabitatFormerButton extends ButtonElement
{
    private static final Drawable ENABLED_BUTTON;
    private static final Drawable DISABLED_BUTTON;
    private final ItemStack iconStack;
    
    public HabitatFormerButton(final int xPos, final int yPos, final boolean selectionButton, final Consumer<Boolean> onClicked) {
        super(xPos, yPos, 22, 22, HabitatFormerButton.DISABLED_BUTTON, HabitatFormerButton.ENABLED_BUTTON, button -> onClicked.accept(selectionButton));
        this.iconStack = (selectionButton ? ModuleCore.getItems().tubes.get(EnumElectronTube.GOLD, 1) : ModuleCore.getItems().gearBronze);
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        super.drawElement(mouseX, mouseY);
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        GuiUtil.drawItemStack(fontRenderer, this.iconStack, 3, 3);
    }
    
    static {
        ENABLED_BUTTON = new Drawable(GuiHabitatFormer.TEXTURE, 234, 0, 22, 22);
        DISABLED_BUTTON = new Drawable(GuiHabitatFormer.TEXTURE, 212, 0, 22, 22);
    }
}
