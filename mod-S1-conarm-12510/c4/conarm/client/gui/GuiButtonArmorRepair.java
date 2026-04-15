// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import slimeknights.tconstruct.library.client.Icons;
import net.minecraft.client.Minecraft;
import slimeknights.tconstruct.library.Util;
import c4.conarm.lib.client.ArmorBuildGuiInfo;
import slimeknights.tconstruct.tools.common.client.GuiButtonItem;

public class GuiButtonArmorRepair extends GuiButtonItem<ArmorBuildGuiInfo>
{
    public static final ArmorBuildGuiInfo info;
    
    public GuiButtonArmorRepair(final int buttonId, final int x, final int y) {
        super(buttonId, x, y, Util.translate("gui.repair", new Object[0]), (Object)GuiButtonArmorRepair.info);
    }
    
    protected void drawIcon(final Minecraft mc) {
        mc.func_110434_K().func_110577_a(Icons.ICON);
        Icons.ICON_Anvil.draw(this.field_146128_h, this.field_146129_i);
    }
    
    static {
        final int x = 33;
        final int y = 42;
        (info = new ArmorBuildGuiInfo()).addSlotPosition(x, y);
        GuiButtonArmorRepair.info.addSlotPosition(x - 18, y + 20);
        GuiButtonArmorRepair.info.addSlotPosition(x - 22, y - 5);
        GuiButtonArmorRepair.info.addSlotPosition(x, y - 23);
        GuiButtonArmorRepair.info.addSlotPosition(x + 22, y - 5);
        GuiButtonArmorRepair.info.addSlotPosition(x + 18, y + 20);
    }
}
