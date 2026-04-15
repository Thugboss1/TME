// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay.bookmarks;

import mezz.jei.input.IClickedIngredient;
import java.util.Set;
import mezz.jei.gui.overlay.GuiProperties;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import mezz.jei.gui.PageNavigation;
import java.awt.Rectangle;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IGuiProperties;
import mezz.jei.gui.GuiScreenHelper;
import java.util.List;
import mezz.jei.input.IPaged;
import mezz.jei.input.IShowsRecipeFocuses;

public class LeftAreaDispatcher implements IShowsRecipeFocuses, IPaged
{
    private static final int BORDER_PADDING = 2;
    private static final int NAVIGATION_HEIGHT = 20;
    private final List<ILeftAreaContent> contents;
    private final GuiScreenHelper guiScreenHelper;
    private int current;
    @Nullable
    private IGuiProperties guiProperties;
    private Rectangle naviArea;
    private Rectangle displayArea;
    private final PageNavigation navigation;
    private boolean canShow;
    
    public LeftAreaDispatcher(final GuiScreenHelper guiScreenHelper) {
        this.contents = new ArrayList<ILeftAreaContent>();
        this.current = 0;
        this.naviArea = new Rectangle();
        this.displayArea = new Rectangle();
        this.canShow = false;
        this.guiScreenHelper = guiScreenHelper;
        this.navigation = new PageNavigation(this, false);
    }
    
    public void addContent(final ILeftAreaContent content) {
        this.contents.add(content);
    }
    
    private boolean hasContent() {
        return this.current >= 0 && this.current < this.contents.size();
    }
    
    public void drawScreen(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.canShow && this.hasContent()) {
            this.contents.get(this.current).drawScreen(minecraft, mouseX, mouseY, partialTicks);
            if (this.naviArea.height > 0) {
                this.navigation.draw(minecraft, mouseX, mouseY, partialTicks);
            }
        }
    }
    
    public void drawOnForeground(final GuiContainer gui, final int mouseX, final int mouseY) {
        if (this.canShow && this.hasContent()) {
            this.contents.get(this.current).drawOnForeground(gui, mouseX, mouseY);
        }
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.canShow && this.hasContent()) {
            this.contents.get(this.current).drawTooltips(minecraft, mouseX, mouseY);
        }
    }
    
    public void updateScreen(@Nullable final GuiScreen guiScreen, final boolean forceUpdate) {
        this.canShow = false;
        if (this.hasContent()) {
            final IGuiProperties currentGuiProperties = this.guiScreenHelper.getGuiProperties(guiScreen);
            if (currentGuiProperties == null) {
                this.guiProperties = null;
            }
            else {
                final ILeftAreaContent content = this.contents.get(this.current);
                if (forceUpdate || !GuiProperties.areEqual(this.guiProperties, currentGuiProperties)) {
                    final Set<Rectangle> guiExclusionAreas = this.guiScreenHelper.getGuiExclusionAreas();
                    this.makeDisplayArea(this.guiProperties = currentGuiProperties);
                    content.updateBounds(this.displayArea, guiExclusionAreas);
                    this.canShow = true;
                }
                else {
                    this.canShow = true;
                }
            }
        }
    }
    
    private void makeDisplayArea(final IGuiProperties guiProperties) {
        final int x = 2;
        final int y = 2;
        final int width = guiProperties.getGuiLeft() - 2 - 2;
        final int height = guiProperties.getScreenHeight() - 2 - 2;
        this.displayArea = new Rectangle(2, 2, width, height);
        if (this.contents.size() > 1) {
            this.naviArea = new Rectangle(this.displayArea);
            this.naviArea.height = 20;
            final Rectangle displayArea = this.displayArea;
            displayArea.y += 22;
            final Rectangle displayArea2 = this.displayArea;
            displayArea2.height -= 22;
            this.navigation.updateBounds(this.naviArea);
        }
        else {
            this.naviArea = new Rectangle();
        }
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        if (this.canShow && this.hasContent()) {
            return this.contents.get(this.current).getIngredientUnderMouse(mouseX, mouseY);
        }
        return null;
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return this.canShow && this.hasContent() && this.contents.get(this.current).canSetFocusWithMouse();
    }
    
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int dWheel) {
        if (this.canShow && this.hasContent()) {
            if (this.displayArea.contains(mouseX, mouseY)) {
                return this.contents.get(this.current).handleMouseScrolled(mouseX, mouseY, dWheel);
            }
            if (this.naviArea.contains(mouseX, mouseY)) {
                if (dWheel < 0) {
                    this.nextPage();
                }
                else {
                    this.previousPage();
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean handleMouseClicked(final int mouseX, final int mouseY, final int mouseButton) {
        if (this.canShow && this.hasContent()) {
            if (this.displayArea.contains(mouseX, mouseY)) {
                return this.contents.get(this.current).handleMouseClicked(mouseX, mouseY, mouseButton);
            }
            if (this.naviArea.contains(mouseX, mouseY)) {
                return this.navigation.handleMouseClickedButtons(mouseX, mouseY);
            }
        }
        return false;
    }
    
    @Override
    public boolean nextPage() {
        ++this.current;
        if (this.current >= this.contents.size()) {
            this.current = 0;
        }
        this.navigation.updatePageState();
        return true;
    }
    
    @Override
    public boolean previousPage() {
        --this.current;
        if (this.current < 0) {
            this.current = this.contents.size();
        }
        this.navigation.updatePageState();
        return true;
    }
    
    @Override
    public boolean hasNext() {
        return this.current < this.contents.size() - 1;
    }
    
    @Override
    public boolean hasPrevious() {
        return this.current > 0;
    }
    
    @Override
    public int getPageCount() {
        return this.contents.size();
    }
    
    @Override
    public int getPageNumber() {
        return this.current;
    }
}
