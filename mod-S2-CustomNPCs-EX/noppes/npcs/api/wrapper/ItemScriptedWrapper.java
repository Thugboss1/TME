// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import java.util.TreeMap;
import java.util.Map;
import java.util.Iterator;
import noppes.npcs.EventHooks;
import noppes.npcs.controllers.ScriptController;
import net.minecraftforge.fml.common.eventhandler.Event;
import noppes.npcs.constants.EnumScriptType;
import net.minecraft.nbt.NBTBase;
import noppes.npcs.NBTTags;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.controllers.SyncController;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.items.ItemScripted;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import noppes.npcs.controllers.ScriptContainer;
import java.util.List;
import noppes.npcs.controllers.IScriptHandler;
import noppes.npcs.api.item.IItemScripted;

public class ItemScriptedWrapper extends ItemStackWrapper implements IItemScripted, IScriptHandler
{
    public List<ScriptContainer> scripts;
    public String scriptLanguage;
    public boolean enabled;
    public long lastInited;
    public boolean updateClient;
    public boolean durabilityShow;
    public double durabilityValue;
    public int durabilityColor;
    public int itemColor;
    public int stackSize;
    public boolean loaded;
    
    public ItemScriptedWrapper(final ItemStack item) {
        super(item);
        this.scripts = new ArrayList<ScriptContainer>();
        this.scriptLanguage = "ECMAScript";
        this.enabled = false;
        this.lastInited = -1L;
        this.updateClient = false;
        this.durabilityShow = true;
        this.durabilityValue = 1.0;
        this.durabilityColor = -1;
        this.itemColor = -1;
        this.stackSize = 64;
        this.loaded = false;
    }
    
    @Override
    public boolean hasTexture(final int damage) {
        return ItemScripted.Resources.containsKey(damage);
    }
    
    @Override
    public String getTexture(final int damage) {
        return ItemScripted.Resources.get(damage);
    }
    
    @Override
    public void setTexture(final int damage, final String texture) {
        if (damage == 0) {
            throw new CustomNPCsException("Can't set texture for 0", new Object[0]);
        }
        final String old = ItemScripted.Resources.get(damage);
        if (old == texture || (old != null && texture != null && old.equals(texture))) {
            return;
        }
        ItemScripted.Resources.put(damage, texture);
        SyncController.syncScriptItemsEverybody();
    }
    
    public NBTTagCompound getScriptNBT(final NBTTagCompound compound) {
        compound.func_74782_a("Scripts", (NBTBase)NBTTags.NBTScript(this.scripts));
        compound.func_74778_a("ScriptLanguage", this.scriptLanguage);
        compound.func_74757_a("ScriptEnabled", this.enabled);
        return compound;
    }
    
    @Override
    public NBTTagCompound getMCNbt() {
        final NBTTagCompound compound = super.getMCNbt();
        this.getScriptNBT(compound);
        compound.func_74757_a("DurabilityShow", this.durabilityShow);
        compound.func_74780_a("DurabilityValue", this.durabilityValue);
        compound.func_74768_a("DurabilityColor", this.durabilityColor);
        compound.func_74768_a("ItemColor", this.itemColor);
        compound.func_74768_a("MaxStackSize", this.stackSize);
        return compound;
    }
    
    public void setScriptNBT(final NBTTagCompound compound) {
        if (!compound.func_74764_b("Scripts")) {
            return;
        }
        this.scripts = NBTTags.GetScript(compound.func_150295_c("Scripts", 10), this);
        this.scriptLanguage = compound.func_74779_i("ScriptLanguage");
        this.enabled = compound.func_74767_n("ScriptEnabled");
    }
    
    @Override
    public void setMCNbt(final NBTTagCompound compound) {
        super.setMCNbt(compound);
        this.setScriptNBT(compound);
        this.durabilityShow = compound.func_74767_n("DurabilityShow");
        this.durabilityValue = compound.func_74769_h("DurabilityValue");
        if (compound.func_74764_b("DurabilityColor")) {
            this.durabilityColor = compound.func_74762_e("DurabilityColor");
        }
        this.itemColor = compound.func_74762_e("ItemColor");
        this.stackSize = compound.func_74762_e("MaxStackSize");
    }
    
    @Override
    public int getType() {
        return 6;
    }
    
    @Override
    public void runScript(final EnumScriptType type, final Event event) {
        if (!this.loaded) {
            this.loadScriptData();
            this.loaded = true;
        }
        if (!this.isEnabled()) {
            return;
        }
        if (ScriptController.Instance.lastLoaded > this.lastInited) {
            this.lastInited = ScriptController.Instance.lastLoaded;
            if (type != EnumScriptType.INIT) {
                EventHooks.onScriptItemInit(this);
            }
        }
        for (final ScriptContainer script : this.scripts) {
            script.run(type, event);
        }
    }
    
    private boolean isEnabled() {
        return this.enabled && ScriptController.HasStart;
    }
    
    @Override
    public boolean isClient() {
        return false;
    }
    
    @Override
    public boolean getEnabled() {
        return this.enabled;
    }
    
    @Override
    public void setEnabled(final boolean bo) {
        this.enabled = bo;
    }
    
    @Override
    public String getLanguage() {
        return this.scriptLanguage;
    }
    
    @Override
    public void setLanguage(final String lang) {
        this.scriptLanguage = lang;
    }
    
    @Override
    public List<ScriptContainer> getScripts() {
        return this.scripts;
    }
    
    @Override
    public String noticeString() {
        return "ScriptedItem";
    }
    
    @Override
    public Map<Long, String> getConsoleText() {
        final Map<Long, String> map = new TreeMap<Long, String>();
        int tab = 0;
        for (final ScriptContainer script : this.getScripts()) {
            ++tab;
            for (final Map.Entry<Long, String> entry : script.console.entrySet()) {
                map.put(entry.getKey(), " tab " + tab + ":\n" + entry.getValue());
            }
        }
        return map;
    }
    
    @Override
    public void clearConsole() {
        for (final ScriptContainer script : this.getScripts()) {
            script.console.clear();
        }
    }
    
    @Override
    public int getMaxStackSize() {
        return this.stackSize;
    }
    
    @Override
    public void setMaxStackSize(final int size) {
        if (size < 1 || size > 64) {
            throw new CustomNPCsException("Stacksize has to be between 1 and 64", new Object[0]);
        }
        this.stackSize = size;
    }
    
    @Override
    public double getDurabilityValue() {
        return this.durabilityValue;
    }
    
    @Override
    public void setDurabilityValue(final float value) {
        if (value != this.durabilityValue) {
            this.updateClient = true;
        }
        this.durabilityValue = value;
    }
    
    @Override
    public boolean getDurabilityShow() {
        return this.durabilityShow;
    }
    
    @Override
    public void setDurabilityShow(final boolean bo) {
        if (bo != this.durabilityShow) {
            this.updateClient = true;
        }
        this.durabilityShow = bo;
    }
    
    @Override
    public int getDurabilityColor() {
        return this.durabilityColor;
    }
    
    @Override
    public void setDurabilityColor(final int color) {
        if (color != this.durabilityColor) {
            this.updateClient = true;
        }
        this.durabilityColor = color;
    }
    
    @Override
    public int getColor() {
        return this.itemColor;
    }
    
    @Override
    public void setColor(final int color) {
        if (color != this.itemColor) {
            this.updateClient = true;
        }
        this.itemColor = color;
    }
    
    public void saveScriptData() {
        NBTTagCompound c = this.item.func_77978_p();
        if (c == null) {
            this.item.func_77982_d(c = new NBTTagCompound());
        }
        c.func_74782_a("ScriptedData", (NBTBase)this.getScriptNBT(new NBTTagCompound()));
    }
    
    public void loadScriptData() {
        final NBTTagCompound c = this.item.func_77978_p();
        if (c == null) {
            return;
        }
        this.setScriptNBT(c.func_74775_l("ScriptedData"));
    }
}
