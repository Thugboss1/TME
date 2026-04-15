// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.parser;

import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import java.util.List;
import java.util.ArrayList;
import java.util.logging.Logger;

public class Binary
{
    private static final String KEY_PLACEHOLDER = "_placeholder";
    private static final String KEY_NUM = "num";
    private static final Logger logger;
    
    public static DeconstructedPacket deconstructPacket(final Packet packet) {
        final List<byte[]> buffers = new ArrayList<byte[]>();
        packet.data = (T)_deconstructPacket(packet.data, buffers);
        packet.attachments = buffers.size();
        final DeconstructedPacket result = new DeconstructedPacket();
        result.packet = packet;
        result.buffers = buffers.toArray(new byte[buffers.size()][]);
        return result;
    }
    
    private static Object _deconstructPacket(final Object data, final List<byte[]> buffers) {
        if (data == null) {
            return null;
        }
        if (data instanceof byte[]) {
            final JSONObject placeholder = new JSONObject();
            try {
                placeholder.put("_placeholder", true);
                placeholder.put("num", buffers.size());
            }
            catch (final JSONException e) {
                Binary.logger.log(Level.WARNING, "An error occured while putting data to JSONObject", e);
                return null;
            }
            buffers.add((byte[])data);
            return placeholder;
        }
        if (data instanceof JSONArray) {
            final JSONArray newData = new JSONArray();
            final JSONArray _data = (JSONArray)data;
            for (int len = _data.length(), i = 0; i < len; ++i) {
                try {
                    newData.put(i, _deconstructPacket(_data.get(i), buffers));
                }
                catch (final JSONException e2) {
                    Binary.logger.log(Level.WARNING, "An error occured while putting packet data to JSONObject", e2);
                    return null;
                }
            }
            return newData;
        }
        if (data instanceof JSONObject) {
            final JSONObject newData2 = new JSONObject();
            final JSONObject _data2 = (JSONObject)data;
            final Iterator<?> iterator = _data2.keys();
            while (iterator.hasNext()) {
                final String key = (String)iterator.next();
                try {
                    newData2.put(key, _deconstructPacket(_data2.get(key), buffers));
                }
                catch (final JSONException e2) {
                    Binary.logger.log(Level.WARNING, "An error occured while putting data to JSONObject", e2);
                    return null;
                }
            }
            return newData2;
        }
        return data;
    }
    
    public static Packet reconstructPacket(final Packet packet, final byte[][] buffers) {
        packet.data = (T)_reconstructPacket(packet.data, buffers);
        packet.attachments = -1;
        return packet;
    }
    
    private static Object _reconstructPacket(final Object data, final byte[][] buffers) {
        if (data instanceof JSONArray) {
            final JSONArray _data = (JSONArray)data;
            for (int len = _data.length(), i = 0; i < len; ++i) {
                try {
                    _data.put(i, _reconstructPacket(_data.get(i), buffers));
                }
                catch (final JSONException e) {
                    Binary.logger.log(Level.WARNING, "An error occured while putting packet data to JSONObject", e);
                    return null;
                }
            }
            return _data;
        }
        if (!(data instanceof JSONObject)) {
            return data;
        }
        final JSONObject _data2 = (JSONObject)data;
        if (_data2.optBoolean("_placeholder")) {
            final int num = _data2.optInt("num", -1);
            return (num >= 0 && num < buffers.length) ? buffers[num] : null;
        }
        final Iterator<?> iterator = _data2.keys();
        while (iterator.hasNext()) {
            final String key = (String)iterator.next();
            try {
                _data2.put(key, _reconstructPacket(_data2.get(key), buffers));
            }
            catch (final JSONException e) {
                Binary.logger.log(Level.WARNING, "An error occured while putting data to JSONObject", e);
                return null;
            }
        }
        return _data2;
    }
    
    static {
        logger = Logger.getLogger(Binary.class.getName());
    }
    
    public static class DeconstructedPacket
    {
        public Packet packet;
        public byte[][] buffers;
    }
}
