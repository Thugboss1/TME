// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import com.zeitheron.hammercore.lib.zlib.json.JSONTokener;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import java.io.InputStream;
import java.net.URLConnection;
import java.net.URL;
import java.util.UUID;

public class PlayerUtil
{
    public static UUID getUUIDFromUsername(final String username) {
        try {
            final URL u = new URL("https://api.mojang.com/users/profiles/minecraft/" + username);
            final URLConnection conn = u.openConnection();
            final InputStream in = conn.getInputStream();
            final byte[] id = new byte[7];
            in.read(id);
            final byte[] uuidBuf = new byte[32];
            in.read(uuidBuf);
            in.close();
            return StringHelper.untrimUUID(new String(uuidBuf));
        }
        catch (final Throwable t) {
            return UUID.randomUUID();
        }
    }
    
    public static String getUsernameFromUUID(final UUID uid) {
        try {
            final JSONArray arr = (JSONArray)new JSONTokener(new String(IOUtils.downloadData("https://api.mojang.com/user/profiles/" + StringHelper.trimUUID(uid) + "/names"))).nextValue();
            final JSONObject obj = arr.getJSONObject(arr.length() - 1);
            return obj.getString("name");
        }
        catch (final Throwable t) {
            return "?";
        }
    }
}
