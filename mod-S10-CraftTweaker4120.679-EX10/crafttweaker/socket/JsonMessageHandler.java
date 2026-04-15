// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.socket;

import crafttweaker.socket.messages.LintResponseMessage;
import crafttweaker.socket.messages.LintRequestMessage;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import crafttweaker.socket.messages.IRequestMessage;
import crafttweaker.socket.messages.SocketMessage;
import crafttweaker.CraftTweakerAPI;
import io.netty.channel.ChannelHandlerContext;
import com.google.gson.JsonParser;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import java.util.HashMap;

public class JsonMessageHandler
{
    private static final HashMap<String, Type> TYPE_HASH_MAP;
    private static Gson gson;
    private static JsonParser jsonParser;
    
    public static void registerType(final String typeName, final Type type) {
        JsonMessageHandler.TYPE_HASH_MAP.put(typeName, type);
    }
    
    public static Type getType(final String typeName) {
        return JsonMessageHandler.TYPE_HASH_MAP.get(typeName);
    }
    
    public static String handleJson(final String message, final ChannelHandlerContext ctx) {
        final JsonElement json = JsonMessageHandler.jsonParser.parse(message);
        final String messageType = json.getAsJsonObject().get("messageType").getAsString();
        final Type type = JsonMessageHandler.TYPE_HASH_MAP.get(messageType);
        if (type == null) {
            CraftTweakerAPI.logWarning("Invalid type in json element: " + json);
            return "Invalid Type.";
        }
        final SocketMessage<?> obj = (SocketMessage<?>)JsonMessageHandler.gson.fromJson(json, type);
        if (!(obj instanceof IRequestMessage)) {
            return "INVALID MESSAGE!!!";
        }
        final SocketMessage<?> res = ((IRequestMessage)obj).handleReceive(ctx);
        if (res != null) {
            final String jsonRes = JsonMessageHandler.gson.toJson((Object)res, getType(res.messageType));
            CraftTweakerAPI.logInfo("jres = " + jsonRes);
            return jsonRes;
        }
        return "Null response!";
    }
    
    static {
        TYPE_HASH_MAP = new HashMap<String, Type>();
        JsonMessageHandler.gson = new GsonBuilder().create();
        JsonMessageHandler.jsonParser = new JsonParser();
        registerType("LintRequest", LintRequestMessage.class);
        registerType("LintResponse", LintResponseMessage.class);
    }
}
