// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.tile.machinecomponent;

import me.bob302.modulardecorations.common.crafting.component.ModularDecorationsComponents;
import hellfirepvp.modularmachinery.common.lib.RegistriesMM;
import hellfirepvp.modularmachinery.common.crafting.ComponentType;
import hellfirepvp.modularmachinery.common.machine.IOType;
import me.bob302.modulardecorations.common.tile.AnimatedMachineComponentTile;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;
import hellfirepvp.modularmachinery.common.machine.MachineComponent;

public class MachineComponentAnimationProvider extends MachineComponent<TileColorableMachineComponent>
{
    private final AnimatedMachineComponentTile animationProvider;
    
    public MachineComponentAnimationProvider(final AnimatedMachineComponentTile animationProvider, final IOType ioType) {
        super(ioType);
        this.animationProvider = animationProvider;
    }
    
    public ComponentType getComponentType() {
        return (ComponentType)RegistriesMM.COMPONENT_TYPE_REGISTRY.getValue(ModularDecorationsComponents.KEY_COMPONENT_ANIMATION);
    }
    
    public AnimatedMachineComponentTile getContainerProvider() {
        return this.animationProvider;
    }
}
