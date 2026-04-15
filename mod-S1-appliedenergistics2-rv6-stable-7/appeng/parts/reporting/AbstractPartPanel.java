// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public abstract class AbstractPartPanel extends AbstractPartReporting
{
    @PartModels
    public static final ResourceLocation MODEL_BASE;
    
    public AbstractPartPanel(final ItemStack is) {
        super(is, false);
    }
    
    @Override
    public boolean isLightSource() {
        return true;
    }
    
    protected abstract int getBrightnessColor();
    
    static {
        MODEL_BASE = new ResourceLocation("appliedenergistics2", "part/monitor_base");
    }
}
