// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.gui;

import forestry.core.owner.IOwnedTile;
import forestry.core.gui.ledgers.Ledger;
import forestry.farming.gui.FarmLedger;
import forestry.core.tiles.IClimatised;
import forestry.api.core.IErrorLogicSource;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import forestry.core.ModuleCore;
import forestry.cultivation.gui.widgets.GhostItemStackWidget;
import net.minecraft.item.ItemStack;
import forestry.core.gui.widgets.Widget;
import forestry.core.gui.widgets.TankWidget;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.cultivation.tiles.TilePlanter;
import forestry.core.gui.GuiForestryTitled;

public class GuiPlanter extends GuiForestryTitled<ContainerPlanter>
{
    private final TilePlanter tile;
    
    public GuiPlanter(final TilePlanter tile, final InventoryPlayer playerInventory) {
        super("textures/gui/planter.png", new ContainerPlanter(tile, playerInventory), tile);
        this.tile = tile;
        this.field_146999_f = 202;
        this.field_147000_g = 192;
        final NonNullList<ItemStack> resourceStacks = tile.createResourceStacks();
        final NonNullList<ItemStack> germlingStacks = tile.createGermlingStacks();
        final NonNullList<ItemStack> productionStacks = tile.createProductionStacks();
        this.widgetManager.add(new TankWidget(this.widgetManager, 178, 44, 0).setOverlayOrigin(this.field_146999_f, 18));
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                final int index = j + i * 2;
                if (resourceStacks.size() == 4) {
                    this.widgetManager.add(new GhostItemStackWidget(this.widgetManager, 11 + j * 18, 65 + i * 18, (ItemStack)resourceStacks.get(index), this.field_147002_h.func_75139_a(36 + index)));
                }
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                final int index = j + i * 2;
                if (germlingStacks.size() == 4) {
                    this.widgetManager.add(new GhostItemStackWidget(this.widgetManager, 71 + j * 18, 65 + i * 18, (ItemStack)germlingStacks.get(index), this.field_147002_h.func_75139_a(40 + index)));
                }
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                final int index = j + i * 2;
                if (productionStacks.size() == 4) {
                    this.widgetManager.add(new GhostItemStackWidget(this.widgetManager, 131 + j * 18, 65 + i * 18, (ItemStack)productionStacks.get(index), this.field_147002_h.func_75139_a(44 + j + i * 2)));
                }
            }
        }
        this.widgetManager.add(new GhostItemStackWidget(this.widgetManager, 83, 22, new ItemStack((Item)ModuleCore.getItems().fertilizerCompound), this.field_147002_h.func_75139_a(48)));
    }
    
    @Override
    protected void addLedgers() {
        this.addErrorLedger(this.tile);
        this.addClimateLedger(this.tile);
        this.ledgerManager.add(new FarmLedger(this.ledgerManager, this.tile.getFarmLedgerDelegate()));
        this.addOwnerLedger(this.tile);
    }
    
    @Override
    protected void func_146976_a(final float var1, final int mouseX, final int mouseY) {
        super.func_146976_a(var1, mouseX, mouseY);
        final int fertilizerRemain = this.tile.getStoredFertilizerScaled(16);
        if (fertilizerRemain > 0) {
            this.func_73729_b(this.field_147003_i + 101, this.field_147009_r + 21 + 17 - fertilizerRemain, this.field_146999_f, 17 - fertilizerRemain, 4, fertilizerRemain);
        }
    }
}
