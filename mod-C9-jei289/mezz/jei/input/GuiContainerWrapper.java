// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.GuiScreen;
import java.awt.Rectangle;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import mezz.jei.gui.GuiScreenHelper;

public class GuiContainerWrapper implements IShowsRecipeFocuses
{
    private final GuiScreenHelper guiScreenHelper;
    
    public GuiContainerWrapper(final GuiScreenHelper guiScreenHelper) {
        this.guiScreenHelper = guiScreenHelper;
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        final GuiScreen guiScreen = Minecraft.func_71410_x().field_71462_r;
        if (!(guiScreen instanceof GuiContainer)) {
            return null;
        }
        final GuiContainer guiContainer = (GuiContainer)guiScreen;
        final Slot slotUnderMouse = guiContainer.getSlotUnderMouse();
        if (slotUnderMouse != null) {
            final ItemStack stack = slotUnderMouse.func_75211_c();
            if (!stack.func_190926_b()) {
                final Rectangle slotArea = new Rectangle(slotUnderMouse.field_75223_e, slotUnderMouse.field_75221_f, 16, 16);
                return ClickedIngredient.create(stack, slotArea);
            }
        }
        return this.guiScreenHelper.getPluginsIngredientUnderMouse(guiContainer, mouseX, mouseY);
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return false;
    }
}
