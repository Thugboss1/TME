// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler.data;

import java.util.List;

public interface IDialogCategory
{
    List<IDialog> dialogs();
    
    String getName();
    
    IDialog create();
}
