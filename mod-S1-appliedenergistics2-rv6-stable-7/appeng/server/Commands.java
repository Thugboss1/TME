// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server;

import appeng.server.subcommands.Supporters;
import appeng.server.subcommands.ChunkLogger;

public enum Commands
{
    Chunklogger(4, (ISubCommand)new ChunkLogger()), 
    Supporters(0, (ISubCommand)new Supporters());
    
    public final int level;
    public final ISubCommand command;
    
    private Commands(final int level, final ISubCommand w) {
        this.level = level;
        this.command = w;
    }
    
    @Override
    public String toString() {
        return this.name();
    }
}
