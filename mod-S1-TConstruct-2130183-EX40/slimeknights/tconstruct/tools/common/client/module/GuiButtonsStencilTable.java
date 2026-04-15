// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client.module;

import slimeknights.tconstruct.library.client.Icons;
import java.io.IOException;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import slimeknights.tconstruct.tools.common.network.StencilTableSelectionPacket;
import slimeknights.tconstruct.tools.common.inventory.ContainerStencilTable;
import net.minecraft.item.Item;
import java.util.Iterator;
import net.minecraft.client.gui.GuiButton;
import slimeknights.tconstruct.tools.common.client.GuiButtonItem;
import slimeknights.tconstruct.library.client.CustomTextureCreator;
import slimeknights.tconstruct.library.tinkering.MaterialItem;
import slimeknights.tconstruct.library.tools.Pattern;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.mantle.client.gui.GuiMultiModule;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.client.GuiStencilTable;

public class GuiButtonsStencilTable extends GuiSideButtons
{
    public int selected;
    
    public GuiButtonsStencilTable(final GuiStencilTable parent, final Container container, final boolean right) {
        super(parent, container, 4, right);
        this.selected = -1;
    }
    
    public void updatePosition(final int parentX, final int parentY, final int parentSizeX, final int parentSizeY) {
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
        int index = 0;
        this.field_146292_n.clear();
        this.buttonCount = 0;
        for (final ItemStack stencil : TinkerRegistry.getStencilTableCrafting()) {
            final Item part = Pattern.getPartFromTag(stencil);
            if (part != null) {
                if (!(part instanceof MaterialItem)) {
                    continue;
                }
                final ItemStack icon = ((MaterialItem)part).getItemstackWithMaterial(CustomTextureCreator.guiMaterial);
                final GuiButtonItem<ItemStack> button = new GuiButtonItem<ItemStack>(index++, -1, -1, icon, stencil);
                this.shiftButton(button, 0, 18);
                this.addSideButton(button);
                if (index - 1 != this.selected) {
                    continue;
                }
                button.pressed = true;
            }
        }
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
    }
    
    public void setSelectedbuttonByItem(final ItemStack stack) {
        for (final Object o : this.field_146292_n) {
            if (o instanceof GuiButtonItem) {
                final GuiButtonItem<ItemStack> button = (GuiButtonItem<ItemStack>)o;
                button.pressed = ItemStack.func_77989_b((ItemStack)button.data, stack);
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        for (final Object o : this.field_146292_n) {
            if (o instanceof GuiButtonItem) {
                ((GuiButtonItem)o).pressed = false;
            }
        }
        if (button instanceof GuiButtonItem) {
            final GuiButtonItem<ItemStack> buttonItem = (GuiButtonItem<ItemStack>)button;
            buttonItem.pressed = true;
            this.selected = button.field_146127_k;
            final ContainerStencilTable container = (ContainerStencilTable)this.parent.field_147002_h;
            final ItemStack output = buttonItem.data;
            container.setOutput(output.func_77946_l());
            TinkerNetwork.sendToServer((AbstractPacket)new StencilTableSelectionPacket(output));
        }
    }
    
    protected void shiftButton(final GuiButtonItem<ItemStack> button, final int xd, final int yd) {
        button.setGraphics(Icons.ICON_Button.shift(xd, yd), Icons.ICON_ButtonHover.shift(xd, yd), Icons.ICON_ButtonPressed.shift(xd, yd), Icons.ICON);
    }
}
