// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public abstract class AbstractPartDisplay extends AbstractPartReporting
{
    @PartModels
    protected static final ResourceLocation MODEL_BASE;
    @PartModels
    protected static final ResourceLocation MODEL_STATUS_OFF;
    @PartModels
    protected static final ResourceLocation MODEL_STATUS_ON;
    @PartModels
    protected static final ResourceLocation MODEL_STATUS_HAS_CHANNEL;
    
    public AbstractPartDisplay(final ItemStack is) {
        super(is, true);
    }
    
    @Override
    public boolean isLightSource() {
        return false;
    }
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/display_base");
        MODEL_STATUS_OFF = new ResourceLocation("appliedenergistics2", "part/display_status_off");
        MODEL_STATUS_ON = new ResourceLocation("appliedenergistics2", "part/display_status_on");
        MODEL_STATUS_HAS_CHANNEL = new ResourceLocation("appliedenergistics2", "part/display_status_has_channel");
    }
}
