// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata.displaycontent;

import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.guidoctree.TreeBranchRoot;
import com.brandon3055.draconicevolution.client.gui.modwiki.GuiModWiki;

public interface IDisplayComponentFactory
{
    DisplayComponentBase createNewInstance(final GuiModWiki p0, final TreeBranchRoot p1);
    
    String getID();
}
