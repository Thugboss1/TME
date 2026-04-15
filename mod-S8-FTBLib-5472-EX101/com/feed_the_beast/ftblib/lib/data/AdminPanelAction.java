// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public abstract class AdminPanelAction extends Action
{
    public AdminPanelAction(final String mod, final String id, final Icon icon, final int order) {
        super(new ResourceLocation(mod, id), (ITextComponent)new TextComponentTranslation("admin_panel." + mod + "." + id, new Object[0]), icon, order);
    }
    
    @Override
    public AdminPanelAction setTitle(final ITextComponent t) {
        super.setTitle(t);
        return this;
    }
    
    @Override
    public AdminPanelAction setRequiresConfirm() {
        super.setRequiresConfirm();
        return this;
    }
}
