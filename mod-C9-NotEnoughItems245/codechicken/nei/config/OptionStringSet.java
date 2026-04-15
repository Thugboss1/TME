// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import java.util.Arrays;
import java.util.Collection;
import codechicken.lib.vec.Rectangle4i;
import java.util.Iterator;
import java.util.List;
import codechicken.nei.LayoutManager;
import codechicken.lib.gui.GuiDraw;
import java.util.HashMap;
import com.google.common.collect.ArrayListMultimap;
import java.util.Map;
import com.google.common.collect.Multimap;
import java.util.LinkedList;

public abstract class OptionStringSet extends Option
{
    public LinkedList<String> options;
    public Multimap<String, String> dependants;
    public Map<String, String> dependancies;
    public Multimap<String, String> groups;
    
    public OptionStringSet(final String name) {
        super(name);
        this.options = new LinkedList<String>();
        this.dependants = (Multimap<String, String>)ArrayListMultimap.create();
        this.dependancies = new HashMap<String, String>();
        this.groups = (Multimap<String, String>)ArrayListMultimap.create();
    }
    
    public void addDep(final String base, final String dep) {
        this.dependants.put((Object)dep, (Object)base);
        this.dependancies.put(base, dep);
    }
    
    @Override
    public void draw(final int mousex, final int mousey, final float frame) {
        this.drawPrefix();
        this.drawButtons();
        this.drawIcons();
    }
    
    public void drawPrefix() {
        GuiDraw.drawString(this.translateN(this.name, new Object[0]), 10, 6, -1);
    }
    
    public void drawButtons() {
        int x = this.buttonX();
        final List<String> values = this.values();
        for (final String option : this.options) {
            LayoutManager.drawButtonBackground(x, 0, 20, 20, true, values.contains(option) ? 1 : 0);
            x += 24;
        }
    }
    
    public abstract void drawIcons();
    
    @Override
    public List<String> handleTooltip(final int mousex, final int mousey, final List<String> currenttip) {
        if (new Rectangle4i(4, 4, 50, 20).contains(mousex, mousey)) {
            currenttip.add(this.translateN(this.name + ".tip", new Object[0]));
        }
        int x = this.buttonX();
        for (final String option : this.options) {
            if (new Rectangle4i(x, 0, 20, 20).contains(mousex, mousey)) {
                currenttip.add(this.translateN(this.name + "." + option, new Object[0]));
            }
            x += 24;
        }
        return currenttip;
    }
    
    @Override
    public void mouseClicked(final int x, final int y, final int button) {
        if (this.clickButton(x, y, button)) {
            playClickSound();
        }
    }
    
    public boolean clickButton(final int mousex, final int mousey, final int button) {
        int x = this.buttonX();
        final List<String> values = this.values();
        int i = 0;
        while (i < this.options.size()) {
            if (new Rectangle4i(x, 0, 20, 20).contains(mousex, mousey)) {
                final String s = this.options.get(i);
                final boolean set = values.contains(s);
                if (button == 0 && !set) {
                    this.setValue(s);
                    return true;
                }
                if (button == 1 && set) {
                    this.remValue(s);
                    return true;
                }
                return false;
            }
            else {
                x += 24;
                ++i;
            }
        }
        return false;
    }
    
    public void setValue(final String s) {
        if (this.values().contains(s)) {
            return;
        }
        final String dep = this.dependancies.get(s);
        if (dep != null) {
            this.setValue(dep);
        }
        if (this.groups.containsKey((Object)s)) {
            for (final String grp : this.groups.get((Object)s)) {
                this.setValue(grp);
            }
        }
        else {
            final List<String> setUtils = new LinkedList<String>(this.values());
            setUtils.add(s);
            this.setValues(setUtils);
        }
    }
    
    public void remValue(final String s) {
        for (final String dep : this.dependants.get((Object)s)) {
            this.remValue(dep);
        }
        if (this.groups.containsKey((Object)s)) {
            for (final String grp : this.groups.get((Object)s)) {
                this.remValue(grp);
            }
        }
        else {
            final List<String> values = new LinkedList<String>(this.values());
            values.remove(s);
            this.setValues(values);
        }
    }
    
    public void setValues(final List<String> values) {
        final StringBuilder sb = new StringBuilder();
        for (final String s : values) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(s);
        }
        this.getTag().setValue(sb.toString());
    }
    
    public List<String> values() {
        return Arrays.asList(this.renderTag().getValue().replace(" ", "").split(","));
    }
    
    public int buttonX() {
        return this.slot.slotWidth() - (24 * this.options.size() - 4);
    }
}
