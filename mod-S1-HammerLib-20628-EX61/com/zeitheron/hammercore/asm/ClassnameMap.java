// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import java.util.HashMap;

public class ClassnameMap extends HashMap<String, String>
{
    public ClassnameMap(final String... s) {
        for (int i = 0; i < s.length / 2; ++i) {
            this.put(s[i * 2], s[i * 2 + 1]);
        }
    }
    
    @Override
    public String put(final String key, final String value) {
        return super.put("L" + key + ";", "L" + value + ";");
    }
}
