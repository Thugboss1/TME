// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import java.util.Optional;

public class HammerManual
{
    @Nullable
    public static ManualEntry getById(final String string) {
        final Optional<ManualEntry> found = listEntries().stream().filter(ri -> ri.key.equals(string)).findAny();
        return found.isPresent() ? found.get() : null;
    }
    
    public static List<ManualEntry> listEntries() {
        final List<ManualEntry> items = new ArrayList<ManualEntry>();
        ManualCategories.manualCategories.values().forEach(cl -> items.addAll(cl.entries.values()));
        return items;
    }
}
