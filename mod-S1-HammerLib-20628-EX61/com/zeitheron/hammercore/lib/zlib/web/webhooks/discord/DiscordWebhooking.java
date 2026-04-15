// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.web.webhooks.discord;

import com.zeitheron.hammercore.lib.zlib.json.serapi.SerializedName;
import com.zeitheron.hammercore.lib.zlib.json.serapi.Jsonable;

public class DiscordWebhooking implements Jsonable
{
    public String avatar;
    public String webhook;
    public String username;
    @SerializedName("tts")
    public boolean textToSpeech;
    
    public DiscordWebhooking setAvatar(final String avatar) {
        this.avatar = avatar;
        return this;
    }
    
    public DiscordWebhooking setUsername(final String username) {
        this.username = username;
        return this;
    }
    
    public DiscordWebhooking setWebhook(final String webhook) {
        this.webhook = webhook;
        return this;
    }
    
    public DiscordWebhooking enableTTS() {
        this.textToSpeech = true;
        return this;
    }
    
    public DiscordWebhooking disableTTS() {
        this.textToSpeech = false;
        return this;
    }
    
    public boolean sendMessage(final String message) {
        return DiscordMessage.sendMessage(new DiscordMessage(this.webhook, this.username, message, this.textToSpeech, this.avatar)).isEmpty();
    }
}
