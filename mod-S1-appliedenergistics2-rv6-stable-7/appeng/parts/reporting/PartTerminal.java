// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import appeng.parts.PartModel;
import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartTerminal extends AbstractPartTerminal
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final IPartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    public static final IPartModel MODELS_HAS_CHANNEL;
    
    public PartTerminal(final ItemStack is) {
        super(is);
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.selectModel(PartTerminal.MODELS_OFF, PartTerminal.MODELS_ON, PartTerminal.MODELS_HAS_CHANNEL);
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/terminal_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/terminal_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartTerminal.MODEL_BASE, PartTerminal.MODEL_OFF, PartTerminal.MODEL_STATUS_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartTerminal.MODEL_BASE, PartTerminal.MODEL_ON, PartTerminal.MODEL_STATUS_ON });
        MODELS_HAS_CHANNEL = new PartModel(new ResourceLocation[] { PartTerminal.MODEL_BASE, PartTerminal.MODEL_ON, PartTerminal.MODEL_STATUS_HAS_CHANNEL });
    }
}
