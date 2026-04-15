// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.gui;

import forestry.core.render.EnumTankLevel;
import forestry.core.gui.widgets.Widget;
import forestry.core.circuits.ISocketable;
import forestry.core.gui.widgets.SocketWidget;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.energy.tiles.TileEngineElectric;

public class GuiEngineElectric extends GuiEngine<ContainerEngineElectric, TileEngineElectric>
{
    public GuiEngineElectric(final InventoryPlayer inventory, final TileEngineElectric tile) {
        super("textures/gui/electricalengine.png", new ContainerEngineElectric(inventory, tile), tile);
        this.widgetManager.add(new SocketWidget(this.widgetManager, 30, 40, tile, 0));
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final TileEngineElectric engine = (TileEngineElectric)this.tile;
        final int storageHeight = engine.getStorageScaled(46);
        final int storageMaxHeight = engine.getStorageScaled(100);
        final EnumTankLevel rated = EnumTankLevel.rateTankLevel(storageMaxHeight);
        this.drawHealthMeter(this.field_147003_i + 74, this.field_147009_r + 25, storageHeight, rated);
    }
    
    private void drawHealthMeter(final int x, final int y, final int height, final EnumTankLevel rated) {
        final int i = 176 + rated.getLevelScaled(16);
        final int k = 0;
        this.func_73729_b(x, y + 46 - height, i, k + 46 - height, 4, height);
    }
}
