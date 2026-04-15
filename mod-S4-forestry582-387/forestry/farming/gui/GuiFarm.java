// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.gui;

import forestry.core.gui.ledgers.Ledger;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import forestry.farming.multiblock.IFarmControllerInternal;
import forestry.api.farming.FarmDirection;
import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.core.circuits.ISocketable;
import forestry.core.gui.widgets.SocketWidget;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.EntityPlayer;
import forestry.farming.tiles.TileFarm;
import forestry.core.gui.GuiForestryTitled;

public class GuiFarm extends GuiForestryTitled<ContainerFarm>
{
    private final TileFarm tile;
    
    public GuiFarm(final EntityPlayer player, final TileFarm tile) {
        super("textures/gui/mfarm.png", new ContainerFarm(player.field_71071_by, tile), tile);
        this.tile = tile;
        this.widgetManager.add(new TankWidget(this.widgetManager, 15, 19, 0).setOverlayOrigin(216, 18));
        this.widgetManager.add(new SocketWidget(this.widgetManager, 69, 40, tile, 0));
        final IFarmControllerInternal farmController = tile.getMultiblockLogic().getController();
        this.widgetManager.add(new FarmLogicSlot(farmController, this.widgetManager, 69, 22, FarmDirection.NORTH));
        this.widgetManager.add(new FarmLogicSlot(farmController, this.widgetManager, 69, 58, FarmDirection.SOUTH));
        this.widgetManager.add(new FarmLogicSlot(farmController, this.widgetManager, 51, 40, FarmDirection.WEST));
        this.widgetManager.add(new FarmLogicSlot(farmController, this.widgetManager, 87, 40, FarmDirection.EAST));
        this.field_146999_f = 216;
        this.field_147000_g = 220;
    }
    
    @Override
    protected void addLedgers() {
        final IFarmControllerInternal farmController = this.tile.getMultiblockLogic().getController();
        this.addErrorLedger(farmController);
        this.addClimateLedger(farmController);
        this.ledgerManager.add(new FarmLedger(this.ledgerManager, farmController.getFarmLedgerDelegate()));
        this.addHintLedger("farm");
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int fertilizerRemain = this.tile.getMultiblockLogic().getController().getStoredFertilizerScaled(16);
        if (fertilizerRemain > 0) {
            this.func_73729_b(this.field_147003_i + 81, this.field_147009_r + 94 + 17 - fertilizerRemain, this.field_146999_f, 17 - fertilizerRemain, 4, fertilizerRemain);
        }
    }
}
