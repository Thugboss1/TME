// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import com.google.gson.JsonObject;
import net.minecraft.util.text.TextComponentString;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.ITextComponent;

public class ClientConfig
{
    public final String id;
    public final ITextComponent name;
    public final Icon icon;
    
    public ClientConfig(final String _id, @Nullable final ITextComponent _name, final Icon _icon) {
        this.id = _id;
        this.name = (ITextComponent)((_name == null) ? new TextComponentString(this.id) : _name);
        this.icon = _icon;
    }
    
    public ClientConfig(final JsonObject o) {
        this(o.get("id").getAsString(), JsonUtils.deserializeTextComponent(o.get("name")), Icon.getIcon(o.get("icon")));
    }
}
