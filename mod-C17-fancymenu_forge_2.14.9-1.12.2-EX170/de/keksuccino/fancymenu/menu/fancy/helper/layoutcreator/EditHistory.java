// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.layoutcreator;

import java.util.Iterator;
import de.keksuccino.konkrete.properties.PropertiesSection;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import de.keksuccino.konkrete.properties.PropertiesSet;
import java.util.ArrayList;
import java.util.List;

public class EditHistory
{
    protected LayoutEditorScreen editor;
    private List<Snapshot> history;
    private int current;
    private boolean preventSnapshotSaving;
    
    public EditHistory(final LayoutEditorScreen editor) {
        this.history = new ArrayList<Snapshot>();
        this.current = -1;
        this.preventSnapshotSaving = false;
        this.editor = editor;
    }
    
    public void saveSnapshot(final Snapshot snap) {
        if (!this.preventSnapshotSaving) {
            if (this.current < 0) {
                this.history.clear();
                this.history.add(snap);
                this.current = 0;
            }
            else if (this.current <= this.history.size() - 1) {
                final List<Snapshot> l = new ArrayList<Snapshot>();
                for (int i = 0; i <= this.current; ++i) {
                    l.add(this.history.get(i));
                }
                l.add(snap);
                this.history = l;
                this.current = this.history.size() - 1;
            }
            else {
                this.current = this.history.size() - 1;
                this.saveSnapshot(snap);
            }
        }
    }
    
    public Snapshot createSnapshot(final Runnable onSnapshotRestore) {
        return new Snapshot(this.editor, onSnapshotRestore);
    }
    
    public Snapshot createSnapshot() {
        return new Snapshot(this.editor, null);
    }
    
    public void setPreventSnapshotSaving(final boolean b) {
        this.preventSnapshotSaving = b;
    }
    
    public void stepBack() {
        if (this.current > -1 && this.current <= this.history.size() - 1) {
            final Snapshot snap = this.history.get(this.current);
            final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
            l.add(snap.snapshot);
            --this.current;
            snap.preSnapshotState = this.createSnapshot();
            final PreloadedLayoutEditorScreen neweditor = new PreloadedLayoutEditorScreen(this.editor.screen, l);
            neweditor.history = this;
            String single = null;
            if (this.editor instanceof PreloadedLayoutEditorScreen) {
                single = ((PreloadedLayoutEditorScreen)this.editor).single;
            }
            neweditor.single = single;
            neweditor.oriscale = this.editor.oriscale;
            this.editor = neweditor;
            Minecraft.func_71410_x().func_147108_a((GuiScreen)neweditor);
        }
    }
    
    public void stepForward() {
        if (this.current >= -1 && this.current < this.history.size() - 1) {
            ++this.current;
            final Snapshot snap = this.history.get(this.current).preSnapshotState;
            if (snap != null) {
                final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
                l.add(snap.snapshot);
                final PreloadedLayoutEditorScreen neweditor = new PreloadedLayoutEditorScreen(this.editor.screen, l);
                neweditor.history = this;
                String single = null;
                if (this.editor instanceof PreloadedLayoutEditorScreen) {
                    single = ((PreloadedLayoutEditorScreen)this.editor).single;
                }
                neweditor.single = single;
                neweditor.oriscale = this.editor.oriscale;
                this.editor = neweditor;
                Minecraft.func_71410_x().func_147108_a((GuiScreen)neweditor);
            }
        }
    }
    
    public static class Snapshot
    {
        public PropertiesSet snapshot;
        public Snapshot preSnapshotState;
        private Runnable run;
        
        public Snapshot(final LayoutEditorScreen editor, @Nullable final Runnable onSnapshotRestore) {
            this.snapshot = new PropertiesSet("menu");
            this.preSnapshotState = null;
            this.run = onSnapshotRestore;
            for (final PropertiesSection s : editor.getAllProperties()) {
                this.snapshot.addProperties(s);
            }
        }
        
        public void runSnapshotActions() {
            if (this.run != null) {
                this.run.run();
            }
        }
    }
}
