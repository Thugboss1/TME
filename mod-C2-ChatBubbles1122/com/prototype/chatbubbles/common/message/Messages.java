// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.chatbubbles.common.message;

import java.util.StringTokenizer;
import java.util.ArrayList;
import java.util.List;

public class Messages
{
    private static final int MAX_LINE_LENGTH = 30;
    private final List<Message> messages;
    
    public Messages() {
        this.messages = new ArrayList<Message>();
    }
    
    public void add(final Message message) {
        this.messages.add(0, message);
    }
    
    public boolean isEmpty() {
        return this.messages.isEmpty();
    }
    
    public List<Message> getMessages() {
        return this.messages;
    }
    
    public static String stripColor(final String message) {
        return message.replaceAll("(§.)", "");
    }
    
    public static Result parseMessage(String message) {
        try {
            if (message.startsWith("<G>") || message.startsWith("<L>")) {
                message = message.substring(3);
                final int start = message.indexOf("<");
                final int end = message.indexOf(">");
                String name = message.substring(start + 1, end);
                int index = name.lastIndexOf("]");
                if (index == -1) {
                    index = name.lastIndexOf(")");
                }
                if (index != -1) {
                    name = name.substring(index + 1);
                }
                message = message.substring(message.indexOf(" ") + 1);
                return new Result(name, split(message));
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static String[] split(final String message) {
        final StringTokenizer tokenizer = new StringTokenizer(message, " ");
        final StringBuilder builder = new StringBuilder(message.length());
        int length = 0;
        while (tokenizer.hasMoreTokens()) {
            String word = tokenizer.nextToken();
            if (length + word.length() > 30) {
                if (length != 0) {
                    builder.append("\n");
                    length = 0;
                }
                while (word.length() > 30) {
                    builder.append(word, 0, 30);
                    builder.append("-\n");
                    word = word.substring(30);
                }
            }
            if (length != 0) {
                builder.append(" ");
                ++length;
            }
            builder.append(word);
            length += word.length();
        }
        return builder.toString().split("\n");
    }
}
