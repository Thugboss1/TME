// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.config.Config;
import forestry.core.utils.Translator;
import forestry.core.render.TextureManagerForestry;
import forestry.core.gui.ledgers.LedgerManager;
import forestry.core.gui.ledgers.Ledger;
import forestry.api.core.IErrorLogicSource;
import forestry.core.tiles.ITitled;
import forestry.core.gui.GuiForestryTitled;
import forestry.core.tiles.TileEngine;
import net.minecraft.inventory.Container;

public abstract class GuiEngine<C extends Container, I extends TileEngine> extends GuiForestryTitled<C>
{
    protected final I tile;
    
    protected GuiEngine(final String texture, final C container, final I tile) {
        super(texture, container, tile);
        this.tile = tile;
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger(this.tile.getHintKey());
        this.ledgerManager.add(new EngineLedger());
    }
    
    protected class EngineLedger extends Ledger
    {
        public EngineLedger() {
            super(GuiEngine.this.ledgerManager, "power");
            this.maxHeight = 94;
        }
        
        @Override
        public void draw(final int x, final int y) {
            this.drawBackground(x, y);
            this.drawSprite(TextureManagerForestry.getInstance().getDefault("misc/energy"), x + 3, y + 4);
            if (!this.isFullyOpened()) {
                return;
            }
            this.drawHeader(Translator.translateToLocal("for.gui.energy"), x + 22, y + 8);
            this.drawSubheader(Translator.translateToLocal("for.gui.currentOutput") + ':', x + 22, y + 20);
            this.drawText(Config.energyDisplayMode.formatRate(GuiEngine.this.tile.getCurrentOutput()), x + 22, y + 32);
            this.drawSubheader(Translator.translateToLocal("for.gui.stored") + ':', x + 22, y + 44);
            this.drawText(Config.energyDisplayMode.formatEnergyValue(GuiEngine.this.tile.getEnergyManager().getEnergyStored()), x + 22, y + 56);
            this.drawSubheader(Translator.translateToLocal("for.gui.heat") + ':', x + 22, y + 68);
            this.drawText(GuiEngine.this.tile.getHeat() / 10.0 + 20.0 + " C", x + 22, y + 80);
        }
        
        @Override
        public String getTooltip() {
            return Config.energyDisplayMode.formatRate(GuiEngine.this.tile.getCurrentOutput());
        }
    }
}
