// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import java.util.HashMap;
import ic2.core.block.generator.tile.TileEntityBasicSteamTurbine;
import com.zuxelus.hooklib.asm.Hook;
import ic2.core.block.base.tile.TileEntityElectricBlock;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;

public class IC2ClassicHooks
{
    public static Map<TileEntity, ArrayList> map;
    
    @Hook
    public static void update(final TileEntityElectricBlock te) {
        if (!IC2ClassicHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        ArrayList<Integer> values = IC2ClassicHooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, te.getStoredEU());
        }
        else {
            values = new ArrayList<Integer>();
            for (int i = 0; i < 21; ++i) {
                values.add(te.getStoredEU());
            }
            IC2ClassicHooks.map.put((TileEntity)te, values);
        }
    }
    
    @Hook
    public static void update(final TileEntityBasicSteamTurbine te) {
        if (!IC2ClassicHooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        final int output = (int)((te.energy >= 4000) ? 0.0 : (32.0 * te.speed + Math.min(64, te.tank.getFluidAmount()) / 8.0));
        final ArrayList<Integer> values = new ArrayList<Integer>();
        values.add(output);
        IC2ClassicHooks.map.put((TileEntity)te, values);
    }
    
    static {
        IC2ClassicHooks.map = new HashMap<TileEntity, ArrayList>();
    }
}
