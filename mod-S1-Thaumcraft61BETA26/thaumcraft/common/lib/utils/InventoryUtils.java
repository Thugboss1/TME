// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.utils;

import net.minecraftforge.common.crafting.IngredientNBT;
import thaumcraft.api.crafting.IngredientNBTTC;
import net.minecraft.item.crafting.Ingredient;
import thaumcraft.common.entities.EntityFollowingItem;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.Tuple;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.EntityEquipmentSlot;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import thaumcraft.api.items.ItemsTC;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import thaumcraft.api.ThaumcraftInvHelper;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class InventoryUtils
{
    public static ItemStack copyMaxedStack(final ItemStack stack) {
        return copyLimitedStack(stack, stack.func_77976_d());
    }
    
    public static ItemStack copyLimitedStack(final ItemStack stack, final int limit) {
        if (stack == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s = stack.func_77946_l();
        if (s.func_190916_E() > limit) {
            s.func_190920_e(limit);
        }
        return s;
    }
    
    public static boolean consumeItemsFromAdjacentInventoryOrPlayer(final World world, final BlockPos pos, final EntityPlayer player, final boolean sim, final ItemStack... items) {
        for (final ItemStack stack : items) {
            boolean b = checkAdjacentChests(world, pos, stack);
            if (!b) {
                b = isPlayerCarryingAmount(player, stack, true);
            }
            if (!b) {
                return false;
            }
        }
        if (!sim) {
            for (final ItemStack stack : items) {
                if (!consumeFromAdjacentChests(world, pos, stack.func_77946_l())) {
                    consumePlayerItem(player, stack, true, true);
                }
            }
        }
        return true;
    }
    
    public static boolean checkAdjacentChests(final World world, final BlockPos pos, final ItemStack itemStack) {
        int c = itemStack.func_190916_E();
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (face != EnumFacing.UP) {
                c -= ThaumcraftInvHelper.countTotalItemsIn(world, pos.func_177972_a(face), face.func_176734_d(), itemStack.func_77946_l(), ThaumcraftInvHelper.InvFilter.BASEORE);
                if (c <= 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean consumeFromAdjacentChests(final World world, final BlockPos pos, final ItemStack itemStack) {
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            if (face != EnumFacing.UP) {
                if (!itemStack.func_190926_b()) {
                    final ItemStack os = removeStackFrom(world, pos.func_177972_a(face), face.func_176734_d(), itemStack, ThaumcraftInvHelper.InvFilter.BASEORE, false);
                    itemStack.func_190920_e(itemStack.func_190916_E() - os.func_190916_E());
                    if (itemStack.func_190926_b()) {
                        break;
                    }
                }
            }
        }
        return itemStack.func_190926_b();
    }
    
    @Deprecated
    public static ItemStack insertStackAt(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack, final boolean simulate) {
        return ThaumcraftInvHelper.insertStackAt(world, pos, side, stack, simulate);
    }
    
    public static void ejectStackAt(final World world, final BlockPos pos, final EnumFacing side, final ItemStack out) {
        ejectStackAt(world, pos, side, out, false);
    }
    
    public static ItemStack ejectStackAt(final World world, BlockPos pos, final EnumFacing side, ItemStack out, final boolean smart) {
        out = ThaumcraftInvHelper.insertStackAt(world, pos.func_177972_a(side), side.func_176734_d(), out, false);
        if (smart && ThaumcraftInvHelper.getItemHandlerAt(world, pos.func_177972_a(side), side.func_176734_d()) != null) {
            return out;
        }
        if (!out.func_190926_b()) {
            if (world.func_175665_u(pos.func_177972_a(side))) {
                pos = pos.func_177972_a(side.func_176734_d());
            }
            final EntityItem entityitem2 = new EntityItem(world, (float)pos.func_177958_n() + 0.5 + 1 * side.func_82601_c(), (double)(pos.func_177956_o() + (float)(1 * side.func_96559_d())), (float)pos.func_177952_p() + 0.5 + 1 * side.func_82599_e(), out);
            entityitem2.field_70159_w = 0.3 * side.func_82601_c();
            entityitem2.field_70181_x = 0.3 * side.func_96559_d();
            entityitem2.field_70179_y = 0.3 * side.func_82599_e();
            world.func_72838_d((Entity)entityitem2);
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack removeStackFrom(final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack, final ThaumcraftInvHelper.InvFilter filter, final boolean simulate) {
        return removeStackFrom(ThaumcraftInvHelper.getItemHandlerAt(world, pos, side), stack, filter, simulate);
    }
    
    public static ItemStack removeStackFrom(final IItemHandler inventory, final ItemStack stack, final ThaumcraftInvHelper.InvFilter filter, final boolean simulate) {
        final int amount = stack.func_190916_E();
        int removed = 0;
        if (inventory != null) {
            for (int a = 0; a < inventory.getSlots(); ++a) {
                if (areItemStacksEqual(stack, inventory.getStackInSlot(a), filter)) {
                    final int s = Math.min(amount - removed, inventory.getStackInSlot(a).func_190916_E());
                    final ItemStack es = inventory.extractItem(a, s, simulate);
                    if (es != null && !es.func_190926_b()) {
                        removed += es.func_190916_E();
                    }
                }
                if (removed >= amount) {
                    break;
                }
            }
        }
        if (removed == 0) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s2 = stack.func_77946_l();
        s2.func_190920_e(removed);
        return s2;
    }
    
    public static int countStackInWorld(final World world, final BlockPos pos, final ItemStack stack, final double range, final ThaumcraftInvHelper.InvFilter filter) {
        int count = 0;
        final List<EntityItem> l = EntityUtils.getEntitiesInRange(world, pos, (Entity)null, (Class<? extends EntityItem>)EntityItem.class, range);
        for (final EntityItem ei : l) {
            if (ei.func_92059_d() != null && ei.func_92059_d().func_190926_b() && areItemStacksEqual(stack, ei.func_92059_d(), filter)) {
                count += ei.func_92059_d().func_190916_E();
            }
        }
        return count;
    }
    
    public static void dropItems(final World world, final BlockPos pos) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof IInventory)) {
            return;
        }
        final IInventory inventory = (IInventory)tileEntity;
        InventoryHelper.func_180175_a(world, pos, inventory);
    }
    
    public static boolean consumePlayerItem(final EntityPlayer player, final ItemStack item, final boolean nocheck, final boolean ore) {
        if (!nocheck && !isPlayerCarryingAmount(player, item, ore)) {
            return false;
        }
        int count = item.func_190916_E();
        for (int var2 = 0; var2 < player.field_71071_by.field_70462_a.size(); ++var2) {
            if (checkEnchantedPlaceholder(item, (ItemStack)player.field_71071_by.field_70462_a.get(var2)) || areItemStacksEqual((ItemStack)player.field_71071_by.field_70462_a.get(var2), item, new ThaumcraftInvHelper.InvFilter(false, !item.func_77942_o(), ore, false).setRelaxedNBT())) {
                if (((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E() > count) {
                    ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190918_g(count);
                    count = 0;
                }
                else {
                    count -= ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E();
                    player.field_71071_by.field_70462_a.set(var2, (Object)ItemStack.field_190927_a);
                }
                if (count <= 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean consumePlayerItem(final EntityPlayer player, final Item item, final int md, final int amt) {
        if (!isPlayerCarryingAmount(player, new ItemStack(item, amt, md), false)) {
            return false;
        }
        int count = amt;
        for (int var2 = 0; var2 < player.field_71071_by.field_70462_a.size(); ++var2) {
            if (((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_77973_b() == item && ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_77952_i() == md) {
                if (((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E() > count) {
                    ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190918_g(count);
                    count = 0;
                }
                else {
                    count -= ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E();
                    player.field_71071_by.field_70462_a.set(var2, (Object)ItemStack.field_190927_a);
                }
                if (count <= 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean consumePlayerItem(final EntityPlayer player, final Item item, final int md) {
        for (int var2 = 0; var2 < player.field_71071_by.field_70462_a.size(); ++var2) {
            if (((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_77973_b() == item && ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_77952_i() == md) {
                ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190918_g(1);
                if (((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E() <= 0) {
                    player.field_71071_by.field_70462_a.set(var2, (Object)ItemStack.field_190927_a);
                }
                return true;
            }
        }
        return false;
    }
    
    public static boolean isPlayerCarryingAmount(final EntityPlayer player, final ItemStack stack, final boolean ore) {
        if (stack == null || stack.func_190926_b()) {
            return false;
        }
        int count = stack.func_190916_E();
        for (int var2 = 0; var2 < player.field_71071_by.field_70462_a.size(); ++var2) {
            if (checkEnchantedPlaceholder(stack, (ItemStack)player.field_71071_by.field_70462_a.get(var2)) || areItemStacksEqual((ItemStack)player.field_71071_by.field_70462_a.get(var2), stack, new ThaumcraftInvHelper.InvFilter(false, !stack.func_77942_o(), ore, false).setRelaxedNBT())) {
                count -= ((ItemStack)player.field_71071_by.field_70462_a.get(var2)).func_190916_E();
                if (count <= 0) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean checkEnchantedPlaceholder(final ItemStack stack, final ItemStack stack2) {
        if (stack.func_77973_b() != ItemsTC.enchantedPlaceholder) {
            return false;
        }
        final Map<Enchantment, Integer> en = EnchantmentHelper.func_82781_a(stack);
        boolean b = !en.isEmpty();
    Label_0181:
        for (final Enchantment e : en.keySet()) {
            final Map<Enchantment, Integer> en2 = EnchantmentHelper.func_82781_a(stack2);
            if (en2.isEmpty()) {
                return false;
            }
            b = false;
            for (final Enchantment e2 : en2.keySet()) {
                if (!e2.equals(e)) {
                    continue;
                }
                b = true;
                if (en2.get(e2) < en.get(e)) {
                    b = false;
                    break Label_0181;
                }
            }
        }
        return b;
    }
    
    public static EntityEquipmentSlot isHoldingItem(final EntityPlayer player, final Item item) {
        if (player == null || item == null) {
            return null;
        }
        if (player.func_184614_ca() != null && player.func_184614_ca().func_77973_b() == item) {
            return EntityEquipmentSlot.MAINHAND;
        }
        if (player.func_184592_cb() != null && player.func_184592_cb().func_77973_b() == item) {
            return EntityEquipmentSlot.OFFHAND;
        }
        return null;
    }
    
    public static EntityEquipmentSlot isHoldingItem(final EntityPlayer player, final Class item) {
        if (player == null || item == null) {
            return null;
        }
        if (player.func_184614_ca() != null && item.isAssignableFrom(player.func_184614_ca().func_77973_b().getClass())) {
            return EntityEquipmentSlot.MAINHAND;
        }
        if (player.func_184592_cb() != null && item.isAssignableFrom(player.func_184592_cb().func_77973_b().getClass())) {
            return EntityEquipmentSlot.OFFHAND;
        }
        return null;
    }
    
    public static int getPlayerSlotFor(final EntityPlayer player, final ItemStack stack) {
        for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
            if (!((ItemStack)player.field_71071_by.field_70462_a.get(i)).func_190926_b() && stackEqualExact(stack, (ItemStack)player.field_71071_by.field_70462_a.get(i))) {
                return i;
            }
        }
        return -1;
    }
    
    public static boolean stackEqualExact(final ItemStack stack1, final ItemStack stack2) {
        return stack1.func_77973_b() == stack2.func_77973_b() && (!stack1.func_77981_g() || stack1.func_77960_j() == stack2.func_77960_j()) && ItemStack.func_77970_a(stack1, stack2);
    }
    
    public static boolean areItemStacksEqualStrict(final ItemStack stack0, final ItemStack stack1) {
        return areItemStacksEqual(stack0, stack1, ThaumcraftInvHelper.InvFilter.STRICT);
    }
    
    public static ItemStack findFirstMatchFromFilter(final NonNullList<ItemStack> filterStacks, final boolean blacklist, final IItemHandler inv, final EnumFacing face, final ThaumcraftInvHelper.InvFilter filter) {
        return findFirstMatchFromFilter(filterStacks, blacklist, inv, face, filter, false);
    }
    
    public static ItemStack findFirstMatchFromFilter(final NonNullList<ItemStack> filterStacks, final boolean blacklist, final IItemHandler inv, final EnumFacing face, final ThaumcraftInvHelper.InvFilter filter, final boolean leaveOne) {
    Label_0181:
        for (int a = 0; a < inv.getSlots(); ++a) {
            final ItemStack is = inv.getStackInSlot(a);
            if (is != null && !is.func_190926_b()) {
                if (is.func_190916_E() > 0) {
                    if (!leaveOne || ThaumcraftInvHelper.countTotalItemsIn(inv, is, filter) >= 2) {
                        boolean allow = false;
                        boolean allEmpty = true;
                        for (final ItemStack fs : filterStacks) {
                            if (fs != null) {
                                if (fs.func_190926_b()) {
                                    continue;
                                }
                                allEmpty = false;
                                final boolean r = areItemStacksEqual(fs.func_77946_l(), is.func_77946_l(), filter);
                                if (blacklist) {
                                    if (r) {
                                        continue Label_0181;
                                    }
                                    allow = true;
                                }
                                else {
                                    if (r) {
                                        return is;
                                    }
                                    continue;
                                }
                            }
                        }
                        if (blacklist && (allow || allEmpty)) {
                            return is;
                        }
                    }
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean matchesFilters(final NonNullList<ItemStack> nonNullList, final boolean blacklist, final ItemStack is, final ThaumcraftInvHelper.InvFilter filter) {
        if (is == null || is.func_190926_b() || is.func_190916_E() <= 0) {
            return false;
        }
        boolean allow = false;
        boolean allEmpty = true;
        for (final ItemStack fs : nonNullList) {
            if (fs != null) {
                if (fs.func_190926_b()) {
                    continue;
                }
                allEmpty = false;
                final boolean r = areItemStacksEqual(fs.func_77946_l(), is.func_77946_l(), filter);
                if (blacklist) {
                    if (r) {
                        return false;
                    }
                    allow = true;
                }
                else {
                    if (r) {
                        return true;
                    }
                    continue;
                }
            }
        }
        return blacklist && (allow || allEmpty);
    }
    
    public static ItemStack findFirstMatchFromFilter(final NonNullList<ItemStack> filterStacks, final NonNullList<Integer> filterStacksSizes, final boolean blacklist, final NonNullList<ItemStack> itemStacks, final ThaumcraftInvHelper.InvFilter filter) {
        return (ItemStack)findFirstMatchFromFilterTuple(filterStacks, filterStacksSizes, blacklist, itemStacks, filter).func_76341_a();
    }
    
    public static Tuple<ItemStack, Integer> findFirstMatchFromFilterTuple(final NonNullList<ItemStack> filterStacks, final NonNullList<Integer> filterStacksSizes, final boolean blacklist, final NonNullList<ItemStack> stacks, final ThaumcraftInvHelper.InvFilter filter) {
    Label_0006:
        for (final ItemStack is : stacks) {
            if (is != null && !is.func_190926_b()) {
                if (is.func_190916_E() <= 0) {
                    continue;
                }
                boolean allow = false;
                boolean allEmpty = true;
                for (int idx = 0; idx < filterStacks.size(); ++idx) {
                    final ItemStack fs = (ItemStack)filterStacks.get(idx);
                    if (fs != null) {
                        if (!fs.func_190926_b()) {
                            allEmpty = false;
                            final boolean r = areItemStacksEqual(fs.func_77946_l(), is.func_77946_l(), filter);
                            if (blacklist) {
                                if (r) {
                                    continue Label_0006;
                                }
                                allow = true;
                            }
                            else if (r) {
                                return (Tuple<ItemStack, Integer>)new Tuple((Object)is, filterStacksSizes.get(idx));
                            }
                        }
                    }
                }
                if (blacklist && (allow || allEmpty)) {
                    return (Tuple<ItemStack, Integer>)new Tuple((Object)is, (Object)0);
                }
                continue;
            }
        }
        return (Tuple<ItemStack, Integer>)new Tuple((Object)ItemStack.field_190927_a, (Object)0);
    }
    
    public static boolean areItemStacksEqual(final ItemStack stack0, final ItemStack stack1, final ThaumcraftInvHelper.InvFilter filter) {
        if (stack0 == null && stack1 != null) {
            return false;
        }
        if (stack0 != null && stack1 == null) {
            return false;
        }
        if (stack0 == null && stack1 == null) {
            return true;
        }
        if (stack0.func_190926_b() && !stack1.func_190926_b()) {
            return false;
        }
        if (!stack0.func_190926_b() && stack1.func_190926_b()) {
            return false;
        }
        if (stack0.func_190926_b() && stack1.func_190926_b()) {
            return true;
        }
        if (filter.useMod) {
            String m1 = "A";
            String m2 = "B";
            final String a = stack0.func_77973_b().getRegistryName().func_110624_b();
            if (a != null) {
                m1 = a;
            }
            final String b = stack1.func_77973_b().getRegistryName().func_110624_b();
            if (b != null) {
                m2 = b;
            }
            return m1.equals(m2);
        }
        if (filter.useOre && !stack0.func_190926_b()) {
            final int[] oreIDs;
            final int[] od = oreIDs = OreDictionary.getOreIDs(stack0);
            for (final int i : oreIDs) {
                if (ThaumcraftInvHelper.containsMatch(false, new ItemStack[] { stack1 }, (List<ItemStack>)OreDictionary.getOres(OreDictionary.getOreName(i), false))) {
                    return true;
                }
            }
        }
        boolean t1 = true;
        if (!filter.igNBT) {
            t1 = (filter.relaxedNBT ? ThaumcraftInvHelper.areItemStackTagsEqualRelaxed(stack0, stack1) : ItemStack.func_77970_a(stack0, stack1));
        }
        if (stack0.func_77952_i() == 32767 || stack1.func_77952_i() == 32767) {
            filter.igDmg = true;
        }
        final boolean t2 = !filter.igDmg && stack0.func_77952_i() != stack1.func_77952_i();
        return stack0.func_77973_b() == stack1.func_77973_b() && !t2 && t1;
    }
    
    public static void dropHarvestsAtPos(final World worldIn, final BlockPos pos, final List<ItemStack> list) {
        dropHarvestsAtPos(worldIn, pos, list, false, 0, null);
    }
    
    public static void dropHarvestsAtPos(final World worldIn, final BlockPos pos, final List<ItemStack> list, final boolean followItem, final int color, final Entity target) {
        for (final ItemStack item : list) {
            if (!worldIn.field_72995_K && worldIn.func_82736_K().func_82766_b("doTileDrops") && !worldIn.restoringBlockSnapshots) {
                final float f = 0.5f;
                final double d0 = worldIn.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                final double d2 = worldIn.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                final double d3 = worldIn.field_73012_v.nextFloat() * f + (1.0f - f) * 0.5;
                EntityItem entityitem = null;
                if (followItem) {
                    entityitem = new EntityFollowingItem(worldIn, pos.func_177958_n() + d0, pos.func_177956_o() + d2, pos.func_177952_p() + d3, item, target, color);
                }
                else {
                    entityitem = new EntityItem(worldIn, pos.func_177958_n() + d0, pos.func_177956_o() + d2, pos.func_177952_p() + d3, item);
                }
                entityitem.func_174869_p();
                worldIn.func_72838_d((Entity)entityitem);
            }
        }
    }
    
    public static void dropItemAtPos(final World world, final ItemStack item, final BlockPos pos) {
        if (!world.field_72995_K && item != null && !item.func_190926_b() && item.func_190916_E() > 0) {
            final EntityItem entityItem = new EntityItem(world, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, item.func_77946_l());
            world.func_72838_d((Entity)entityItem);
        }
    }
    
    public static void dropItemAtEntity(final World world, final ItemStack item, final Entity entity) {
        if (!world.field_72995_K && item != null && !item.func_190926_b() && item.func_190916_E() > 0) {
            final EntityItem entityItem = new EntityItem(world, entity.field_70165_t, entity.field_70163_u + entity.func_70047_e() / 2.0f, entity.field_70161_v, item.func_77946_l());
            world.func_72838_d((Entity)entityItem);
        }
    }
    
    public static void dropItemsAtEntity(final World world, final BlockPos pos, final Entity entity) {
        final TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof IInventory) || world.field_72995_K) {
            return;
        }
        final IInventory inventory = (IInventory)tileEntity;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack item = inventory.func_70301_a(i);
            if (!item.func_190926_b() && item.func_190916_E() > 0) {
                final EntityItem entityItem = new EntityItem(world, entity.field_70165_t, entity.field_70163_u + entity.func_70047_e() / 2.0f, entity.field_70161_v, item.func_77946_l());
                world.func_72838_d((Entity)entityItem);
                inventory.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    public static ItemStack cycleItemStack(final Object input) {
        return cycleItemStack(input, 0);
    }
    
    public static ItemStack cycleItemStack(Object input, int counter) {
        ItemStack it = ItemStack.field_190927_a;
        if (input instanceof Ingredient) {
            final boolean b = !((Ingredient)input).isSimple() && !(input instanceof IngredientNBTTC) && !(input instanceof IngredientNBT);
            input = ((Ingredient)input).func_193365_a();
            if (b) {
                final ItemStack[] q = (ItemStack[])input;
                final ItemStack[] r = new ItemStack[q.length];
                for (int a = 0; a < q.length; ++a) {
                    (r[a] = q[a].func_77946_l()).func_77964_b(32767);
                }
                input = r;
            }
        }
        if (input instanceof ItemStack[]) {
            final ItemStack[] q2 = (ItemStack[])input;
            if (q2 != null && q2.length > 0) {
                final int idx = (int)((counter + System.currentTimeMillis() / 1000L) % q2.length);
                it = cycleItemStack(q2[idx], counter++);
            }
        }
        else if (input instanceof ItemStack) {
            it = (ItemStack)input;
            if (it != null && !it.func_190926_b() && it.func_77973_b() != null && it.func_77984_f() && it.func_77952_i() == 32767) {
                final int q3 = 5000 / it.func_77958_k();
                final int md = (int)((counter + System.currentTimeMillis() / q3) % it.func_77958_k());
                final ItemStack it2 = new ItemStack(it.func_77973_b(), 1, md);
                it2.func_77982_d(it.func_77978_p());
                it = it2;
            }
        }
        else if (input instanceof List) {
            final List<ItemStack> q4 = (List<ItemStack>)input;
            if (q4 != null && q4.size() > 0) {
                final int idx = (int)((counter + System.currentTimeMillis() / 1000L) % q4.size());
                it = cycleItemStack(q4.get(idx), counter++);
            }
        }
        else if (input instanceof String) {
            final List<ItemStack> q4 = (List<ItemStack>)OreDictionary.getOres((String)input, false);
            if (q4 != null && q4.size() > 0) {
                final int idx = (int)((counter + System.currentTimeMillis() / 1000L) % q4.size());
                it = cycleItemStack(q4.get(idx), counter++);
            }
        }
        return it;
    }
}
