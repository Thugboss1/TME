// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.witty;

import java.util.Iterator;
import com.zeitheron.hammercore.lib.zlib.error.JSONException;
import com.zeitheron.hammercore.lib.zlib.json.JSONArray;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import com.zeitheron.hammercore.lib.zlib.json.JSONObject;
import java.util.HashMap;
import javax.annotation.Nullable;
import com.zeitheron.hammercore.utils.ListUtils;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.text.SimpleDateFormat;

public class DaylengthSplashes
{
    public static final SimpleDateFormat DATE_PARSER;
    public static final Random SELECT_RNG;
    private static final Map<Integer, List<String>> DAYLENGTH_SPLASHES;
    
    public static boolean addBirthdaySplash(final String date, final String splash) {
        try {
            final Calendar c = new Calendar.Builder().setInstant(DaylengthSplashes.DATE_PARSER.parse(date)).setTimeZone(TimeZone.getDefault()).build();
            final int doy = c.get(6);
            List<String> pos = DaylengthSplashes.DAYLENGTH_SPLASHES.get(doy);
            if (pos == null) {
                DaylengthSplashes.DAYLENGTH_SPLASHES.put(doy, pos = new ArrayList<String>());
            }
            if (!pos.contains(splash)) {
                pos.add(splash);
            }
        }
        catch (final Throwable t) {}
        return false;
    }
    
    @Nullable
    public static String getDaylengthSplash() {
        final List<String> potential = DaylengthSplashes.DAYLENGTH_SPLASHES.get(Calendar.getInstance().get(6));
        return (potential != null) ? ListUtils.random(potential, DaylengthSplashes.SELECT_RNG) : null;
    }
    
    static {
        DATE_PARSER = new SimpleDateFormat("dd.MM");
        SELECT_RNG = new Random();
        DAYLENGTH_SPLASHES = new HashMap<Integer, List<String>>();
        try {
            final JSONObject jobj = (JSONObject)IOUtils.downloadjsonOrLoadFromInternal("https://pastebin.com/raw/U8ZNkcLV", "/assets/hammercore/io/dlsplashes.json");
            for (final String key : jobj.keySet()) {
                final List<String> vals = new ArrayList<String>();
                final Object v = jobj.opt(key);
                if (v instanceof String) {
                    vals.add((String)v);
                }
                if (v instanceof JSONArray) {
                    final JSONArray ja = (JSONArray)v;
                    for (int i = 0; i < ja.length(); ++i) {
                        vals.add(ja.getString(i));
                    }
                }
                vals.forEach(v -> addBirthdaySplash(key, v));
            }
        }
        catch (final JSONException | ClassCastException ex) {}
    }
}
