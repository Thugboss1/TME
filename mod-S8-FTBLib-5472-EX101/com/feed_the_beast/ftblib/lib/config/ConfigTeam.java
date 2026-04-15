// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.config;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import java.util.Iterator;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.util.text.ITextComponent;
import java.util.function.Consumer;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import java.util.function.Supplier;

public class ConfigTeam extends ConfigValue
{
    public static final String TEAM_ID = "team";
    private final Supplier<ForgeTeam> get;
    private final Consumer<ForgeTeam> set;
    
    public ConfigTeam(final Supplier<ForgeTeam> g, final Consumer<ForgeTeam> s) {
        this.get = g;
        this.set = s;
    }
    
    @Override
    public String getId() {
        return "team";
    }
    
    @Override
    public ITextComponent getStringForGUI() {
        return this.get.get().getTitle();
    }
    
    @Override
    public String getString() {
        return this.get.get().getId();
    }
    
    @Override
    public boolean getBoolean() {
        return this.get.get().isValid();
    }
    
    @Override
    public int getInt() {
        return this.get.get().getUID();
    }
    
    @Override
    public ConfigTeam copy() {
        throw new IllegalStateException("Not supported!");
    }
    
    @Override
    public Color4I getColor() {
        return this.get.get().getColor().getColor();
    }
    
    @Override
    public void addInfo(final ConfigValueInstance inst, final List<String> list) {
    }
    
    @Override
    public List<String> getVariants() {
        final List<String> list = new ArrayList<String>();
        for (final ForgeTeam team : this.get.get().universe.getTeams()) {
            list.add(team.getId());
        }
        list.sort(null);
        return list;
    }
    
    @Override
    public void onClicked(final IOpenableGui gui, final ConfigValueInstance inst, final MouseButton button, final Runnable callback) {
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt, final String key) {
        nbt.func_74777_a(key, (short)this.getInt());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt, final String key) {
        final NBTBase id = nbt.func_74781_a(key);
        if (id instanceof NBTTagString) {
            this.set.accept(this.get.get().universe.getTeam(((NBTTagString)id).func_150285_a_()));
        }
        else if (id instanceof NBTPrimitive) {
            this.set.accept(this.get.get().universe.getTeam(((NBTPrimitive)id).func_150289_e()));
        }
    }
    
    @Override
    public void writeData(final DataOut data) {
        final ForgeTeam team = this.get.get();
        final Collection<ForgeTeam> teams = team.universe.getTeams();
        data.writeVarInt(teams.size());
        for (final ForgeTeam t : teams) {
            data.writeShort(t.getUID());
            data.writeString(t.getId());
            data.writeTextComponent(t.getTitle());
            data.writeIcon(t.getIcon());
        }
        data.writeString(this.getString());
    }
    
    @Override
    public void readData(final DataIn data) {
        throw new IllegalStateException("Can't read Team property!");
    }
}
