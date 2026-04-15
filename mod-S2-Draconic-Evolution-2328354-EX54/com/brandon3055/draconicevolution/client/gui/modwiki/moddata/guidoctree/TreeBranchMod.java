// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree;

import net.minecraft.client.Minecraft;
import org.w3c.dom.Element;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;

@Deprecated
public class TreeBranchMod extends TreeBranchContent
{
    public TreeBranchMod(final GuiModWiki guiWiki, final TreeBranchRoot parent, final Element branchData, final String modName) {
        super(guiWiki, parent, branchData, modName);
    }
    
    @Override
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
    }
    
    @Override
    public void loadBranchesXML() {
        super.loadBranchesXML();
    }
}
