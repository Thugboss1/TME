// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.machines;

import binnie.core.gui.IBinnieGUID;
import binnie.botany.Botany;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.botany.gui.BotanyGUI;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.MachineComponent;

public class ComponentBotanyGUI extends MachineComponent implements IInteraction.RightClick
{
    private final BotanyGUI id;
    
    public ComponentBotanyGUI(final Machine machine, final BotanyGUI id) {
        super(machine);
        this.id = id;
    }
    
    @Override
    public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            Botany.proxy.openGui(this.id, player, pos);
        }
    }
}
