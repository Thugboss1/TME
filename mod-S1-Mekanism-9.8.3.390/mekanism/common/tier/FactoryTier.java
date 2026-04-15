// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tier;

import mekanism.common.block.states.BlockStateMachine;
import java.util.function.Consumer;
import net.minecraft.util.ResourceLocation;

public enum FactoryTier implements ITier
{
    BASIC(3, new ResourceLocation("mekanism", "gui/factory/GuiBasicFactory.png")), 
    ADVANCED(5, new ResourceLocation("mekanism", "gui/factory/GuiAdvancedFactory.png")), 
    ELITE(7, new ResourceLocation("mekanism", "gui/factory/GuiEliteFactory.png"));
    
    public final int processes;
    public final ResourceLocation guiLocation;
    private final BaseTier baseTier;
    
    private FactoryTier(final int process, final ResourceLocation gui) {
        this.processes = process;
        this.guiLocation = gui;
        this.baseTier = BaseTier.values()[this.ordinal()];
    }
    
    @Override
    public BaseTier getBaseTier() {
        return this.baseTier;
    }
    
    public static void forEnabled(final Consumer<FactoryTier> consumer) {
        if (BlockStateMachine.MachineType.BASIC_FACTORY.isEnabled()) {
            consumer.accept(FactoryTier.BASIC);
        }
        if (BlockStateMachine.MachineType.ADVANCED_FACTORY.isEnabled()) {
            consumer.accept(FactoryTier.ADVANCED);
        }
        if (BlockStateMachine.MachineType.ELITE_FACTORY.isEnabled()) {
            consumer.accept(FactoryTier.ELITE);
        }
    }
}
