// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeChunkManager;
import java.util.Map;
import java.util.Collection;
import java.util.List;

public class DescribeHelper
{
    public static void addDescription(final List<String> list, final String name, final Object object) {
        addDescription(list, name + " = ");
        addDescription(list, object, 1);
    }
    
    public static void addDescription(final List<String> list, final Object object) {
        addDescription(list, object, 0);
    }
    
    public static void addDescription(final List<String> list, final Object object, final int i) {
        if (object == null) {
            list.add("[null]");
        }
        else if (object instanceof String) {
            final StringBuilder builder = new StringBuilder();
            for (int j = 0; j < i; ++j) {
                builder.append('\t');
            }
            builder.append(object);
            list.add(builder.toString());
        }
        else if (object instanceof Iterable) {
            if (object instanceof Collection) {
                addDescription(list, (Object)(object.getClass().getSimpleName() + "_(size = " + ((Collection)object).size() + "){"), i);
            }
            else {
                addDescription(list, (Object)(object.getClass().getSimpleName() + " {"), i);
            }
            for (final Object o : (Iterable)object) {
                addDescription(list, o, i + 1);
            }
        }
        else if (object instanceof Map) {
            addDescription(list, (Object)(object.getClass().getSimpleName() + "_(size = " + ((Map)object).size() + "){"), i);
            for (final Map.Entry entry : ((Map)object).entrySet()) {
                addDescription(list, entry.getKey(), i + 1);
                addDescription(list, (Object)"=", i + 1);
                addDescription(list, entry.getValue(), i + 1);
            }
            addDescription(list, (Object)"}", i);
        }
        else if (object instanceof ForgeChunkManager.Ticket) {
            final ForgeChunkManager.Ticket ticket = (ForgeChunkManager.Ticket)object;
            addDescription(list, (Object)("Ticket[Player: " + ticket.getPlayerName() + " World:" + ticket.world.field_73011_w.getDimension() + "]"), i);
            addDescription(list, (Object)ticket.getChunkList().toString(), i);
        }
        else if (object instanceof World) {
            final World world = (World)object;
            addDescription(list, "World[Dim:" + world.field_73011_w.getDimension() + " isRemote:" + world.field_72995_K + "]");
        }
        else {
            final String s = object.toString();
            final int hash = object.hashCode();
            final String s2 = object.getClass().getName() + "@" + Integer.toHexString(hash);
            if (s.equals(s2)) {
                addDescription(list, (Object)(object.getClass().getSimpleName() + ":" + hash), i);
            }
            else {
                addDescription(list, (Object)(object.getClass().getSimpleName() + ":" + s), i);
            }
        }
    }
}
