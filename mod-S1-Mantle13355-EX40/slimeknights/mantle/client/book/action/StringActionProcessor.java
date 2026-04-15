// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.action;

import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.book.action.protocol.ActionProtocol;
import java.util.HashMap;

public class StringActionProcessor
{
    public static final String PROTOCOL_SEPARATOR = ":";
    private static final HashMap<String, ActionProtocol> protocols;
    
    public static void registerProtocol(final ActionProtocol protocol) {
        if (protocol == null || protocol.protocol == null || protocol.protocol.isEmpty()) {
            throw new IllegalArgumentException("Protocol must be defined and must not have an empty protocol identifier.");
        }
        if (StringActionProcessor.protocols.containsKey(protocol.protocol)) {
            throw new IllegalArgumentException("Protocol " + protocol.protocol + " already registered.");
        }
        StringActionProcessor.protocols.put(protocol.protocol, protocol);
    }
    
    public static void process(final String action, final GuiBook book) {
        if (!action.contains(":")) {
            return;
        }
        final String protoId = action.substring(0, action.indexOf(":"));
        final String protoParam = action.substring(action.indexOf(":") + ":".length());
        if (StringActionProcessor.protocols.containsKey(protoId)) {
            StringActionProcessor.protocols.get(protoId).processCommand(book, protoParam);
        }
    }
    
    static {
        protocols = new HashMap<String, ActionProtocol>();
    }
}
