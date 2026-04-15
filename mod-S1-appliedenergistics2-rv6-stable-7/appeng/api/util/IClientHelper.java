// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.util;

import appeng.api.storage.data.IAEStack;
import java.util.List;
import appeng.api.storage.ICellInventoryHandler;

public interface IClientHelper
{
     <T extends IAEStack<T>> void addCellInformation(final ICellInventoryHandler<T> p0, final List<String> p1);
}
