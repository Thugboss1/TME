// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.server.level;

import io.netty.buffer.ByteBuf;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.Random;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class LevelMapProperties implements IMessage
{
    private int id;
    
    public LevelMapProperties() {
        this.id = new Random().nextInt();
    }
    
    public void write(final PrintWriter writer) {
        writer.print("id:" + this.id);
    }
    
    public void read(final BufferedReader reader) throws IOException {
        String line;
        while ((line = reader.readLine()) != null) {
            final String[] args = line.split(":");
            if (args[0].equals("id")) {
                try {
                    this.id = Integer.parseInt(args[1]);
                }
                catch (final NumberFormatException ex) {}
            }
        }
    }
    
    public int getId() {
        return this.id;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.id = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.id);
    }
}
