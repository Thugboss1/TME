// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking.packets.command.commands.variable;

import java.util.Iterator;
import java.nio.charset.StandardCharsets;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.networking.PacketMessageBase;

public class VariableCommandSuggestionsPacketMessage extends PacketMessageBase
{
    public int variableNameSuggestionsListLength;
    public List<String> variableNameSuggestions;
    
    public VariableCommandSuggestionsPacketMessage() {
        this.variableNameSuggestionsListLength = 0;
        this.variableNameSuggestions = new ArrayList<String>();
    }
    
    public void fromBytes(final ByteBuf buf) {
        try {
            this.variableNameSuggestionsListLength = buf.readInt();
            final CharSequence c = buf.readCharSequence(this.variableNameSuggestionsListLength, StandardCharsets.UTF_8);
            if (c != null) {
                final String s = c.toString();
                if (s.contains(";")) {
                    for (final String s2 : s.split("[;]")) {
                        if (s2.length() > 0) {
                            this.variableNameSuggestions.add(s2);
                        }
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        try {
            String s = "";
            for (final String s2 : this.variableNameSuggestions) {
                s = s + s2 + ";";
            }
            final CharSequence c = s;
            buf.writeInt(c.length());
            buf.writeCharSequence(c, StandardCharsets.UTF_8);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
