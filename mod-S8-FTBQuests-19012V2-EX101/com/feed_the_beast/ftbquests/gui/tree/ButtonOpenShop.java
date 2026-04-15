// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class ButtonOpenShop extends ButtonTab
{
    public ButtonOpenShop(final Panel panel) {
        super(panel, I18n.func_135052_a("sidebar_button.ftbmoney.shop", new Object[0]), ThemeProperties.SHOP_ICON.get());
    }
    
    public void addMouseOverText(final List<String> list) {
        list.add(this.getTitle());
        list.add(TextFormatting.GOLD + String.format("\u0398 %,d", NBTUtils.getPersistedData((EntityPlayer)Minecraft.func_71410_x().field_71439_g, false).func_74763_f("ftb_money")));
    }
    
    public void onClicked(final MouseButton button) {
        GuiHelper.playClickSound();
        this.handleClick("custom:ftbmoney:open_gui");
    }
}
