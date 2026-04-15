// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api;

import appeng.api.storage.ICellInventory;
import appeng.api.config.IncludeExclude;
import appeng.core.localization.GuiText;
import appeng.api.storage.data.IAEStack;
import java.util.List;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.util.IClientHelper;

public class ApiClientHelper implements IClientHelper
{
    @Override
    public <T extends IAEStack<T>> void addCellInformation(final ICellInventoryHandler<T> handler, final List<String> lines) {
        if (handler == null) {
            return;
        }
        final ICellInventory<?> cellInventory = handler.getCellInv();
        if (cellInventory != null) {
            lines.add(cellInventory.getUsedBytes() + " " + GuiText.Of.getLocal() + ' ' + cellInventory.getTotalBytes() + ' ' + GuiText.BytesUsed.getLocal());
            lines.add(cellInventory.getStoredItemTypes() + " " + GuiText.Of.getLocal() + ' ' + cellInventory.getTotalItemTypes() + ' ' + GuiText.Types.getLocal());
        }
        if (handler.isPreformatted()) {
            final String list = ((handler.getIncludeExcludeMode() == IncludeExclude.WHITELIST) ? GuiText.Included : GuiText.Excluded).getLocal();
            if (handler.isFuzzy()) {
                lines.add(GuiText.Partitioned.getLocal() + " - " + list + ' ' + GuiText.Fuzzy.getLocal());
            }
            else {
                lines.add(GuiText.Partitioned.getLocal() + " - " + list + ' ' + GuiText.Precise.getLocal());
            }
        }
    }
}
