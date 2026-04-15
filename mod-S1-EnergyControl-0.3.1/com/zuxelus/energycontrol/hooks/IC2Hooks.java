// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.hooks;

import java.util.HashMap;
import com.zuxelus.energycontrol.utils.DataHelper;
import ic2.core.block.comp.Energy;
import ic2.core.block.kineticgenerator.tileentity.TileEntityElectricKineticGenerator;
import com.zuxelus.hooklib.asm.Hook;
import ic2.core.block.wiring.TileEntityElectricBlock;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import java.util.Map;

public class IC2Hooks
{
    public static Map<TileEntity, ArrayList> map;
    
    @Hook
    public static void updateEntityServer(final TileEntityElectricBlock te) {
        if (!IC2Hooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        ArrayList<Double> values = IC2Hooks.map.get(te);
        if (values != null && values.size() > 0) {
            for (int i = 20; i > 0; --i) {
                values.set(i, values.get(i - 1));
            }
            values.set(0, te.energy.getEnergy());
        }
        else {
            values = new ArrayList<Double>();
            for (int i = 0; i < 21; ++i) {
                values.add(te.energy.getEnergy());
            }
            IC2Hooks.map.put((TileEntity)te, values);
        }
    }
    
    @Hook
    public static void updateEntityServer(final TileEntityElectricKineticGenerator te) {
        if (!IC2Hooks.map.containsKey(te) || te.func_145831_w().field_72995_K) {
            return;
        }
        double output = 0.0;
        if (1000.0 - te.ku > 1.0) {
            final Energy energy = (Energy)te.getComponent((Class)Energy.class);
            output = Math.min(1000.0 - te.ku, energy.getEnergy() * DataHelper.getFloat(TileEntityElectricKineticGenerator.class, "kuPerEU", (TileEntity)te));
        }
        final ArrayList<Double> values = new ArrayList<Double>();
        values.add(output);
        IC2Hooks.map.put((TileEntity)te, values);
    }
    
    static {
        IC2Hooks.map = new HashMap<TileEntity, ArrayList>();
    }
}
