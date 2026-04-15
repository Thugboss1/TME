// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import java.util.HashMap;
import com.zuxelus.hooklib.asm.Hook;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;

public class DraconicEvolutionHooks
{
    public static Map<TileEntity, ArrayList> map;
    
    @Hook
    public static void update(final TileEnergyStorageCore te) {
        if (!DraconicEvolutionHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        ArrayList<Long> values = DraconicEvolutionHooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, te.getExtendedStorage());
        }
        else {
            values = new ArrayList<Long>();
            for (int i = 0; i < 21; ++i) {
                values.add(te.getExtendedStorage());
            }
            DraconicEvolutionHooks.map.put((TileEntity)te, values);
        }
    }
    
    static {
        DraconicEvolutionHooks.map = new HashMap<TileEntity, ArrayList>();
    }
}
