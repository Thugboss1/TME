// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket.messages;

public abstract class SocketMessage<T extends SocketMessage<T>>
{
    public String messageType;
    
    public SocketMessage(final String messageType) {
        this.messageType = messageType;
    }
    
    private SocketMessage() {
    }
}
