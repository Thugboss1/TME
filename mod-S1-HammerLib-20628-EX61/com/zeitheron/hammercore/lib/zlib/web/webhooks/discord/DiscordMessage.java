// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.web.webhooks.discord;

import com.zeitheron.hammercore.lib.zlib.web.HttpRequest;
import com.zeitheron.hammercore.lib.zlib.json.serapi.SerializedName;
import com.zeitheron.hammercore.lib.zlib.json.serapi.IgnoreSerialization;
import com.zeitheron.hammercore.lib.zlib.json.serapi.Jsonable;

public class DiscordMessage implements Jsonable
{
    @IgnoreSerialization
    public String webhook;
    public String username;
    @SerializedName("content")
    public String message;
    @SerializedName("tts")
    public boolean textToSpeech;
    @SerializedName("avatar_url")
    public String avatar;
    
    public DiscordMessage(final String webhook, final String username, final String message, final boolean tts, final String avatar) {
        this.webhook = webhook;
        this.username = username;
        this.message = message;
        this.textToSpeech = tts;
        this.avatar = avatar;
    }
    
    public static String sendMessage(final DiscordMessage msg) {
        return HttpRequest.post(msg.webhook).acceptJson().contentType("application/json").header("User-Agent", "Mozilla/5.0 (X11; U; Linux i686) Gecko/20071127 Firefox/2.0.0.11").send(msg.serialize()).body();
    }
}
