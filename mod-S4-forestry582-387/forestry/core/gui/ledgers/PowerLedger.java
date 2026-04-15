// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.core.config.Config;
import forestry.core.utils.Translator;
import forestry.core.render.TextureManagerForestry;
import forestry.energy.EnergyManager;

public class PowerLedger extends Ledger
{
    private final EnergyManager energyManager;
    
    public PowerLedger(final LedgerManager manager, final EnergyManager energyManager) {
        super(manager, "power");
        this.energyManager = energyManager;
        this.maxHeight = 94;
    }
    
    @Override
    public void draw(final int x, final int y) {
        this.drawBackground(x, y);
        this.drawSprite(TextureManagerForestry.getInstance().getDefault("misc/energy"), x + 3, y + 4);
        if (!this.isFullyOpened()) {
            return;
        }
        final int xHeader = x + 22;
        final int xBody = x + 12;
        this.drawHeader(Translator.translateToLocal("for.gui.energy"), xHeader, y + 8);
        this.drawSubheader(Translator.translateToLocal("for.gui.stored") + ':', xBody, y + 20);
        this.drawText(Config.energyDisplayMode.formatEnergyValue(this.energyManager.getEnergyStored()), xBody, y + 32);
        this.drawSubheader(Translator.translateToLocal("for.gui.maxenergy") + ':', xBody, y + 44);
        this.drawText(Config.energyDisplayMode.formatEnergyValue(this.energyManager.getMaxEnergyStored()), xBody, y + 56);
        this.drawSubheader(Translator.translateToLocal("for.gui.maxenergyreceive") + ':', xBody, y + 68);
        this.drawText(Config.energyDisplayMode.formatEnergyValue(this.energyManager.getMaxEnergyReceived()), xBody, y + 80);
    }
    
    @Override
    public String getTooltip() {
        return Config.energyDisplayMode.formatEnergyValue(this.energyManager.getEnergyStored());
    }
}
