// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraftforge.fluids.FluidTank;
import mods.railcraft.common.fluids.TankManager;
import java.util.Optional;
import net.minecraftforge.fluids.IFluidTank;
import mods.railcraft.common.blocks.logic.FluidLogic;
import mods.railcraft.common.blocks.TileLogic;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import net.minecraft.tileentity.TileEntity;

public class CrossRailcraft extends CrossModBase
{
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (!(te instanceof TileLogic)) {
            return null;
        }
        final Optional<FluidLogic> logic = ((TileLogic)te).getLogic((Class)FluidLogic.class);
        if (!logic.isPresent()) {
            return null;
        }
        final TankManager manager = logic.get().getTankManager();
        if (manager == null) {
            return null;
        }
        final FluidTank tank = (FluidTank)manager.get(0);
        if (tank == null) {
            return null;
        }
        result.add(new FluidInfo((IFluidTank)tank));
        return result;
    }
}
