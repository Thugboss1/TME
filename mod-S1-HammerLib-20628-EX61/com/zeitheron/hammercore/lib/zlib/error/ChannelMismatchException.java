// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.error;

public class ChannelMismatchException extends Error
{
    private static final long serialVersionUID = -3911872696663189491L;
    
    public ChannelMismatchException(final String our, final String remote) {
        super("Channel mismatch detected! Current Channel: " + our + "; Resolved Channel: " + remote);
    }
}
