// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.misc.SimpleToast;

public class RewardToast extends SimpleToast
{
    private String text;
    private Icon icon;
    
    public RewardToast(final String t, final Icon i) {
        this.text = t;
        this.icon = i;
    }
    
    public String getTitle() {
        return I18n.func_135052_a("ftbquests.reward.collected", new Object[0]);
    }
    
    public String getSubtitle() {
        return this.text;
    }
    
    public Icon getIcon() {
        return this.icon;
    }
}
