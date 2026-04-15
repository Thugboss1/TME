// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine;

import binnie.core.gui.IBinnieGUID;
import binnie.genetics.Genetics;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.genetics.core.GeneticsGUI;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.MachineComponent;

public class ComponentGeneticGUI extends MachineComponent implements IInteraction.RightClick
{
    private final GeneticsGUI id;
    
    public ComponentGeneticGUI(final Machine machine, final GeneticsGUI id) {
        super(machine);
        this.id = id;
    }
    
    @Override
    public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            Genetics.proxy.openGui(this.id, player, pos);
        }
    }
}
