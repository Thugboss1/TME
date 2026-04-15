// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.render.EnumTankLevel;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.core.tiles.TileAnalyzer;

public class GuiAnalyzer extends GuiForestryTitled<ContainerAnalyzer>
{
    private final TileAnalyzer tile;
    
    public GuiAnalyzer(final InventoryPlayer inventory, final TileAnalyzer tile) {
        super("textures/gui/alyzer.png", new ContainerAnalyzer(inventory, tile), tile);
        this.tile = tile;
        this.field_147000_g = 176;
        this.widgetManager.add(new TankWidget(this.widgetManager, 95, 24, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        this.drawAnalyzeMeter(this.field_147003_i + 64, this.field_147009_r + 30, this.tile.getProgressScaled(46), EnumTankLevel.rateTankLevel(this.tile.getProgressScaled(100)));
    }
    
    private void drawAnalyzeMeter(final int x, final int y, final int height, final EnumTankLevel rated) {
        final int i = 176 + rated.getLevelScaled(16);
        final int k = 60;
        this.func_73729_b(x, y + 46 - height, i, k + 46 - height, 4, height);
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("analyzer");
    }
}
