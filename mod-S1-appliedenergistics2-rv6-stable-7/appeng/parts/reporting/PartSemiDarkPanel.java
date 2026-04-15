// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.reporting;

import net.minecraft.item.ItemStack;
import appeng.api.parts.IPartModel;
import appeng.parts.PartModel;
import appeng.items.parts.PartModels;
import net.minecraft.util.ResourceLocation;

public class PartSemiDarkPanel extends AbstractPartPanel
{
    @PartModels
    public static final ResourceLocation MODEL_OFF;
    @PartModels
    public static final ResourceLocation MODEL_ON;
    public static final PartModel MODELS_OFF;
    public static final IPartModel MODELS_ON;
    
    public PartSemiDarkPanel(final ItemStack is) {
        super(is);
    }
    
    @Override
    protected int getBrightnessColor() {
        final int light = this.getColor().whiteVariant;
        final int dark = this.getColor().mediumVariant;
        return ((light >> 16 & 0xFF) + (dark >> 16 & 0xFF)) / 2 << 16 | ((light >> 8 & 0xFF) + (dark >> 8 & 0xFF)) / 2 << 8 | ((light & 0xFF) + (dark & 0xFF)) / 2;
    }
    
    @Override
    public IPartModel getStaticModels() {
        return this.isPowered() ? PartSemiDarkPanel.MODELS_ON : PartSemiDarkPanel.MODELS_OFF;
    }
    
    static {
        MODEL_OFF = new ResourceLocation("appliedenergistics2", "part/monitor_medium_off");
        MODEL_ON = new ResourceLocation("appliedenergistics2", "part/monitor_medium_on");
        MODELS_OFF = new PartModel(new ResourceLocation[] { PartSemiDarkPanel.MODEL_BASE, PartSemiDarkPanel.MODEL_OFF });
        MODELS_ON = new PartModel(new ResourceLocation[] { PartSemiDarkPanel.MODEL_BASE, PartSemiDarkPanel.MODEL_ON });
    }
}
