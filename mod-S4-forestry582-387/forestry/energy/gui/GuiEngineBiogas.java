// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEngineBiogas;

public class GuiEngineBiogas extends GuiEngine<ContainerEngineBiogas, TileEngineBiogas>
{
    public GuiEngineBiogas(final InventoryPlayer inventory, final TileEngineBiogas tile) {
        super("textures/gui/bioengine.png", new ContainerEngineBiogas(inventory, tile), tile);
        this.widgetManager.add(new TankWidget(this.widgetManager, 89, 19, 0));
        this.widgetManager.add(new TankWidget(this.widgetManager, 107, 19, 1));
        this.widgetManager.add(new BiogasSlot(this.widgetManager, 30, 47, 2));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        int temperature = ((TileEngineBiogas)this.tile).getOperatingTemperatureScaled(16);
        if (temperature > 16) {
            temperature = 16;
        }
        if (temperature > 0) {
            this.func_73729_b(this.field_147003_i + 53, this.field_147009_r + 47 + 16 - temperature, 176, 76 - temperature, 4, temperature);
        }
    }
}
