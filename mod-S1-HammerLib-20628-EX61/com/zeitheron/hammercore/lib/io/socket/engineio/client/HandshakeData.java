// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.engineio.client;

import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;

public class HandshakeData
{
    public String sid;
    public String[] upgrades;
    public long pingInterval;
    public long pingTimeout;
    
    HandshakeData(final String data) throws JSONException {
        this(new JSONObject(data));
    }
    
    HandshakeData(final JSONObject data) throws JSONException {
        final JSONArray upgrades = data.getJSONArray("upgrades");
        final int length = upgrades.length();
        final String[] tempUpgrades = new String[length];
        for (int i = 0; i < length; ++i) {
            tempUpgrades[i] = upgrades.getString(i);
        }
        this.sid = data.getString("sid");
        this.upgrades = tempUpgrades;
        this.pingInterval = data.getLong("pingInterval");
        this.pingTimeout = data.getLong("pingTimeout");
    }
}
