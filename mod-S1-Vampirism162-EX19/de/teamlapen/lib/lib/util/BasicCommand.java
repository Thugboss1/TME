// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraftforge.server.command.CommandTreeBase;

public abstract class BasicCommand extends CommandTreeBase
{
    protected static final int PERMISSION_LEVEL_ALL = 0;
    protected static final int PERMISSION_LEVEL_CHEAT = 2;
    protected static final int PERMISSION_LEVEL_ADMIN = 3;
    protected static final int PERMISSION_LEVEL_FULL = 4;
    protected final List<String> aliases;
    
    public BasicCommand() {
        this.aliases = Lists.newArrayList();
    }
    
    public List<String> func_71514_a() {
        return this.aliases;
    }
}
