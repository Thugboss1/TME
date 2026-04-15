// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import java.util.HashMap;
import com.zuxelus.hooklib.asm.Hook;
import micdoodle8.mods.galacticraft.core.tile.TileEntityEnergyStorageModule;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;

public class GalacticraftHooks
{
    public static Map<TileEntity, ArrayList> map;
    
    @Hook
    public static void update(final TileEntityEnergyStorageModule te) {
        if (!GalacticraftHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        ArrayList<Double> values = GalacticraftHooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, (double)te.storage.getEnergyStoredGC());
        }
        else {
            values = new ArrayList<Double>();
            for (int i = 0; i < 21; ++i) {
                values.add((double)te.storage.getEnergyStoredGC());
            }
            GalacticraftHooks.map.put((TileEntity)te, values);
        }
    }
    
    static {
        GalacticraftHooks.map = new HashMap<TileEntity, ArrayList>();
    }
}
