// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui;

import java.util.List;
import net.minecraft.util.text.translation.I18n;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import net.minecraft.entity.player.EntityPlayer;
import com.creativemd.creativecore.common.gui.container.IControlParent;

public abstract class CoreControl
{
    public IControlParent parent;
    public String name;
    public boolean enabled;
    private int id;
    
    public void setID(final int id) {
        this.id = id;
    }
    
    public int getID() {
        return this.id;
    }
    
    public CoreControl(final String name) {
        this.id = -1;
        this.name = name;
        this.enabled = true;
    }
    
    public CoreControl setEnabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    
    public void onOpened() {
    }
    
    public void onClosed() {
    }
    
    public void onTick() {
    }
    
    public boolean is(final String... name) {
        for (int i = 0; i < name.length; ++i) {
            if (this.name.equalsIgnoreCase(name[i])) {
                return true;
            }
        }
        return false;
    }
    
    public boolean hasParent() {
        return this.parent != null;
    }
    
    public EntityPlayer getPlayer() {
        if (this.hasParent()) {
            return this.parent.getPlayer();
        }
        return null;
    }
    
    public boolean isRemote() {
        return this.getPlayer().field_70170_p.field_72995_K;
    }
    
    public boolean raiseEvent(final ControlEvent event) {
        return this.parent != null && ((CoreControl)this.parent).raiseEvent(event);
    }
    
    public void addListener(final Object listener) {
        if (this.parent != null) {
            ((CoreControl)this.parent).addListener(listener);
        }
    }
    
    public void removeListener(final Object listener) {
        if (this.parent != null) {
            ((CoreControl)this.parent).removeListener(listener);
        }
    }
    
    public boolean isInteractable() {
        return this.enabled && (!this.hasParent() || ((CoreControl)this.parent).isInteractable());
    }
    
    public void moveControlAbove(final CoreControl controlInBack) {
        if (this.hasParent()) {
            this.parent.moveControlAbove(this, controlInBack);
        }
    }
    
    public void moveControlBehind(final CoreControl controlInFront) {
        if (this.hasParent()) {
            this.parent.moveControlBehind(this, controlInFront);
        }
    }
    
    public void moveControlToBottom() {
        if (this.hasParent()) {
            this.parent.moveControlToBottom(this);
        }
    }
    
    public void moveControlToTop() {
        if (this.hasParent()) {
            this.parent.moveControlToTop(this);
        }
    }
    
    public static String translateOrDefault(final String text, final String defaultText) {
        if (I18n.func_94522_b(text)) {
            translate(text);
        }
        return defaultText;
    }
    
    public static String translateOrNull(final String text) {
        if (I18n.func_94522_b(text)) {
            return translate(text);
        }
        return null;
    }
    
    public static String translate(final String text) {
        return I18n.func_74838_a(text);
    }
    
    public static List<String> translate(final List<String> lines) {
        for (int i = 0; i < lines.size(); ++i) {
            lines.set(i, translate(lines.get(i)));
        }
        return lines;
    }
}
