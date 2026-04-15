// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.chatbubbles.common.message;

public class Message
{
    private final String[] messages;
    private final int updateCounter;
    
    public Message(final String[] messages, final int updateCounter) {
        this.messages = messages;
        this.updateCounter = updateCounter;
    }
    
    public String[] getMessages() {
        return this.messages;
    }
    
    public int getUpdateCounter() {
        return this.updateCounter;
    }
}
