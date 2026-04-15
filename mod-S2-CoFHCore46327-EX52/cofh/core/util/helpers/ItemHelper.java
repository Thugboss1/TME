// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import java.util.Iterator;
import java.util.ArrayList;
import cofh.api.item.IInventoryContainerItem;
import java.util.List;
import net.minecraft.init.Blocks;
import cofh.api.item.IMultiModeItem;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTBase;
import com.google.common.base.Strings;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.OreDictionaryProxy;

public final class ItemHelper
{
    public static final String BLOCK = "block";
    public static final String ORE = "ore";
    public static final String CLUSTER = "cluster";
    public static final String DUST = "dust";
    public static final String INGOT = "ingot";
    public static final String PLATE = "plate";
    public static final String COIN = "coin";
    public static final String NUGGET = "nugget";
    public static final String LOG = "log";
    public static OreDictionaryProxy oreProxy;
    
    private ItemHelper() {
    }
    
    public static boolean isPlayerHoldingSomething(final EntityPlayer player) {
        return !player.func_184614_ca().func_190926_b() || !player.func_184592_cb().func_190926_b();
    }
    
    public static ItemStack getMainhandStack(final EntityPlayer player) {
        return player.func_184614_ca();
    }
    
    public static ItemStack getOffhandStack(final EntityPlayer player) {
        return player.func_184592_cb();
    }
    
    public static ItemStack getHeldStack(final EntityPlayer player) {
        ItemStack stack = player.func_184614_ca();
        if (stack.func_190926_b()) {
            stack = player.func_184592_cb();
        }
        return stack;
    }
    
    public static ItemStack cloneStack(final Item item) {
        return cloneStack(item, 1);
    }
    
    public static ItemStack cloneStack(final Block block) {
        return cloneStack(block, 1);
    }
    
    public static ItemStack cloneStack(final Item item, final int stackSize) {
        if (item == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(item, stackSize);
    }
    
    public static ItemStack cloneStack(final Block block, final int stackSize) {
        if (block == null) {
            return ItemStack.field_190927_a;
        }
        return new ItemStack(block, stackSize);
    }
    
    public static ItemStack cloneStack(final ItemStack stack, final int stackSize) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack retStack = stack.func_77946_l();
        retStack.func_190920_e(stackSize);
        return retStack;
    }
    
    public static ItemStack cloneStack(final ItemStack stack) {
        return stack.func_190926_b() ? ItemStack.field_190927_a : stack.func_77946_l();
    }
    
    public static ItemStack copyTag(final ItemStack container, final ItemStack other) {
        if (!other.func_190926_b() && other.func_77942_o()) {
            container.func_77982_d(other.func_77978_p().func_74737_b());
        }
        return container;
    }
    
    public static NBTTagCompound setItemStackTagName(NBTTagCompound tag, final String name) {
        if (Strings.isNullOrEmpty(name)) {
            return null;
        }
        if (tag == null) {
            tag = new NBTTagCompound();
        }
        if (!tag.func_74764_b("display")) {
            tag.func_74782_a("display", (NBTBase)new NBTTagCompound());
        }
        tag.func_74775_l("display").func_74778_a("Name", name);
        return tag;
    }
    
    public static ItemStack readItemStackFromNBT(final NBTTagCompound nbt) {
        final ItemStack stack = new ItemStack(Item.func_150899_d((int)nbt.func_74765_d("id")));
        stack.func_190920_e(nbt.func_74762_e("Count"));
        stack.func_77964_b(Math.max(0, nbt.func_74765_d("Damage")));
        if (nbt.func_150297_b("tag", 10)) {
            stack.func_77982_d(nbt.func_74775_l("tag"));
        }
        return stack;
    }
    
    public static NBTTagCompound writeItemStackToNBT(final ItemStack stack, final NBTTagCompound nbt) {
        nbt.func_74777_a("id", (short)Item.func_150891_b(stack.func_77973_b()));
        nbt.func_74768_a("Count", stack.func_190916_E());
        nbt.func_74777_a("Damage", (short)getItemDamage(stack));
        if (stack.func_77942_o()) {
            nbt.func_74782_a("tag", (NBTBase)stack.func_77978_p());
        }
        return nbt;
    }
    
    public static NBTTagCompound writeItemStackToNBT(final ItemStack stack, final int amount, final NBTTagCompound nbt) {
        nbt.func_74777_a("id", (short)Item.func_150891_b(stack.func_77973_b()));
        nbt.func_74768_a("Count", amount);
        nbt.func_74777_a("Damage", (short)getItemDamage(stack));
        if (stack.func_77942_o()) {
            nbt.func_74782_a("tag", (NBTBase)stack.func_77978_p());
        }
        return nbt;
    }
    
    public static String getNameFromItemStack(final ItemStack stack) {
        if (stack.func_190926_b() || !stack.func_77942_o() || !stack.func_77978_p().func_74764_b("display")) {
            return "";
        }
        return stack.func_77978_p().func_74775_l("display").func_74779_i("Name");
    }
    
    public static ItemStack consumeItem(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final Item item = stack.func_77973_b();
        final boolean largerStack = stack.func_190916_E() > 1;
        if (largerStack) {
            stack.func_190918_g(1);
        }
        if (!item.hasContainerItem(stack)) {
            return largerStack ? stack : ItemStack.field_190927_a;
        }
        ItemStack ret = item.getContainerItem(stack);
        if (ret.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (ret.func_77984_f() && ret.func_77952_i() > ret.func_77958_k()) {
            ret = ItemStack.field_190927_a;
        }
        return ret;
    }
    
    public static ItemStack consumeItem(final ItemStack stack, final EntityPlayer player) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final Item item = stack.func_77973_b();
        final boolean largerStack = stack.func_190916_E() > 1;
        if (largerStack) {
            stack.func_190918_g(1);
        }
        if (item.hasContainerItem(stack)) {
            ItemStack ret = item.getContainerItem(stack);
            if (ret.func_190926_b() || (ret.func_77984_f() && ret.func_77952_i() > ret.func_77958_k())) {
                ret = ItemStack.field_190927_a;
            }
            if (stack.func_190916_E() < 1) {
                return ret;
            }
            if (!ret.func_190926_b() && !player.field_71071_by.func_70441_a(ret)) {
                player.func_146097_a(ret, false, true);
            }
        }
        return largerStack ? stack : ItemStack.field_190927_a;
    }
    
    public static boolean disposePlayerItem(final ItemStack stack, final ItemStack dropStack, final EntityPlayer entityplayer, final boolean allowDrop) {
        return disposePlayerItem(stack, dropStack, entityplayer, allowDrop, true);
    }
    
    public static boolean disposePlayerItem(final ItemStack stack, final ItemStack dropStack, final EntityPlayer entityplayer, final boolean allowDrop, final boolean allowReplace) {
        if (entityplayer == null || entityplayer.field_71075_bZ.field_75098_d) {
            return true;
        }
        if (allowReplace && stack.func_190916_E() <= 1) {
            entityplayer.field_71071_by.func_70299_a(entityplayer.field_71071_by.field_70461_c, ItemStack.field_190927_a);
            entityplayer.field_71071_by.func_70441_a(dropStack);
            return true;
        }
        if (allowDrop) {
            stack.func_190918_g(1);
            if (!dropStack.func_190926_b() && !entityplayer.field_71071_by.func_70441_a(dropStack)) {
                entityplayer.func_146097_a(dropStack, false, true);
            }
            return true;
        }
        return false;
    }
    
    public static int getItemDamage(final ItemStack stack) {
        return Items.field_151045_i.getDamage(stack);
    }
    
    public static IRecipe getCraftingRecipe(final InventoryCrafting inv, final World world) {
        return CraftingManager.func_192413_b(inv, world);
    }
    
    public static ItemStack getCraftingResult(final InventoryCrafting inv, final World world) {
        return CraftingManager.func_82787_a(inv, world);
    }
    
    public static ItemStack getOre(final String oreName) {
        return getOre(oreName, 1);
    }
    
    public static ItemStack getOre(final String oreName, final int amount) {
        return ItemHelper.oreProxy.getOre(oreName, amount);
    }
    
    public static String getOreName(final ItemStack stack) {
        return ItemHelper.oreProxy.getOreName(stack);
    }
    
    public static boolean isOreIDEqual(final ItemStack stack, final int oreID) {
        return ItemHelper.oreProxy.isOreIDEqual(stack, oreID);
    }
    
    public static boolean isOreNameEqual(final ItemStack stack, final String oreName) {
        return ItemHelper.oreProxy.isOreNameEqual(stack, oreName);
    }
    
    public static boolean oreNameExists(final String oreName) {
        return ItemHelper.oreProxy.oreNameExists(oreName);
    }
    
    public static boolean hasOreName(final ItemStack stack) {
        return !getOreName(stack).equals("Unknown");
    }
    
    public static boolean isBlock(final ItemStack stack) {
        return getOreName(stack).startsWith("block");
    }
    
    public static boolean isOre(final ItemStack stack) {
        return getOreName(stack).startsWith("ore");
    }
    
    public static boolean isCluster(final ItemStack stack) {
        return getOreName(stack).startsWith("cluster");
    }
    
    public static boolean isDust(final ItemStack stack) {
        return getOreName(stack).startsWith("dust");
    }
    
    public static boolean isIngot(final ItemStack stack) {
        return getOreName(stack).startsWith("ingot");
    }
    
    public static boolean isPlate(final ItemStack stack) {
        return getOreName(stack).startsWith("plate");
    }
    
    public static boolean isCoin(final ItemStack stack) {
        return getOreName(stack).startsWith("coin");
    }
    
    public static boolean isNugget(final ItemStack stack) {
        return getOreName(stack).startsWith("nugget");
    }
    
    public static boolean isLog(final ItemStack stack) {
        return getOreName(stack).startsWith("log");
    }
    
    public static void registerWithHandlers(final String oreName, final ItemStack stack) {
        OreDictionary.registerOre(oreName, stack);
    }
    
    public static void addEnchantment(final ItemStack stack, final Enchantment enc, final int level) {
        stack.func_77966_a(enc, level);
    }
    
    public static void removeEnchantment(final ItemStack stack, final Enchantment enc) {
        if (stack.func_77978_p() == null) {
            return;
        }
        if (!stack.func_77978_p().func_150297_b("ench", 9)) {
            return;
        }
        final NBTTagList list = stack.func_77978_p().func_150295_c("ench", 10);
        final int encId = Enchantment.func_185258_b(enc);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final int id = tag.func_74762_e("id");
            if (encId == id) {
                list.func_74744_a(i);
                break;
            }
        }
    }
    
    public static ItemStack getHeldMultiModeStack(final EntityPlayer player) {
        ItemStack stack = player.func_184614_ca();
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IMultiModeItem)) {
            stack = player.func_184592_cb();
        }
        return stack;
    }
    
    public static boolean isPlayerHoldingMultiModeItem(final EntityPlayer player) {
        if (!isPlayerHoldingSomething(player)) {
            return false;
        }
        ItemStack heldItem = getMainhandStack(player);
        if (heldItem.func_77973_b() instanceof IMultiModeItem) {
            return true;
        }
        heldItem = getOffhandStack(player);
        return heldItem.func_77973_b() instanceof IMultiModeItem;
    }
    
    public static boolean incrHeldMultiModeItemState(final EntityPlayer player) {
        if (!isPlayerHoldingSomething(player)) {
            return false;
        }
        ItemStack heldItem = getMainhandStack(player);
        Item equipped = heldItem.func_77973_b();
        if (equipped instanceof IMultiModeItem) {
            final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
            return multiModeItem.incrMode(heldItem);
        }
        heldItem = getOffhandStack(player);
        equipped = heldItem.func_77973_b();
        final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
        return multiModeItem.incrMode(heldItem);
    }
    
    public static boolean decrHeldMultiModeItemState(final EntityPlayer player) {
        if (!isPlayerHoldingSomething(player)) {
            return false;
        }
        ItemStack heldItem = getMainhandStack(player);
        Item equipped = heldItem.func_77973_b();
        if (equipped instanceof IMultiModeItem) {
            final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
            return multiModeItem.incrMode(heldItem);
        }
        heldItem = getOffhandStack(player);
        equipped = heldItem.func_77973_b();
        final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
        return multiModeItem.incrMode(heldItem);
    }
    
    public static boolean setHeldMultiModeItemState(final EntityPlayer player, final int mode) {
        if (!isPlayerHoldingSomething(player)) {
            return false;
        }
        ItemStack heldItem = getMainhandStack(player);
        Item equipped = heldItem.func_77973_b();
        if (equipped instanceof IMultiModeItem) {
            final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
            return multiModeItem.setMode(heldItem, mode);
        }
        heldItem = getOffhandStack(player);
        equipped = heldItem.func_77973_b();
        final IMultiModeItem multiModeItem = (IMultiModeItem)equipped;
        return multiModeItem.setMode(heldItem, mode);
    }
    
    public static boolean isPlayerHoldingFluidHandler(final EntityPlayer player) {
        return FluidHelper.isPlayerHoldingFluidHandler(player);
    }
    
    public static boolean isPlayerHoldingEnergyContainerItem(final EntityPlayer player) {
        return EnergyHelper.isPlayerHoldingEnergyContainerItem(player);
    }
    
    public static boolean isPlayerHoldingNothing(final EntityPlayer player) {
        return getHeldStack(player).func_190926_b();
    }
    
    public static Item getItemFromStack(final ItemStack theStack) {
        return theStack.func_190926_b() ? null : theStack.func_77973_b();
    }
    
    public static boolean isPlayerHoldingItem(final Class<?> item, final EntityPlayer player) {
        return item.isInstance(getItemFromStack(getHeldStack(player)));
    }
    
    public static boolean isPlayerHoldingItem(final Item item, final EntityPlayer player) {
        return itemsEqual(item, getItemFromStack(getHeldStack(player)));
    }
    
    public static boolean isPlayerHoldingMainhand(final Item item, final EntityPlayer player) {
        return itemsEqual(item, getItemFromStack(getMainhandStack(player)));
    }
    
    public static boolean isPlayerHoldingOffhand(final Item item, final EntityPlayer player) {
        return itemsEqual(item, getItemFromStack(getOffhandStack(player)));
    }
    
    public static boolean isPlayerHoldingItemStack(final ItemStack stack, final EntityPlayer player) {
        return itemsEqualWithMetadata(stack, getHeldStack(player));
    }
    
    public static boolean itemsDamageEqual(final ItemStack stackA, final ItemStack stackB) {
        return (!stackA.func_77981_g() && stackA.func_77958_k() == 0) || getItemDamage(stackA) == getItemDamage(stackB);
    }
    
    public static boolean itemsEqual(final Item itemA, final Item itemB) {
        return itemA != null && itemB != null && (itemA == itemB || itemA.equals(itemB));
    }
    
    public static boolean itemsEqualWithoutMetadata(final ItemStack stackA, final ItemStack stackB) {
        return stackA != null && stackB != null && itemsEqual(stackA.func_77973_b(), stackB.func_77973_b());
    }
    
    public static boolean itemsEqualWithoutMetadata(final ItemStack stackA, final ItemStack stackB, final boolean checkNBT) {
        return itemsEqualWithoutMetadata(stackA, stackB) && (!checkNBT || doNBTsMatch(stackA.func_77978_p(), stackB.func_77978_p()));
    }
    
    public static boolean itemsEqualWithMetadata(final ItemStack stackA, final ItemStack stackB) {
        return itemsEqualWithoutMetadata(stackA, stackB) && itemsDamageEqual(stackA, stackB);
    }
    
    public static boolean itemsEqualWithMetadata(final ItemStack stackA, final ItemStack stackB, final boolean checkNBT) {
        return itemsEqualWithMetadata(stackA, stackB) && (!checkNBT || doNBTsMatch(stackA.func_77978_p(), stackB.func_77978_p()));
    }
    
    public static boolean itemsIdentical(final ItemStack stackA, final ItemStack stackB) {
        return itemsEqualWithoutMetadata(stackA, stackB) && getItemDamage(stackA) == getItemDamage(stackB) && doNBTsMatch(stackA.func_77978_p(), stackB.func_77978_p());
    }
    
    public static boolean doNBTsMatch(final NBTTagCompound nbtA, final NBTTagCompound nbtB) {
        return (nbtA == null && nbtB == null) || (nbtA != null && nbtB != null && nbtA.equals((Object)nbtB));
    }
    
    public static boolean itemsEqualForCrafting(final ItemStack stackA, final ItemStack stackB) {
        return itemsEqualWithoutMetadata(stackA, stackB) && (!stackA.func_77981_g() || getItemDamage(stackA) == 32767 || getItemDamage(stackB) == 32767 || getItemDamage(stackB) == getItemDamage(stackA));
    }
    
    public static boolean craftingEquivalent(final ItemStack checked, final ItemStack source, final String oreDict, final ItemStack output) {
        return itemsEqualForCrafting(checked, source) || ((output.func_190926_b() || !isBlacklist(output)) && oreDict != null && !oreDict.equals("Unknown") && getOreName(checked).equalsIgnoreCase(oreDict));
    }
    
    public static boolean doOreIDsMatch(final ItemStack stackA, final ItemStack stackB) {
        final int id = ItemHelper.oreProxy.getOreID(stackA);
        return id >= 0 && id == ItemHelper.oreProxy.getOreID(stackB);
    }
    
    public static boolean isBlacklist(final ItemStack output) {
        final Item item = output.func_77973_b();
        return Item.func_150898_a(Blocks.field_150487_bG) == item || Item.func_150898_a(Blocks.field_150481_bH) == item || Item.func_150898_a(Blocks.field_150476_ad) == item || Item.func_150898_a(Blocks.field_150485_bF) == item || Item.func_150898_a(Blocks.field_150344_f) == item || Item.func_150898_a((Block)Blocks.field_150376_bx) == item;
    }
    
    public static String getItemNBTString(final ItemStack theItem, final String nbtKey, final String invalidReturn) {
        return (theItem.func_77978_p() != null && theItem.func_77978_p().func_74764_b(nbtKey)) ? theItem.func_77978_p().func_74779_i(nbtKey) : invalidReturn;
    }
    
    public static void addInventoryInformation(final ItemStack stack, final List<String> list) {
        addInventoryInformation(stack, list, 0, Integer.MAX_VALUE);
    }
    
    public static void addInventoryInformation(final ItemStack stack, final List<String> list, final int minSlot, final int maxSlot) {
        if (stack.func_77978_p() == null) {
            list.add(StringHelper.localize("info.cofh.empty"));
            return;
        }
        if (stack.func_77973_b() instanceof IInventoryContainerItem && stack.func_77978_p().func_74764_b("Accessible")) {
            addAccessibleInventoryInformation(stack, list, minSlot, maxSlot);
            return;
        }
        if (!stack.func_77978_p().func_150297_b("Inventory", 9) || stack.func_77978_p().func_150295_c("Inventory", (int)stack.func_77978_p().func_74732_a()).func_74745_c() <= 0) {
            list.add(StringHelper.localize("info.cofh.empty"));
            return;
        }
        final NBTTagList nbtList = stack.func_77978_p().func_150295_c("Inventory", (int)stack.func_77978_p().func_74732_a());
        final ArrayList<ItemStack> containedItems = new ArrayList<ItemStack>();
        final boolean[] visited = new boolean[nbtList.func_74745_c()];
        for (int i = 0; i < nbtList.func_74745_c(); ++i) {
            final NBTTagCompound tag = nbtList.func_150305_b(i);
            final int slot = tag.func_74762_e("Slot");
            if (!visited[i] && slot >= minSlot) {
                if (slot <= maxSlot) {
                    visited[i] = true;
                    final ItemStack curStack = new ItemStack(tag);
                    if (!curStack.func_190926_b()) {
                        containedItems.add(curStack);
                        for (int j = i; j < nbtList.func_74745_c(); ++j) {
                            final NBTTagCompound tag2 = nbtList.func_150305_b(j);
                            final int slot2 = tag.func_74762_e("Slot");
                            if (!visited[j] && slot2 >= minSlot) {
                                if (slot2 <= maxSlot) {
                                    final ItemStack curStack2 = new ItemStack(tag2);
                                    if (!curStack.func_190926_b()) {
                                        if (itemsIdentical(curStack, curStack2)) {
                                            curStack.func_190917_f(curStack2.func_190916_E());
                                            visited[j] = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (containedItems.size() > 0) {
            list.add(StringHelper.localize("info.cofh.contents") + ":");
        }
        for (final ItemStack item : containedItems) {
            final int maxStackSize = item.func_77976_d();
            if (!StringHelper.displayStackCount || item.func_190916_E() < maxStackSize || maxStackSize == 1) {
                list.add("    §6" + item.func_190916_E() + " " + StringHelper.getItemName(item));
            }
            else if (item.func_190916_E() % maxStackSize != 0) {
                list.add("    §6" + maxStackSize + "x" + item.func_190916_E() / maxStackSize + "+" + item.func_190916_E() % maxStackSize + " " + StringHelper.getItemName(item));
            }
            else {
                list.add("    §6" + maxStackSize + "x" + item.func_190916_E() / maxStackSize + " " + StringHelper.getItemName(item));
            }
        }
    }
    
    public static void addAccessibleInventoryInformation(final ItemStack stack, final List<String> list, final int minSlot, final int maxSlot) {
        final int invSize = ((IInventoryContainerItem)stack.func_77973_b()).getSizeInventory(stack);
        final ArrayList<ItemStack> containedItems = new ArrayList<ItemStack>();
        final boolean[] visited = new boolean[invSize];
        NBTTagCompound tag = stack.func_77978_p();
        if (tag.func_74764_b("Inventory")) {
            tag = tag.func_74775_l("Inventory");
        }
        for (int i = minSlot; i < Math.min(invSize, maxSlot); ++i) {
            if (!visited[i]) {
                if (tag.func_74764_b("Slot" + i)) {
                    final ItemStack curStack = new ItemStack(tag.func_74775_l("Slot" + i));
                    visited[i] = true;
                    if (!curStack.func_190926_b()) {
                        containedItems.add(curStack);
                        for (int j = i; j < Math.min(invSize, maxSlot); ++j) {
                            if (!visited[j]) {
                                if (tag.func_74764_b("Slot" + j)) {
                                    final ItemStack curStack2 = new ItemStack(tag.func_74775_l("Slot" + j));
                                    if (!curStack2.func_190926_b()) {
                                        if (itemsIdentical(curStack, curStack2)) {
                                            curStack.func_190917_f(curStack2.func_190916_E());
                                            visited[j] = true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (containedItems.size() > 0) {
            list.add(StringHelper.localize("info.cofh.contents") + ":");
        }
        else {
            list.add(StringHelper.localize("info.cofh.empty"));
        }
        for (final ItemStack item : containedItems) {
            final int maxStackSize = item.func_77976_d();
            if (!StringHelper.displayStackCount || item.func_190916_E() < maxStackSize || maxStackSize == 1) {
                list.add("    §6" + item.func_190916_E() + " " + StringHelper.getItemName(item));
            }
            else if (item.func_190916_E() % maxStackSize != 0) {
                list.add("    §6" + maxStackSize + "x" + item.func_190916_E() / maxStackSize + "+" + item.func_190916_E() % maxStackSize + " " + StringHelper.getItemName(item));
            }
            else {
                list.add("    §6" + maxStackSize + "x" + item.func_190916_E() / maxStackSize + " " + StringHelper.getItemName(item));
            }
        }
    }
    
    public static boolean areItemStacksEqualIgnoreTags(final ItemStack stackA, final ItemStack stackB, final String... nbtTagsToIgnore) {
        if (stackA.func_190926_b() && stackB.func_190926_b()) {
            return true;
        }
        if (stackA.func_190926_b() && !stackB.func_190926_b()) {
            return false;
        }
        if (!stackA.func_190926_b() && stackB.func_190926_b()) {
            return false;
        }
        if (stackA.func_77973_b() != stackB.func_77973_b()) {
            return false;
        }
        if (stackA.func_77952_i() != stackB.func_77952_i()) {
            return false;
        }
        if (stackA.func_190916_E() != stackB.func_190916_E()) {
            return false;
        }
        if (stackA.func_77978_p() == null && stackB.func_77978_p() == null) {
            return true;
        }
        if (stackA.func_77978_p() == null || stackB.func_77978_p() == null) {
            return false;
        }
        final int numberOfKeys = stackA.func_77978_p().func_150296_c().size();
        if (numberOfKeys != stackB.func_77978_p().func_150296_c().size()) {
            return false;
        }
        final NBTTagCompound tagA = stackA.func_77978_p();
        final NBTTagCompound tagB = stackB.func_77978_p();
        String[] keys = new String[numberOfKeys];
        keys = tagA.func_150296_c().toArray(keys);
        int i = 0;
    Label_0188:
        while (i < numberOfKeys) {
            while (true) {
                for (int j = 0; j < nbtTagsToIgnore.length; ++j) {
                    if (nbtTagsToIgnore[j].equals(keys[i])) {
                        ++i;
                        continue Label_0188;
                    }
                }
                if (!tagA.func_74781_a(keys[i]).equals((Object)tagB.func_74781_a(keys[i]))) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    static {
        ItemHelper.oreProxy = new OreDictionaryProxy();
    }
}
