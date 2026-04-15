// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileFermenter;
import forestry.core.gui.GuiForestryTitled;

public class GuiFermenter extends GuiForestryTitled<ContainerFermenter>
{
    private final TileFermenter tile;
    
    public GuiFermenter(final InventoryPlayer inventory, final TileFermenter tile) {
        super("textures/gui/fermenter.png", new ContainerFermenter(inventory, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 35, 19, 0));
        this.widgetManager.add(new TankWidget(this.widgetManager, 125, 19, 1));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int fuelRemain = this.tile.getBurnTimeRemainingScaled(16);
        if (fuelRemain > 0) {
            this.func_73729_b(this.field_147003_i + 98, this.field_147009_r + 46 + 17 - fuelRemain, 176, 95 - fuelRemain, 4, fuelRemain);
        }
        final int bioRemain = this.tile.getFermentationProgressScaled(16);
        if (bioRemain > 0) {
            this.func_73729_b(this.field_147003_i + 74, this.field_147009_r + 32 + 17 - bioRemain, 176, 77 - bioRemain, 4, bioRemain);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addHintLedger("fermenter");
        this.addPowerLedger(this.tile.getEnergyManager());
    }
}
