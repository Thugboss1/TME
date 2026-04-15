// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.storage;

import binnie.core.gui.IBinnieGUID;
import binnie.core.BinnieCore;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.core.gui.BinnieCoreGUI;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.MachineComponent;

class ComponentBinnieCoreGUI extends MachineComponent implements IInteraction.RightClick
{
    private final BinnieCoreGUI id;
    
    public ComponentBinnieCoreGUI(final Machine machine, final BinnieCoreGUI id) {
        super(machine);
        this.id = id;
    }
    
    @Override
    public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            BinnieCore.getBinnieProxy().openGui(this.id, player, pos);
        }
    }
}
