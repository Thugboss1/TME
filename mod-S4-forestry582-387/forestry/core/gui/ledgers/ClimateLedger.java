// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.ledgers;

import forestry.api.core.EnumTemperature;
import forestry.core.utils.StringUtil;
import forestry.api.genetics.AlleleManager;
import forestry.core.utils.Translator;
import forestry.core.tiles.IClimatised;

public class ClimateLedger extends Ledger
{
    private final IClimatised tile;
    
    public ClimateLedger(final LedgerManager manager, final IClimatised tile) {
        super(manager, "climate");
        this.tile = tile;
        this.maxHeight = 72;
    }
    
    @Override
    public void draw(final int x, final int y) {
        final EnumTemperature temperature = this.tile.getTemperature();
        this.drawBackground(x, y);
        this.drawSprite(temperature.getSprite(), x + 3, y + 4);
        if (!this.isFullyOpened()) {
            return;
        }
        this.drawHeader(Translator.translateToLocal("for.gui.climate"), x + 22, y + 8);
        this.drawSubheader(Translator.translateToLocal("for.gui.temperature") + ':', x + 22, y + 20);
        this.drawText(AlleleManager.climateHelper.toDisplay(temperature) + ' ' + StringUtil.floatAsPercent(this.tile.getExactTemperature()), x + 22, y + 32);
        this.drawSubheader(Translator.translateToLocal("for.gui.humidity") + ':', x + 22, y + 44);
        this.drawText(AlleleManager.climateHelper.toDisplay(this.tile.getHumidity()) + ' ' + StringUtil.floatAsPercent(this.tile.getExactHumidity()), x + 22, y + 56);
    }
    
    @Override
    public String getTooltip() {
        return "T: " + AlleleManager.climateHelper.toDisplay(this.tile.getTemperature()) + " / H: " + AlleleManager.climateHelper.toDisplay(this.tile.getHumidity());
    }
}
