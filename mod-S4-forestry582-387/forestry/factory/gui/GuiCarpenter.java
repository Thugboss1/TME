// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileCarpenter;
import forestry.core.gui.GuiForestryTitled;

public class GuiCarpenter extends GuiForestryTitled<ContainerCarpenter>
{
    private final TileCarpenter tile;
    
    public GuiCarpenter(final InventoryPlayer inventory, final TileCarpenter tile) {
        super("textures/gui/carpenter.png", new ContainerCarpenter(inventory, tile), tile);
        this.tile = tile;
        this.field_147000_g = 218;
        this.widgetManager.add(new TankWidget(this.widgetManager, 150, 17, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int progressScaled = this.tile.getProgressScaled(16);
        this.func_73729_b(this.field_147003_i + 98, this.field_147009_r + 51 + 16 - progressScaled, 176, 76 - progressScaled, 4, progressScaled);
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addPowerLedger(this.tile.getEnergyManager());
        this.addHintLedger("carpenter");
    }
}
