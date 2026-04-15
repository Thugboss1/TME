// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.item.machine;

import java.util.EnumMap;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mekanism.client.render.item.ItemLayerWrapper;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.client.render.item.SubTypeItemRenderer;

@SideOnly(Side.CLIENT)
public class RenderMachineItem extends SubTypeItemRenderer<BlockStateMachine.MachineType>
{
    public static Map<BlockStateMachine.MachineType, ItemLayerWrapper> modelMap;
    
    @Override
    protected boolean earlyExit() {
        return true;
    }
    
    @Override
    protected void renderBlockSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
        final BlockStateMachine.MachineType machineType = BlockStateMachine.MachineType.get(stack);
        if (machineType != null) {
            if (machineType == BlockStateMachine.MachineType.FLUID_TANK) {
                RenderFluidTankItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.PERSONAL_CHEST) {
                RenderPersonalChestItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR) {
                RenderSolarNeutronActivatorItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.SEISMIC_VIBRATOR) {
                RenderSeismicVibratorItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER) {
                RenderChemicalCrystallizerItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER) {
                RenderChemicalDissolutionChamberItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.QUANTUM_ENTANGLOPORTER) {
                RenderQuantumEntangloporterItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.RESISTIVE_HEATER) {
                RenderResistiveHeaterItem.renderStack(stack, transformType);
            }
            else if (machineType == BlockStateMachine.MachineType.DIGITAL_MINER) {
                RenderDigitalMinerItem.renderStack(stack, transformType);
            }
        }
    }
    
    @Override
    protected void renderItemSpecific(@Nonnull final ItemStack stack, final ItemCameraTransforms.TransformType transformType) {
    }
    
    @Nullable
    @Override
    protected ItemLayerWrapper getModel(final BlockStateMachine.MachineType machineType) {
        return RenderMachineItem.modelMap.get(machineType);
    }
    
    @Nullable
    @Override
    protected BlockStateMachine.MachineType getType(@Nonnull final ItemStack stack) {
        return BlockStateMachine.MachineType.get(stack);
    }
    
    static {
        RenderMachineItem.modelMap = new EnumMap<BlockStateMachine.MachineType, ItemLayerWrapper>(BlockStateMachine.MachineType.class);
    }
}
