// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.security;

import io.netty.buffer.ByteBuf;

public class SecurityData
{
    public ISecurityTile.SecurityMode mode;
    public boolean override;
    
    public SecurityData() {
        this.mode = ISecurityTile.SecurityMode.PUBLIC;
    }
    
    public SecurityData(final SecurityFrequency frequency) {
        this.mode = ISecurityTile.SecurityMode.PUBLIC;
        this.mode = frequency.securityMode;
        this.override = frequency.override;
    }
    
    public static SecurityData read(final ByteBuf dataStream) {
        final SecurityData data = new SecurityData();
        data.mode = ISecurityTile.SecurityMode.values()[dataStream.readInt()];
        data.override = dataStream.readBoolean();
        return data;
    }
    
    public void write(final ByteBuf dataStream) {
        dataStream.writeInt(this.mode.ordinal());
        dataStream.writeBoolean(this.override);
    }
}
