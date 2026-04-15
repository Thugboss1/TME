// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public abstract class TeamAction extends Action
{
    public TeamAction(final String mod, final String id, final Icon icon, final int order) {
        super(new ResourceLocation(mod, id), (ITextComponent)new TextComponentTranslation("team_action." + mod + "." + id, new Object[0]), icon, order);
    }
    
    @Override
    public TeamAction setTitle(final ITextComponent t) {
        super.setTitle(t);
        return this;
    }
    
    @Override
    public TeamAction setRequiresConfirm() {
        super.setRequiresConfirm();
        return this;
    }
}
