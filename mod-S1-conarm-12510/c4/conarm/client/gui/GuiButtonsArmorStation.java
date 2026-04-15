// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import slimeknights.tconstruct.library.client.Icons;
import java.io.IOException;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.armor.ArmorCore;
import java.util.Iterator;
import c4.conarm.lib.client.ArmorBuildGuiInfo;
import slimeknights.tconstruct.tools.common.client.GuiButtonItem;
import c4.conarm.lib.ArmoryRegistryClient;
import net.minecraft.item.Item;
import net.minecraft.client.gui.GuiButton;
import slimeknights.mantle.client.gui.GuiMultiModule;
import net.minecraft.inventory.Container;
import slimeknights.tconstruct.tools.common.client.module.GuiSideButtons;

public class GuiButtonsArmorStation extends GuiSideButtons
{
    protected final GuiArmorStation parent;
    protected int selected;
    private int style;
    
    public GuiButtonsArmorStation(final GuiArmorStation parent, final Container container, final int columns) {
        super((GuiMultiModule)parent, container, columns);
        this.selected = 0;
        this.style = 0;
        this.parent = parent;
    }
    
    public void updatePosition(final int parentX, final int parentY, final int parentSizeX, final int parentSizeY) {
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
        int index = 0;
        this.buttonCount = 0;
        final GuiButtonItem<ArmorBuildGuiInfo> button = new GuiButtonArmorRepair(index++, -1, -1);
        this.shiftButton(button, 0, -18 * this.style);
        this.addSideButton((GuiButton)button);
        for (final Item item : this.parent.getBuildableItems()) {
            final ArmorBuildGuiInfo info = ArmoryRegistryClient.getArmorBuildInfoForArmor(item);
            if (info != null) {
                final GuiButtonItem<ArmorBuildGuiInfo> button2 = (GuiButtonItem<ArmorBuildGuiInfo>)new GuiButtonItem(index++, -1, -1, info.armor, (Object)info);
                this.shiftButton(button2, 0, -18 * this.style);
                this.addSideButton((GuiButton)button2);
                if (index - 1 != this.selected) {
                    continue;
                }
                button2.pressed = true;
            }
        }
        super.updatePosition(parentX, parentY, parentSizeX, parentSizeY);
        this.parent.updateGUI();
    }
    
    public void setSelectedButtonByArmor(final ItemStack stack) {
        for (final Object o : this.field_146292_n) {
            if (o instanceof GuiButtonItem) {
                final GuiButtonItem<ArmorBuildGuiInfo> btn = (GuiButtonItem<ArmorBuildGuiInfo>)o;
                btn.pressed = ItemStack.func_77989_b(((ArmorBuildGuiInfo)btn.data).armor, stack);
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
            ((GuiButtonItem)button).pressed = true;
            this.selected = button.field_146127_k;
            this.parent.onArmorSelection((ArmorBuildGuiInfo)((GuiButtonItem)button).data);
        }
    }
    
    public void wood() {
        for (final Object o : this.field_146292_n) {
            this.shiftButton((GuiButtonItem<ArmorBuildGuiInfo>)o, 0, -36);
        }
        this.style = 2;
    }
    
    public void metal() {
        for (final Object o : this.field_146292_n) {
            this.shiftButton((GuiButtonItem<ArmorBuildGuiInfo>)o, 0, -18);
        }
        this.style = 1;
    }
    
    protected void shiftButton(final GuiButtonItem<ArmorBuildGuiInfo> button, final int xd, final int yd) {
        button.setGraphics(Icons.ICON_Button.shift(xd, yd), Icons.ICON_ButtonHover.shift(xd, yd), Icons.ICON_ButtonPressed.shift(xd, yd), Icons.ICON);
    }
}
