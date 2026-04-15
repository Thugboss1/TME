// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.machines;

import net.minecraft.tileentity.TileEntity;
import binnie.core.gui.IBinnieGUID;
import binnie.extrabees.ExtraBees;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.extrabees.gui.ExtraBeesGUID;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.MachineComponent;
import binnie.extrabees.machines.transmission.AlvearyTransmission;
import binnie.extrabees.machines.hatchery.AlvearyHatchery;
import binnie.extrabees.machines.stimulator.AlvearyStimulator;
import binnie.extrabees.machines.lighting.AlvearyLighting;
import binnie.extrabees.machines.rainshield.AlvearyRainShield;
import binnie.extrabees.machines.frame.AlvearyFrame;
import binnie.extrabees.machines.mutator.AlvearyMutator;
import binnie.extrabees.modules.ModuleAlveary;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum ExtraBeeMachines implements IMachineType
{
    MUTATOR((Supplier<MachinePackage>)AlvearyMutator::new), 
    FRAME((Supplier<MachinePackage>)AlvearyFrame::new), 
    RAIN_SHIELD((Supplier<MachinePackage>)AlvearyRainShield::new), 
    LIGHTING((Supplier<MachinePackage>)AlvearyLighting::new), 
    STIMULATOR((Supplier<MachinePackage>)AlvearyStimulator::new), 
    HATCHERY((Supplier<MachinePackage>)AlvearyHatchery::new), 
    TRANSMISSION((Supplier<MachinePackage>)AlvearyTransmission::new);
    
    private final Supplier<MachinePackage> supplier;
    
    private ExtraBeeMachines(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    public ItemStack get(final int size) {
        return new ItemStack(ModuleAlveary.blockAlveary, size, this.ordinal());
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public static class ComponentExtraBeeGUI extends MachineComponent implements IInteraction.RightClick
    {
        ExtraBeesGUID id;
        
        public ComponentExtraBeeGUI(final Machine machine, final ExtraBeesGUID id) {
            super(machine);
            this.id = id;
        }
        
        @Override
        public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
            if (!player.func_70093_af()) {
                ExtraBees.proxy.openGui(this.id, player, pos);
            }
        }
    }
    
    public abstract static class AlvearyPackage extends MachinePackage
    {
        public AlvearyPackage(final String id) {
            super(id);
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileExtraBeeAlveary(this);
        }
    }
}
