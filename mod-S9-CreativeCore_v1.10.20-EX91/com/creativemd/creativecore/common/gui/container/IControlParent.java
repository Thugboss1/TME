// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.container;

import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.CoreControl;
import java.util.List;

public interface IControlParent
{
    List getControls();
    
    void refreshControls();
    
    CoreControl get(final String p0);
    
    boolean has(final String p0);
    
    EntityPlayer getPlayer();
    
    default void removeControls(final String... exclude) {
        final List controls = this.getControls();
        int i = 0;
        while (i < controls.size()) {
            boolean canBeDeleted = true;
            if (controls.get(i) instanceof CoreControl) {
                for (int j = 0; j < exclude.length; ++j) {
                    if (controls.get(i).name.contains(exclude[j])) {
                        canBeDeleted = false;
                        break;
                    }
                }
            }
            if (canBeDeleted) {
                controls.remove(i);
            }
            else {
                ++i;
            }
        }
    }
    
    default void moveControlBehind(final CoreControl control, final CoreControl controlInBack) {
        final List controls = this.getControls();
        if (controls.contains(controlInBack) && controls.remove(control) && controls.indexOf(controlInBack) + 1 < controls.size()) {
            controls.add(controls.indexOf(controlInBack) + 1, control);
        }
        else {
            this.moveControlToBottom(control);
        }
        this.refreshControls();
    }
    
    default void moveControlAbove(final CoreControl control, final CoreControl controlInFront) {
        final List controls = this.getControls();
        if (controls.contains(controlInFront) && controls.remove(control)) {
            controls.add(controls.indexOf(controlInFront), control);
        }
        this.refreshControls();
    }
    
    default void moveControlToTop(final CoreControl control) {
        final List controls = this.getControls();
        if (controls.remove(control)) {
            controls.add(0, control);
        }
        this.refreshControls();
    }
    
    default void moveControlToBottom(final CoreControl control) {
        final List controls = this.getControls();
        if (controls.remove(control)) {
            controls.add(control);
        }
        this.refreshControls();
    }
}
