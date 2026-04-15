// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines;

import binnie.core.machines.TileEntityMachine;
import net.minecraft.tileentity.TileEntity;
import binnie.core.gui.IBinnieGUID;
import binnie.extratrees.ExtraTrees;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import binnie.extratrees.gui.ExtraTreesGUID;
import binnie.core.machines.component.IInteraction;
import binnie.core.machines.MachineComponent;
import binnie.extratrees.machines.distillery.DistilleryMachine;
import binnie.extratrees.machines.brewery.BreweryMachine;
import binnie.extratrees.machines.fruitpress.FruitPressMachine;
import binnie.extratrees.machines.lumbermill.LumbermillMachine;
import binnie.design.api.IDesignerType;
import binnie.extratrees.machines.designer.PackageDesigner;
import binnie.extratrees.machines.designer.DesignerType;
import forestry.api.core.ForestryAPI;
import binnie.extratrees.modules.ModuleMachine;
import net.minecraft.item.ItemStack;
import binnie.core.machines.MachinePackage;
import java.util.function.Supplier;
import binnie.core.machines.IMachineType;

public enum ExtraTreeMachine implements IMachineType
{
    Lumbermill((Supplier<MachinePackage>)LumbermillMachine::new), 
    Woodworker(() -> {
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.carpentry")) {
            return new PackageDesigner(DesignerType.Woodworker);
        }
        else {
            return null;
        }
    }), 
    Panelworker(() -> {
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.carpentry")) {
            return new PackageDesigner(DesignerType.Panelworker);
        }
        else {
            return null;
        }
    }), 
    Nursery(() -> null), 
    Press((Supplier<MachinePackage>)FruitPressMachine::new), 
    BREWERY((Supplier<MachinePackage>)BreweryMachine::new), 
    Distillery((Supplier<MachinePackage>)DistilleryMachine::new), 
    Glassworker(() -> {
        if (ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.carpentry")) {
            return new PackageDesigner(DesignerType.GlassWorker);
        }
        else {
            return null;
        }
    });
    
    private final Supplier<MachinePackage> supplier;
    
    private ExtraTreeMachine(final Supplier<MachinePackage> supplier) {
        this.supplier = supplier;
    }
    
    @Override
    public Supplier<MachinePackage> getSupplier() {
        return this.supplier;
    }
    
    public ItemStack get(final int i) {
        return new ItemStack(ModuleMachine.blockMachine, i, this.ordinal());
    }
    
    public static class ComponentExtraTreeGUI extends MachineComponent implements IInteraction.RightClick
    {
        private final ExtraTreesGUID id;
        
        public ComponentExtraTreeGUI(final Machine machine, final ExtraTreesGUID id) {
            super(machine);
            this.id = id;
        }
        
        @Override
        public void onRightClick(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
            if (!player.func_70093_af()) {
                ExtraTrees.proxy.openGui(this.id, player, pos);
            }
        }
    }
    
    public abstract static class PackageExtraTreeMachine extends MachinePackage
    {
        protected PackageExtraTreeMachine(final String uid) {
            super(uid);
        }
        
        @Override
        public TileEntity createTileEntity() {
            return new TileEntityMachine(this);
        }
    }
}
