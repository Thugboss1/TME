// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.parts;

import appeng.parts.PartModel;
import appeng.core.sync.GuiBridge;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;
import appeng.parts.reporting.AbstractPartTerminal;

public class PartFluidTerminal extends AbstractPartTerminal
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    
    public PartFluidTerminal(final ItemStack is) {
        super(is);
    }
    
    @Override
    public GuiBridge getGui(final EntityPlayer player) {
        return GuiBridge.GUI_FLUID_TERMINAL;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartFluidTerminal.MODELS_OFF, PartFluidTerminal.MODELS_ON, PartFluidTerminal.MODELS_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/fluid_terminal_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/fluid_terminal_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartFluidTerminal.MODEL_BASE, PartFluidTerminal.MODEL_OFF, PartFluidTerminal.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartFluidTerminal.MODEL_BASE, PartFluidTerminal.MODEL_ON, PartFluidTerminal.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartFluidTerminal.MODEL_BASE, PartFluidTerminal.MODEL_ON, PartFluidTerminal.MODEL_STATUS_HAS_CHANNEL });
    }
}
