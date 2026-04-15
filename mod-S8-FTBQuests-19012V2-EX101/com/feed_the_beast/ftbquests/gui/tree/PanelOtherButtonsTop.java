// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui.tree;

import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import net.minecraftforge.fml.common.Loader;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.lib.gui.Panel;

public class PanelOtherButtonsTop extends PanelOtherButtons
{
    public PanelOtherButtonsTop(final Panel panel) {
        super(panel);
    }
    
    public void addWidgets() {
        final int r = this.treeGui.file.getUnclaimedRewards(Minecraft.func_71410_x().field_71439_g.func_110124_au(), this.treeGui.file.self, false);
        if (r > 0) {
            this.add((Widget)new ButtonCollectRewards(this, r));
        }
        if (Loader.isModLoaded("ftbguides")) {
            this.add((Widget)new ButtonOpenGuides(this));
        }
        if (!this.treeGui.file.emergencyItems.isEmpty() && (this.treeGui.file.self != null || this.treeGui.file.canEdit())) {
            this.add((Widget)new ButtonEmergencyItems(this));
        }
        if (!ThemeProperties.WIKI_URL.get().equals("-")) {
            this.add((Widget)new ButtonWiki(this));
        }
    }
    
    public void alignWidgets() {
        this.setPosAndSize(this.treeGui.width - this.width, 1, this.width, this.align(WidgetLayout.VERTICAL));
    }
}
