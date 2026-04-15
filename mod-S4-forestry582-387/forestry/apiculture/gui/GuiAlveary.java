// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.owner.IOwnedTile;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import forestry.apiculture.multiblock.IAlvearyControllerInternal;
import forestry.core.render.EnumTankLevel;
import forestry.apiculture.multiblock.MultiblockLogicAlveary;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlveary;
import forestry.core.gui.GuiForestryTitled;

public class GuiAlveary extends GuiForestryTitled<ContainerAlveary>
{
    private final TileAlveary tile;
    
    public GuiAlveary(final InventoryPlayer inventory, final TileAlveary tile) {
        super("textures/gui/alveary.png", new ContainerAlveary(inventory, tile), tile);
        this.tile = tile;
        this.field_147000_g = 190;
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final IAlvearyControllerInternal alvearyController = this.tile.getMultiblockLogic().getController();
        this.drawHealthMeter(this.field_147003_i + 20, this.field_147009_r + 37, alvearyController.getHealthScaled(46), EnumTankLevel.rateTankLevel(alvearyController.getHealthScaled(100)));
    }
    
    private void drawHealthMeter(final int x, final int y, final int height, final EnumTankLevel rated) {
        final int i = 176 + rated.getLevelScaled(16);
        final int k = 0;
        this.func_73729_b(x, y + 46 - height, i, k + 46 - height, 4, height);
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addClimateLedger(this.tile);
        this.addHintLedger("apiary");
        this.addOwnerLedger(this.tile);
    }
}
