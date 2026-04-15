// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data.element;

import java.lang.reflect.Type;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.init.Items;
import net.minecraft.command.NumberInvalidException;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandGive;
import slimeknights.mantle.client.book.BookLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import com.google.gson.JsonObject;
import net.minecraft.util.ResourceLocation;
import slimeknights.mantle.client.book.repository.BookRepository;

public class ItemStackData
{
    public String itemList;
    public transient BookRepository source;
    public transient ResourceLocation itemListLocation;
    public transient String action;
    public String id;
    public byte amount;
    public short damage;
    public JsonObject nbt;
    
    public ItemStackData() {
        this.itemList = null;
        this.itemListLocation = null;
        this.id = "";
        this.amount = 1;
        this.damage = 0;
    }
    
    public NonNullList<ItemStack> getItems() {
        if (this.itemListLocation != null && this.source.resourceExists(this.itemListLocation)) {
            try {
                final ItemsList itemsList = (ItemsList)BookLoader.GSON.fromJson(this.source.resourceToString(this.source.getResource(this.itemListLocation)), (Class)ItemsList.class);
                final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191197_a(itemsList.items.length, (Object)ItemStack.field_190927_a);
                for (int i = 0; i < itemsList.items.length; ++i) {
                    items.set(i, (Object)itemsList.items[i].getItem());
                }
                this.action = itemsList.action;
                return items;
            }
            catch (final Exception ex) {}
        }
        return (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)this.getItem());
    }
    
    private ItemStack getItem() {
        boolean isMissingItem = false;
        Item item;
        try {
            item = CommandGive.func_147179_f((ICommandSender)null, this.id);
        }
        catch (final NumberInvalidException e) {
            item = Item.func_150898_a(Blocks.field_180401_cv);
            isMissingItem = true;
        }
        if (item == Items.field_190931_a) {
            item = Item.func_150898_a(Blocks.field_180401_cv);
            isMissingItem = true;
        }
        final ItemStack itemStack = new ItemStack(item, (int)this.amount, (int)this.damage);
        if (this.nbt != null) {
            try {
                itemStack.func_77982_d(JsonToNBT.func_180713_a(filterJsonQuotes(this.nbt.toString())));
            }
            catch (final NBTException ex) {}
        }
        if (isMissingItem) {
            final NBTTagCompound display = itemStack.func_190925_c("display");
            display.func_74778_a("Name", "§rUnknown Item");
            final NBTTagList lore = new NBTTagList();
            lore.func_74742_a((NBTBase)new NBTTagString("§r§eItem Name:"));
            lore.func_74742_a((NBTBase)new NBTTagString("§r§e" + this.id));
            display.func_74782_a("Lore", (NBTBase)lore);
        }
        return itemStack;
    }
    
    public static ItemStackData getItemStackData(final ItemStack stack) {
        return getItemStackData(stack, false);
    }
    
    public static ItemStackData getItemStackData(final ItemStack stack, final boolean ignoreNbt) {
        final ItemStackData data = new ItemStackData();
        data.id = ((ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b())).toString();
        data.amount = (byte)stack.func_190916_E();
        data.damage = (short)stack.func_77952_i();
        if (!ignoreNbt && stack.func_77978_p() != null) {
            data.nbt = BookLoader.GSON.toJsonTree((Object)stack.func_77978_p(), (Type)NBTTagCompound.class).getAsJsonObject();
        }
        return data;
    }
    
    public static String filterJsonQuotes(final String s) {
        return s.replaceAll("\"(\\w+)\"\\s*:", "$1: ");
    }
    
    private static class ItemsList
    {
        public ItemStackData[] items;
        public String action;
        
        private ItemsList() {
            this.items = new ItemStackData[0];
        }
    }
    
    public static class ItemLink
    {
        public ItemStackData item;
        public boolean damageSensitive;
        public String action;
        
        public ItemLink() {
            this.item = new ItemStackData();
            this.damageSensitive = false;
            this.action = "";
        }
    }
}
