// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

import java.util.HashMap;
import java.util.Map;

final class ResolveMemos
{
    private final Map<MemoKey, AbstractConfigValue> memos;
    
    ResolveMemos() {
        this.memos = new HashMap<MemoKey, AbstractConfigValue>();
    }
    
    AbstractConfigValue get(final MemoKey key) {
        return this.memos.get(key);
    }
    
    void put(final MemoKey key, final AbstractConfigValue value) {
        this.memos.put(key, value);
    }
}
