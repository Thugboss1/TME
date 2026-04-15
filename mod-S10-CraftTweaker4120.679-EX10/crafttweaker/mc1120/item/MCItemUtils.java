// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.item;

import crafttweaker.mc1120.data.NBTConverter;
import crafttweaker.api.entity.IEntityDefinition;
import stanhebben.zenscript.annotations.Optional;
import java.util.function.Predicate;
import java.util.function.Function;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.util.Objects;
import java.util.regex.Pattern;
import java.util.HashSet;
import java.util.Collections;
import crafttweaker.api.data.DataList;
import crafttweaker.api.data.DataMap;
import crafttweaker.api.data.IData;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import it.unimi.dsi.fastutil.shorts.Short2ShortOpenHashMap;
import crafttweaker.api.enchantments.IEnchantment;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import crafttweaker.api.potions.IPotionEffect;
import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.Potion;
import crafttweaker.api.potions.IPotion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.Items;
import crafttweaker.api.item.IItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import java.util.Comparator;
import crafttweaker.mc1120.commands.Commands;
import java.util.Collection;
import net.minecraft.item.Item;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import crafttweaker.api.item.IItemUtils;

public class MCItemUtils implements IItemUtils
{
    private static ArrayList<ItemStack> ITEMLIST;
    
    public static void createItemList() {
        final ArrayList<ItemStack> itemList = new ArrayList<ItemStack>();
        final List<Item> items = new ArrayList<Item>(BracketHandlerItem.getItemNames().values());
        items.sort(Commands.ITEM_COMPARATOR);
        for (final Item item : items) {
            if (item != null) {
                final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                item.func_150895_a(CreativeTabs.field_78027_g, (NonNullList)list);
                if (!list.isEmpty()) {
                    itemList.addAll((Collection<? extends ItemStack>)list);
                }
                else {
                    final ItemStack stack = new ItemStack(item, 1, 0);
                    itemList.add(stack);
                }
            }
        }
        MCItemUtils.ITEMLIST = itemList;
    }
    
    @Override
    public IItemStack createPotion(final Object[]... params) {
        final ItemStack item = new ItemStack((Item)Items.field_151068_bn, 1, 0);
        final List<PotionEffect> potionEffects = new ArrayList<PotionEffect>();
        for (final Object[] param : params) {
            if (param.length == 3 && param[0] instanceof IPotion) {
                final IPotion iPotion = (IPotion)param[0];
                if (param[1] instanceof Integer) {
                    final int amplifier = (int)param[1];
                    if (param[2] instanceof Integer) {
                        final int duration = (int)param[2];
                        final PotionEffect effect = new PotionEffect((Potion)iPotion.getInternal(), duration, amplifier);
                        potionEffects.add(effect);
                    }
                }
            }
        }
        PotionUtils.func_185184_a(item, (Collection)potionEffects);
        return new MCItemStack(item);
    }
    
    @Override
    public IItemStack createPotion(final IPotionEffect... params) {
        final ItemStack item = new ItemStack((Item)Items.field_151068_bn, 1, 0);
        final List<PotionEffect> potionEffects = Stream.of(params).map(k -> k.getInternal()).collect((Collector<? super Object, ?, List<PotionEffect>>)Collectors.toList());
        PotionUtils.func_185184_a(item, (Collection)potionEffects);
        return new MCItemStack(item);
    }
    
    @Override
    public IItemStack enchantItem(final IItemStack item, final IEnchantment... enchantments) {
        ItemStack base = (ItemStack)item.getInternal();
        NBTTagCompound tag = base.func_77978_p();
        final Short2ShortOpenHashMap enchantmentMap = new Short2ShortOpenHashMap();
        String baseKey;
        if (base.func_77973_b() == Items.field_151134_bR || base.func_77973_b() == Items.field_151122_aG) {
            if (base.func_77973_b() == Items.field_151122_aG) {
                base = new ItemStack(Items.field_151134_bR);
                base.func_77982_d(tag);
            }
            baseKey = "StoredEnchantments";
        }
        else {
            baseKey = "ench";
        }
        if (tag != null && tag.func_74764_b(baseKey)) {
            final NBTTagList list = tag.func_150295_c(baseKey, 10);
            for (int i = 0; i < list.func_74745_c(); ++i) {
                final NBTTagCompound ench = list.func_150305_b(i);
                enchantmentMap.put(ench.func_74765_d("id"), ench.func_74765_d("lvl"));
            }
        }
        else if (tag == null) {
            tag = new NBTTagCompound();
            base.func_77982_d(tag);
        }
        for (final IEnchantment ench2 : enchantments) {
            final NBTTagCompound eTag = (NBTTagCompound)ench2.makeNBTInternal();
            enchantmentMap.put(eTag.func_74765_d("id"), eTag.func_74765_d("lvl"));
        }
        final NBTTagList result = new NBTTagList();
        for (final Map.Entry<Short, Short> j : enchantmentMap.entrySet()) {
            final NBTTagCompound eTag2 = new NBTTagCompound();
            eTag2.func_74777_a("id", (short)j.getKey());
            eTag2.func_74777_a("lvl", (short)j.getValue());
            result.func_74742_a((NBTBase)eTag2);
        }
        tag.func_74782_a(baseKey, (NBTBase)result);
        return new MCItemStack(base);
    }
    
    @Override
    public IItemStack createEnchantedBook(final IEnchantment... enchantments) {
        final NBTTagList enchants = new NBTTagList();
        for (final IEnchantment ench : enchantments) {
            enchants.func_74742_a((NBTBase)ench.makeNBTInternal());
        }
        final ItemStack book = new ItemStack(Items.field_151134_bR);
        final NBTTagCompound result = new NBTTagCompound();
        result.func_74782_a("StoredEnchantments", (NBTBase)enchants);
        book.func_77982_d(result);
        return new MCItemStack(book);
    }
    
    @Override
    public IData combineEnchantments(final String baseKey, final IEnchantment... enchantments) {
        final List<IData> enchantmentsList = new ArrayList<IData>();
        for (final IEnchantment enchDef : enchantments) {
            enchantmentsList.add(new DataMap(enchDef.makeTagInternal(), false));
        }
        return new DataMap((Map<String, IData>)Collections.singletonMap(baseKey, new DataList(enchantmentsList, false)), false);
    }
    
    @Override
    public IData combineEnchantments(final IEnchantment... enchantments) {
        return this.combineEnchantments("ench", enchantments);
    }
    
    @Override
    public IItemStack[] getItemsByRegexRegistryName(final String regex) {
        final HashSet<String> alreadyChecked = new HashSet<String>();
        final Predicate<String> predicate = Pattern.compile(regex).asPredicate();
        return MCItemUtils.ITEMLIST.stream().filter(stack -> {
            final String currentRegName = Objects.toString(stack.func_77973_b().getRegistryName(), null);
            return currentRegName != null && alreadyChecked.add(currentRegName) && predicate.test(currentRegName);
        }).map(stack -> {
            ItemStack itemStack = null;
            if (stack.func_77942_o()) {
                new(net.minecraft.item.ItemStack.class)();
                new ItemStack(stack.func_77973_b(), 1, stack.func_77960_j());
            }
            else {
                itemStack = stack;
            }
            return itemStack;
        }).map((Function<? super Object, ?>)CraftTweakerMC::getIItemStack).filter(Objects::nonNull).toArray(IItemStack[]::new);
    }
    
    @Override
    public IItemStack getItem(final String location, @Optional final int meta) {
        return BracketHandlerItem.getItem(location, meta);
    }
    
    @Override
    public IItemStack[] getItemsByRegexUnlocalizedName(final String regex) {
        final Predicate<String> predicate = Pattern.compile(regex).asPredicate();
        return MCItemUtils.ITEMLIST.stream().filter(stack -> predicate.test(stack.func_77977_a())).map((Function<? super Object, ?>)CraftTweakerMC::getIItemStack).filter(Objects::nonNull).toArray(IItemStack[]::new);
    }
    
    @Override
    public IItemStack createSpawnEgg(final IEntityDefinition entity, @Optional final IData customNBT) {
        final ItemStack item = new ItemStack(Items.field_151063_bx, 1, 0);
        NBTTagCompound baseTag;
        if (customNBT != null) {
            baseTag = (NBTTagCompound)NBTConverter.from(customNBT);
        }
        else {
            baseTag = new NBTTagCompound();
        }
        NBTTagCompound entityTag;
        if (baseTag.func_74764_b("EntityTag")) {
            entityTag = baseTag.func_74775_l("EntityTag");
        }
        else {
            entityTag = new NBTTagCompound();
        }
        entityTag.func_74778_a("id", entity.getId());
        baseTag.func_74782_a("EntityTag", (NBTBase)entityTag);
        item.func_77982_d(baseTag);
        return new MCItemStack(item);
    }
}
