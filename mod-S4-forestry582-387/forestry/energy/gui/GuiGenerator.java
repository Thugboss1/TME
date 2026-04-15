// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEuGenerator;
import forestry.core.gui.GuiForestryTitled;

public class GuiGenerator extends GuiForestryTitled<ContainerGenerator>
{
    private final TileEuGenerator tile;
    
    public GuiGenerator(final InventoryPlayer inventory, final TileEuGenerator tile) {
        super("textures/gui/generator.png", new ContainerGenerator(inventory, tile), tile);
        this.widgetManager.add(new TankWidget(this.widgetManager, 49, 17, 0));
        this.tile = tile;
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int progress = this.tile.getStoredScaled(49);
        if (progress > 0) {
            this.func_73729_b(this.field_147003_i + 108, this.field_147009_r + 38, 176, 91, progress, 18);
        }
    }
    
    @Override
    protected void addLedgers() {
    }
}
