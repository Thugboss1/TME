// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.api.core.IErrorLogicSource;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.ReservoirWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileFabricator;
import forestry.core.gui.GuiForestryTitled;

public class GuiFabricator extends GuiForestryTitled<ContainerFabricator>
{
    private final TileFabricator tile;
    
    public GuiFabricator(final InventoryPlayer player, final TileFabricator tile) {
        super("textures/gui/fabricator.png", new ContainerFabricator(player, tile), tile);
        this.tile = tile;
        this.field_147000_g = 211;
        this.widgetManager.add(new ReservoirWidget(this.widgetManager, 26, 48, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int heatScaled = this.tile.getHeatScaled(52);
        if (heatScaled > 0) {
            this.func_73729_b(this.field_147003_i + 55, this.field_147009_r + 17 + 52 - heatScaled, 192, 52 - heatScaled, 4, heatScaled);
        }
        final int meltingPointScaled = this.tile.getMeltingPointScaled(52);
        if (meltingPointScaled > 0) {
            this.func_73729_b(this.field_147003_i + 52, this.field_147009_r + 15 + 52 - meltingPointScaled, 196, 0, 10, 5);
        }
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addPowerLedger(this.tile.getEnergyManager());
        this.addHintLedger("fabricator");
    }
}
