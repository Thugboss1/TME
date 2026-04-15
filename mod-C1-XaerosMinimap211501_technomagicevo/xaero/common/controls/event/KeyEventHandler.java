// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.controls.event;

import java.util.List;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyConflictContext;
import xaero.common.IXaeroMinimap;
import xaero.common.XaeroMinimapSession;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import net.minecraft.client.settings.KeyBinding;
import java.util.ArrayList;

public class KeyEventHandler
{
    public ArrayList<KeyEvent> keyEvents;
    public ArrayList<KeyEvent> oldKeyEvents;
    
    public KeyEventHandler() {
        this.keyEvents = new ArrayList<KeyEvent>();
        this.oldKeyEvents = new ArrayList<KeyEvent>();
    }
    
    private boolean eventExists(final KeyBinding kb) {
        for (final KeyEvent o : this.keyEvents) {
            if (o.getKb() == kb) {
                return true;
            }
        }
        return this.oldEventExists(kb);
    }
    
    private boolean oldEventExists(final KeyBinding kb) {
        for (final KeyEvent o : this.oldKeyEvents) {
            if (o.getKb() == kb) {
                return true;
            }
        }
        return false;
    }
    
    public void handleEvents(final Minecraft mc, final XaeroMinimapSession minimapSession) {
        for (int i = 0; i < this.oldKeyEvents.size(); ++i) {
            final KeyEvent ke = this.oldKeyEvents.get(i);
            if (!minimapSession.getControls().isDown(ke.getKb())) {
                minimapSession.getControls().keyUp(ke.getKb(), ke.isTickEnd());
                while (ke.getKb().func_151468_f()) {}
                this.oldKeyEvents.remove(i);
                --i;
            }
        }
        for (int i = 0; i < this.keyEvents.size(); ++i) {
            final KeyEvent ke = this.keyEvents.get(i);
            if (mc.field_71462_r == null && (!ke.wasFiredOnce() || minimapSession.getControls().isDown(ke.getKb()))) {
                minimapSession.getControls().keyDown(ke.getKb(), ke.isTickEnd(), ke.isRepeat());
            }
            if (!ke.isRepeat() || !minimapSession.getControls().isDown(ke.getKb())) {
                if (!this.oldEventExists(ke.getKb())) {
                    this.oldKeyEvents.add(ke);
                }
                this.keyEvents.remove(i);
                --i;
            }
            ke.setFiredOnce();
        }
    }
    
    public void onKeyInput(final Minecraft mc, final IXaeroMinimap modMain, final XaeroMinimapSession minimapSession) {
        if (mc.field_71462_r != null) {
            return;
        }
        final List<KeyBinding> kbs = modMain.getControlsRegister().keybindings;
        final List<KeyBinding> vkbs = modMain.getControlsRegister().vanillaKeyBindings;
        for (final KeyBinding kb : kbs) {
            try {
                boolean pressed = false;
                if (vkbs.contains(kb)) {
                    pressed = kb.func_151470_d();
                }
                else {
                    pressed = (kb.func_151468_f() && kb.getKeyModifier().isActive((IKeyConflictContext)KeyConflictContext.IN_GAME));
                    while (kb.func_151468_f()) {}
                }
                if (!pressed || this.eventExists(kb)) {
                    continue;
                }
                this.keyEvents.add(new KeyEvent(kb, false, modMain.getSettings().isKeyRepeat(kb), true));
            }
            catch (final Exception ex) {}
        }
    }
}
