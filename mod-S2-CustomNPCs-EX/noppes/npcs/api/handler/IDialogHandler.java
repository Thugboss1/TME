// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler;

import noppes.npcs.api.handler.data.IDialog;
import noppes.npcs.api.handler.data.IDialogCategory;
import java.util.List;

public interface IDialogHandler
{
    List<IDialogCategory> categories();
    
    IDialog get(final int p0);
}
