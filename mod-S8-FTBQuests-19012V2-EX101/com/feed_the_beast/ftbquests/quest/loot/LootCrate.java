// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.loot;

import net.minecraft.nbt.NBTTagString;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import java.util.regex.Pattern;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public final class LootCrate
{
    public final RewardTable table;
    public String stringID;
    public String itemName;
    public Color4I color;
    public boolean glow;
    public EntityWeight drops;
    
    public LootCrate(final RewardTable t) {
        this.table = t;
        this.stringID = t.toString();
        this.itemName = "";
        this.color = Color4I.WHITE;
        this.glow = false;
        this.drops = new EntityWeight();
    }
    
    public void writeData(final NBTTagCompound nbt) {
        nbt.func_74778_a("string_id", this.stringID);
        if (!this.itemName.isEmpty()) {
            nbt.func_74778_a("item_name", this.itemName);
        }
        nbt.func_74768_a("color", this.color.rgb());
        if (this.glow) {
            nbt.func_74757_a("glow", true);
        }
        final NBTTagCompound nbt2 = new NBTTagCompound();
        this.drops.writeData(nbt2);
        nbt.func_74782_a("drops", (NBTBase)nbt2);
    }
    
    public void readData(final NBTTagCompound nbt) {
        this.stringID = nbt.func_74779_i("string_id");
        this.itemName = nbt.func_74779_i("item_name");
        this.color = Color4I.rgb(nbt.func_74762_e("color"));
        this.glow = nbt.func_74767_n("glow");
        this.drops.readData(nbt.func_74775_l("drops"));
    }
    
    public void writeNetData(final DataOut data) {
        data.writeString(this.stringID);
        data.writeString(this.itemName);
        data.writeInt(this.color.rgb());
        data.writeBoolean(this.glow);
        this.drops.writeNetData(data);
    }
    
    public void readNetData(final DataIn data) {
        this.stringID = data.readString();
        this.itemName = data.readString();
        this.color = Color4I.rgb(data.readInt());
        this.glow = data.readBoolean();
        this.drops.readNetData(data);
    }
    
    public void getConfig(final ConfigGroup config) {
        config.addString("id", () -> this.stringID, v -> this.stringID = v, "", Pattern.compile("[a-z0-9_]+"));
        config.addString("item_name", () -> this.itemName, v -> this.itemName = v, "");
        config.addString("color", () -> this.color.toString(), v -> this.color = Color4I.fromString(v), "#FFFFFF", Pattern.compile("^#[a-fA-F0-9]{6}$"));
        config.addBool("glow", () -> this.glow, v -> this.glow = v, true);
        final ConfigGroup d = config.getGroup("drops");
        d.setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitydrops", new Object[0]));
        d.addInt("passive", () -> this.drops.passive, v -> this.drops.passive = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.passive", new Object[0]));
        d.addInt("monster", () -> this.drops.monster, v -> this.drops.monster = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.monster", new Object[0]));
        d.addInt("boss", () -> this.drops.boss, v -> this.drops.boss = v, 0, 0, Integer.MAX_VALUE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.loot.entitytype.boss", new Object[0]));
    }
    
    public String getStringID() {
        return this.stringID.isEmpty() ? QuestObjectBase.getCodeString(this.table) : this.stringID;
    }
    
    public ItemStack createStack() {
        final ItemStack stack = new ItemStack(FTBQuestsItems.LOOTCRATE);
        stack.func_77983_a("type", (NBTBase)new NBTTagString(this.getStringID()));
        return stack;
    }
}
