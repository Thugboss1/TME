// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.config;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import codechicken.nei.util.LogHelper;
import java.util.Iterator;
import java.util.HashMap;
import java.util.ArrayList;

public class OptionList extends OptionButton
{
    public static final OptionList root;
    public ArrayList<Option> optionList;
    public HashMap<String, Option> options;
    
    public static OptionList getOptionList(final String fullName) {
        Option o = OptionList.root.getOption(fullName);
        if (o == null) {
            OptionList.root.addOption(o = new OptionList(fullName));
        }
        return (OptionList)o;
    }
    
    public static void setOptionList(final OptionList list) {
        final OptionList prev = (OptionList)OptionList.root.getOption(list.fullName());
        if (prev == null) {
            OptionList.root.addOption(list);
        }
        else {
            list.parent = prev.parent;
            list.options = prev.options;
            list.optionList = prev.optionList;
            for (final Option o : list.optionList) {
                o.parent = list;
            }
            list.parent.options.put(list.fullName(), list);
            list.parent.optionList.remove(prev);
            list.parent.addSorted(list);
        }
    }
    
    public static String parent(final String fullName) {
        final int i = fullName.indexOf(46);
        if (i < 0) {
            return fullName;
        }
        return fullName.substring(0, i);
    }
    
    public static String child(final String fullName) {
        final int i = fullName.indexOf(46);
        return fullName.substring(i + 1);
    }
    
    public OptionList(final String name) {
        super(name);
        this.optionList = new ArrayList<Option>();
        this.options = new HashMap<String, Option>();
    }
    
    private OptionList subList(final String fullName) {
        OptionList o = (OptionList)this.getOption(fullName);
        if (o == null) {
            this.addOption(o = new OptionList(fullName));
        }
        return o;
    }
    
    public Option getOption(final String fullName) {
        if (fullName.contains(".")) {
            return this.subList(parent(fullName)).getOption(child(fullName));
        }
        return this.options.get(fullName);
    }
    
    public void addOption(final Option o) {
        o.namespace = this.fullName();
        this.addOption(o, o.fullName(), o.name);
    }
    
    private void addOption(final Option o, final String fullName, final String subName) {
        if (subName.contains(".")) {
            this.subList(parent(subName)).addOption(o, fullName, child(subName));
            return;
        }
        if (this.options.containsKey(subName)) {
            LogHelper.warn((Object)("Replacing option: " + fullName));
        }
        this.options.put(subName, o);
        this.addSorted(o);
        o.onAdded(this);
    }
    
    public void addSorted(final Option o) {
        this.optionList.add(o);
    }
    
    public GuiOptionList getGui(final GuiScreen parent, final OptionList list, final boolean world) {
        return this.parent.getGui(parent, list, world);
    }
    
    public void openGui(final GuiScreen parent, final boolean world) {
        Minecraft.func_71410_x().func_147108_a((GuiScreen)this.getGui(parent, this, world));
    }
    
    public void synthesizeEnvironment(final boolean world) {
        this.getGui(null, this, world).addWidgets();
    }
    
    @Override
    public boolean onClick(final int button) {
        this.openGui((GuiScreen)this.slot.getGui(), this.slot.getGui().worldConfig());
        return true;
    }
    
    @Override
    public boolean showWorldSelector() {
        return false;
    }
    
    @Override
    public void onAdded(final GuiOptionList.OptionScrollSlot slot) {
        super.onAdded(slot);
        this.globalConfigSet().config.getTag(this.configName()).useBraces();
        this.worldConfigSet().config.getTag(this.configName()).useBraces();
    }
    
    static {
        root = new RootOptionList();
    }
    
    private static class RootOptionList extends OptionList
    {
        public RootOptionList() {
            super(null);
        }
        
        @Override
        public ConfigSet globalConfigSet() {
            return null;
        }
        
        @Override
        public ConfigSet worldConfigSet() {
            return null;
        }
        
        @Override
        public OptionList configBase() {
            return null;
        }
        
        @Override
        public GuiOptionList getGui(final GuiScreen parent, final OptionList list, final boolean world) {
            return new GuiOptionList(parent, list, world);
        }
    }
}
