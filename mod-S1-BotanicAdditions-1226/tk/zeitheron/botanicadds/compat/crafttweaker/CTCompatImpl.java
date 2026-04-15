// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.compat.crafttweaker;

import java.util.function.Consumer;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.IAction;
import java.util.LinkedList;
import tk.zeitheron.botanicadds.compat.crafttweaker.core.ICTCompat;

public class CTCompatImpl implements ICTCompat
{
    private static final LinkedList<IAction> lateActions;
    
    @Override
    public void onLoadComplete() {
        CTCompatImpl.lateActions.forEach(CraftTweakerAPI::apply);
        CTCompatImpl.lateActions.clear();
    }
    
    @Override
    public void init() {
        CTCompatImpl.lateActions.forEach(CraftTweakerAPI::apply);
        CTCompatImpl.lateActions.clear();
    }
    
    @Override
    public void addLateAction(final Object action) {
        CTCompatImpl.lateActions.addLast((IAction)action);
    }
    
    static {
        lateActions = new LinkedList<IAction>();
    }
}
