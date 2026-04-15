// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.chatbubbles.common.message;

import java.util.Arrays;

public class Result
{
    private final String name;
    private final String[] messages;
    
    public Result(final String name, final String[] messages) {
        this.name = name;
        this.messages = messages;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String[] getMessages() {
        return this.messages;
    }
    
    public Message toMessage(final int updateCounter) {
        return new Message(this.messages, updateCounter);
    }
    
    @Override
    public String toString() {
        return "Result{name='" + this.name + '\'' + ", messages=" + Arrays.toString(this.messages) + '}';
    }
}
