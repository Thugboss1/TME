// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.common.Config;

public class TileEntityCapacitorMV extends TileEntityCapacitorLV
{
    @Override
    public int getMaxStorage() {
        return Config.IEConfig.Machines.capacitorMV_storage;
    }
    
    @Override
    public int getMaxInput() {
        return Config.IEConfig.Machines.capacitorMV_input;
    }
    
    @Override
    public int getMaxOutput() {
        return Config.IEConfig.Machines.capacitorMV_output;
    }
}
