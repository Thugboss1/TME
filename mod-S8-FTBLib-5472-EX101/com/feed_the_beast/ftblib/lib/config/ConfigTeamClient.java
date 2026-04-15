// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.util.FinalIDObject;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiSelectTeamValue;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import java.util.HashMap;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import java.util.Map;

public class ConfigTeamClient extends ConfigString
{
    public final Map<String, TeamInst> map;
    
    public ConfigTeamClient(final String v) {
        super(v, ForgeTeam.TEAM_ID_PATTERN);
        this.map = new HashMap<String, TeamInst>();
    }
    
    @Override
    public String getId() {
        return "team";
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        final TeamInst inst = this.map.get(this.getString());
        if (inst != null) {
            return inst.title.func_150259_f();
        }
        return super.getStringForGUI();
    }
    
    @Override
    public ConfigTeamClient copy() {
        final ConfigTeamClient config = new ConfigTeamClient(this.getString());
        for (final TeamInst inst : this.map.values()) {
            final TeamInst inst2 = new TeamInst(inst.uid, inst.getId());
            inst2.title = inst.title.func_150259_f();
            inst2.icon = inst.icon.copy();
            config.map.put(inst2.getId(), inst2);
        }
        return config;
    }
    
    @Override
    public Color4I getColor() {
        return Color4I.LIGHT_GREEN;
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
    }
    
    @Override
    public List<String> getVariants() {
        return new ArrayList<String>(this.map.keySet());
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
        if (inst.getCanEdit()) {
            new GuiSelectTeamValue(this, gui, callback).openGui();
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74778_a(key, this.getString());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        final NBTBase id = nbt.func_74781_a(key);
        if (id instanceof NBTTagString) {
            this.setString(((NBTTagString)id).func_150285_a_());
        }
        else if (id instanceof NBTPrimitive) {
            final ForgeTeam team = null;
            final short ids = ((NBTPrimitive)id).func_150289_e();
            for (final TeamInst inst : this.map.values()) {
                if (inst.uid == ids) {
                    this.setString(inst.getId());
                }
            }
        }
    }
    
    @Override
    public void writeData(final DataOut data) {
        throw new IllegalStateException("Can't write Team client property!");
    }
    
    @Override
    public void readData(final DataIn data) {
        final int s = data.readVarInt();
        this.map.clear();
        for (int i = 0; i < s; ++i) {
            final short uid = data.readShort();
            final String id = data.readString();
            final TeamInst inst = new TeamInst(uid, id);
            inst.title = data.readTextComponent();
            inst.icon = data.readIcon();
            this.map.put(inst.getId(), inst);
        }
        this.setString(data.readString());
    }
    
    public static class TeamInst extends FinalIDObject
    {
        public final short uid;
        public ITextComponent title;
        public Icon icon;
        
        public TeamInst(final short u, final String id) {
            super(id);
            this.uid = u;
        }
    }
}
