// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.io.socket.hasbinary;

import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import java.util.logging.Level;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import java.util.logging.Logger;

public class HasBinary
{
    private static final Logger logger;
    
    private HasBinary() {
    }
    
    public static boolean hasBinary(final Object data) {
        return _hasBinary(data);
    }
    
    private static boolean _hasBinary(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof byte[]) {
            return true;
        }
        if (obj instanceof JSONArray) {
            final JSONArray _obj = (JSONArray)obj;
            for (int length = _obj.length(), i = 0; i < length; ++i) {
                Object v;
                try {
                    v = (_obj.isNull(i) ? null : _obj.get(i));
                }
                catch (final JSONException e) {
                    HasBinary.logger.log(Level.WARNING, "An error occured while retrieving data from JSONArray", e);
                    return false;
                }
                if (_hasBinary(v)) {
                    return true;
                }
            }
        }
        else if (obj instanceof JSONObject) {
            final JSONObject _obj2 = (JSONObject)obj;
            final Iterator keys = _obj2.keys();
            while (keys.hasNext()) {
                final String key = keys.next();
                Object v;
                try {
                    v = _obj2.get(key);
                }
                catch (final JSONException e) {
                    HasBinary.logger.log(Level.WARNING, "An error occured while retrieving data from JSONObject", e);
                    return false;
                }
                if (_hasBinary(v)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    static {
        logger = Logger.getLogger(HasBinary.class.getName());
    }
}
