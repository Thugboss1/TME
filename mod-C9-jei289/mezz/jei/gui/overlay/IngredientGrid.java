// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.overlay;

import mezz.jei.gui.ingredients.GuiItemStackGroup;
import mezz.jei.input.ClickedIngredient;
import javax.annotation.Nullable;
import mezz.jei.input.MouseHelper;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.network.packets.PacketJei;
import net.minecraft.client.entity.EntityPlayerSP;
import mezz.jei.JustEnoughItems;
import mezz.jei.network.packets.PacketDeletePlayerItem;
import mezz.jei.input.IClickedIngredient;
import mezz.jei.runtime.JeiRuntime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import mezz.jei.util.GiveMode;
import mezz.jei.Internal;
import mezz.jei.gui.TooltipRenderer;
import mezz.jei.util.Translator;
import mezz.jei.render.IngredientRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.util.MathUtil;
import mezz.jei.render.IngredientListSlot;
import mezz.jei.config.Config;
import java.util.Collection;
import mezz.jei.render.IngredientListBatchRenderer;
import java.awt.Rectangle;
import mezz.jei.input.IShowsRecipeFocuses;

public class IngredientGrid implements IShowsRecipeFocuses
{
    private static final int INGREDIENT_PADDING = 1;
    public static final int INGREDIENT_WIDTH;
    public static final int INGREDIENT_HEIGHT;
    private final GridAlignment alignment;
    private Rectangle area;
    protected final IngredientListBatchRenderer guiIngredientSlots;
    
    public IngredientGrid(final GridAlignment alignment) {
        this.area = new Rectangle();
        this.alignment = alignment;
        this.guiIngredientSlots = new IngredientListBatchRenderer();
    }
    
    public int size() {
        return this.guiIngredientSlots.size();
    }
    
    public boolean updateBounds(final Rectangle availableArea, final int minWidth, final Collection<Rectangle> exclusionAreas) {
        final int columns = Math.min(availableArea.width / IngredientGrid.INGREDIENT_WIDTH, Config.getMaxColumns());
        final int rows = availableArea.height / IngredientGrid.INGREDIENT_HEIGHT;
        final int ingredientsWidth = columns * IngredientGrid.INGREDIENT_WIDTH;
        final int width = Math.max(ingredientsWidth, minWidth);
        final int height = rows * IngredientGrid.INGREDIENT_HEIGHT;
        int x;
        if (this.alignment == GridAlignment.LEFT) {
            x = availableArea.x + (availableArea.width - width);
        }
        else {
            x = availableArea.x;
        }
        final int y = availableArea.y + (availableArea.height - height) / 2;
        final int xOffset = x + Math.max(0, (width - ingredientsWidth) / 2);
        this.area = new Rectangle(x, y, width, height);
        this.guiIngredientSlots.clear();
        if (rows == 0 || columns < 4) {
            return false;
        }
        for (int row = 0; row < rows; ++row) {
            final int y2 = y + row * IngredientGrid.INGREDIENT_HEIGHT;
            for (int column = 0; column < columns; ++column) {
                final int x2 = xOffset + column * IngredientGrid.INGREDIENT_WIDTH;
                final IngredientListSlot ingredientListSlot = new IngredientListSlot(x2, y2, 1);
                final Rectangle stackArea = ingredientListSlot.getArea();
                final boolean blocked = MathUtil.intersects(exclusionAreas, stackArea);
                ingredientListSlot.setBlocked(blocked);
                this.guiIngredientSlots.add(ingredientListSlot);
            }
        }
        return true;
    }
    
    public Rectangle getArea() {
        return this.area;
    }
    
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY) {
        GlStateManager.func_179084_k();
        this.guiIngredientSlots.render(minecraft);
        if (!this.shouldDeleteItemOnClick(minecraft, mouseX, mouseY) && this.isMouseOver(mouseX, mouseY)) {
            final IngredientRenderer hovered = this.guiIngredientSlots.getHovered(mouseX, mouseY);
            if (hovered != null) {
                hovered.drawHighlight();
            }
        }
        GlStateManager.func_179141_d();
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.isMouseOver(mouseX, mouseY)) {
            if (this.shouldDeleteItemOnClick(minecraft, mouseX, mouseY)) {
                final String deleteItem = Translator.translateToLocal("jei.tooltip.delete.item");
                TooltipRenderer.drawHoveringText(minecraft, deleteItem, mouseX, mouseY);
            }
            else {
                final IngredientRenderer hovered = this.guiIngredientSlots.getHovered(mouseX, mouseY);
                if (hovered != null) {
                    hovered.drawTooltip(minecraft, mouseX, mouseY);
                }
            }
        }
    }
    
    private boolean shouldDeleteItemOnClick(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (Config.isDeleteItemsInCheatModeActive()) {
            final EntityPlayer player = (EntityPlayer)minecraft.field_71439_g;
            if (player != null) {
                final ItemStack itemStack = player.field_71071_by.func_70445_o();
                if (!itemStack.func_190926_b()) {
                    final JeiRuntime runtime = Internal.getRuntime();
                    if (runtime == null || !runtime.getRecipesGui().isOpen()) {
                        final GiveMode giveMode = Config.getGiveMode();
                        if (giveMode == GiveMode.MOUSE_PICKUP) {
                            final IClickedIngredient<?> ingredientUnderMouse = this.getIngredientUnderMouse(mouseX, mouseY);
                            if (ingredientUnderMouse != null && ingredientUnderMouse.getValue() instanceof ItemStack) {
                                final ItemStack value = (ItemStack)ingredientUnderMouse.getValue();
                                if (ItemHandlerHelper.canItemStacksStack(itemStack, value)) {
                                    return false;
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.area.contains(mouseX, mouseY);
    }
    
    public boolean handleMouseClicked(final int mouseX, final int mouseY) {
        if (this.isMouseOver(mouseX, mouseY)) {
            final Minecraft minecraft = Minecraft.func_71410_x();
            if (this.shouldDeleteItemOnClick(minecraft, mouseX, mouseY)) {
                final EntityPlayerSP player = minecraft.field_71439_g;
                if (player != null) {
                    final ItemStack itemStack = player.field_71071_by.func_70445_o();
                    if (!itemStack.func_190926_b()) {
                        player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
                        final PacketJei packet = new PacketDeletePlayerItem(itemStack);
                        JustEnoughItems.getProxy().sendPacketToServer(packet);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @Nullable
    public IIngredientListElement getElementUnderMouse() {
        final IngredientRenderer hovered = this.guiIngredientSlots.getHovered(MouseHelper.getX(), MouseHelper.getY());
        if (hovered != null) {
            return hovered.getElement();
        }
        return null;
    }
    
    @Nullable
    @Override
    public IClickedIngredient<?> getIngredientUnderMouse(final int mouseX, final int mouseY) {
        if (this.isMouseOver(mouseX, mouseY)) {
            final ClickedIngredient<?> clicked = this.guiIngredientSlots.getIngredientUnderMouse(mouseX, mouseY);
            if (clicked != null) {
                clicked.setAllowsCheating();
            }
            return clicked;
        }
        return null;
    }
    
    @Override
    public boolean canSetFocusWithMouse() {
        return true;
    }
    
    static {
        INGREDIENT_WIDTH = GuiItemStackGroup.getWidth(1);
        INGREDIENT_HEIGHT = GuiItemStackGroup.getHeight(1);
    }
}
