// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.item;

import net.minecraft.nbt.NBTBase;
import com.google.gson.JsonPrimitive;
import java.util.Objects;
import com.google.gson.JsonObject;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import javax.annotation.Nullable;
import com.google.gson.JsonElement;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;

public final class ItemEntry
{
    public static final ItemEntry EMPTY;
    public final Item item;
    public final int metadata;
    public final NBTTagCompound nbt;
    public final NBTTagCompound caps;
    private int hashCode;
    private ItemStack stack;
    
    public static ItemEntry get(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemEntry.EMPTY;
        }
        final Item item = stack.func_77973_b();
        final int metadata = stack.func_77960_j();
        final NBTTagCompound nbt0 = stack.serializeNBT();
        final NBTTagCompound nbt2 = (NBTTagCompound)nbt0.func_74781_a("tag");
        final NBTTagCompound caps = (NBTTagCompound)nbt0.func_74781_a("ForgeCaps");
        return new ItemEntry(item, metadata, nbt2, caps);
    }
    
    public static ItemEntry fromJson(@Nullable final JsonElement json0) {
        if (JsonUtils.isNull(json0) || !json0.isJsonObject()) {
            return ItemEntry.EMPTY;
        }
        final JsonObject json = json0.getAsJsonObject();
        Item item = null;
        if (json.has("item")) {
            item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(json.get("item").getAsString()));
        }
        if (item == null || item == Items.field_190931_a) {
            return ItemEntry.EMPTY;
        }
        int meta = 0;
        if (json.has("data") && item.func_77614_k()) {
            meta = json.get("data").getAsInt();
        }
        NBTTagCompound nbt = null;
        if (json.has("nbt")) {
            nbt = (NBTTagCompound)JsonUtils.toNBT(json.get("nbt"));
        }
        NBTTagCompound caps = null;
        if (json.has("caps")) {
            caps = (NBTTagCompound)JsonUtils.toNBT(json.get("caps"));
        }
        return new ItemEntry(item, meta, nbt, caps);
    }
    
    public ItemEntry(final Item i, final int m, @Nullable final NBTTagCompound n, @Nullable final NBTTagCompound c) {
        this.stack = null;
        this.item = i;
        this.metadata = m;
        this.nbt = n;
        this.caps = c;
        this.hashCode = 0;
    }
    
    public boolean isEmpty() {
        return this == ItemEntry.EMPTY;
    }
    
    @Override
    public int hashCode() {
        if (this.isEmpty()) {
            return 0;
        }
        if (this.hashCode == 0) {
            this.hashCode = Objects.hash(this.item, this.metadata, this.nbt, this.caps);
            if (this.hashCode == 0) {
                this.hashCode = 1;
            }
        }
        return this.hashCode;
    }
    
    public boolean equalsEntry(final ItemEntry entry) {
        return entry == this || (this.item == entry.item && this.metadata == entry.metadata && Objects.equals(this.nbt, entry.nbt) && Objects.equals(this.caps, entry.caps));
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o != null && o.getClass() == ItemEntry.class && this.equalsEntry((ItemEntry)o));
    }
    
    @Override
    public String toString() {
        final StringBuilder builder = new StringBuilder();
        this.toString(builder);
        return builder.toString();
    }
    
    public void toString(final StringBuilder builder) {
        builder.append(this.item.getRegistryName());
        builder.append(' ');
        if (this.metadata == 32767) {
            builder.append('*');
        }
        else {
            builder.append(this.metadata);
        }
        if (this.nbt != null || this.caps != null) {
            builder.append(' ');
            builder.append(this.nbt);
        }
        if (this.caps != null) {
            builder.append(' ');
            builder.append(this.caps);
        }
    }
    
    public ItemStack getStack(final int count, final boolean copy) {
        if (count <= 0 || this.isEmpty()) {
            return ItemStack.field_190927_a;
        }
        if (this.stack == null) {
            (this.stack = new ItemStack(this.item, 1, this.metadata, this.caps)).func_77982_d(this.nbt);
        }
        ItemStack stack1;
        if (copy) {
            stack1 = this.stack.func_77946_l();
        }
        else {
            stack1 = this.stack;
        }
        stack1.func_190920_e(count);
        return stack1;
    }
    
    public JsonElement toJson() {
        final ResourceLocation id = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)this.item);
        if (this.nbt == null && this.caps == null && (this.metadata == 0 || !this.item.func_77614_k())) {
            return (JsonElement)new JsonPrimitive((id == null) ? "minecraft:air" : id.toString());
        }
        final JsonObject json = new JsonObject();
        json.addProperty("item", (id == null) ? "minecraft:air" : id.toString());
        if (this.item.func_77614_k()) {
            json.addProperty("data", (Number)this.metadata);
        }
        if (this.nbt != null) {
            json.add("nbt", JsonUtils.toJson((NBTBase)this.nbt));
        }
        if (this.caps != null) {
            json.add("caps", JsonUtils.toJson((NBTBase)this.caps));
        }
        return (JsonElement)json;
    }
    
    static {
        EMPTY = new ItemEntry(Items.field_190931_a, 0, null, null);
    }
}
