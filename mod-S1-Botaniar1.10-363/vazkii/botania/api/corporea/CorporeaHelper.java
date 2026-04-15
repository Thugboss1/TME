// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.MathHelper;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import java.util.Collection;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.BotaniaAPI;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.WeakHashMap;
import java.util.List;

public final class CorporeaHelper
{
    private static final List<InvWithLocation> empty;
    private static final WeakHashMap<List<ICorporeaSpark>, List<InvWithLocation>> cachedNetworks;
    private static final List<ICorporeaAutoCompleteController> autoCompleteControllers;
    private static final Pattern patternControlCode;
    public static final String[] WILDCARD_STRINGS;
    public static int lastRequestMatches;
    public static int lastRequestExtractions;
    
    public static List<InvWithLocation> getInventoriesOnNetwork(final ICorporeaSpark spark) {
        final ICorporeaSpark master = spark.getMaster();
        if (master == null) {
            return CorporeaHelper.empty;
        }
        final List<ICorporeaSpark> network = master.getConnections();
        if (CorporeaHelper.cachedNetworks.containsKey(network)) {
            final List<InvWithLocation> cache = CorporeaHelper.cachedNetworks.get(network);
            if (cache != null) {
                return cache;
            }
        }
        final List<InvWithLocation> inventories = new ArrayList<InvWithLocation>();
        if (network != null) {
            for (final ICorporeaSpark otherSpark : network) {
                if (otherSpark != null) {
                    final InvWithLocation inv = otherSpark.getSparkInventory();
                    if (inv == null) {
                        continue;
                    }
                    inventories.add(inv);
                }
            }
        }
        CorporeaHelper.cachedNetworks.put(network, inventories);
        return inventories;
    }
    
    public static int getCountInNetwork(final ItemStack stack, final ICorporeaSpark spark, final boolean checkNBT) {
        final List<InvWithLocation> inventories = getInventoriesOnNetwork(spark);
        return getCountInNetwork(stack, inventories, checkNBT);
    }
    
    public static int getCountInNetwork(final ItemStack stack, final List<InvWithLocation> inventories, final boolean checkNBT) {
        final Map<InvWithLocation, Integer> map = getInventoriesWithItemInNetwork(stack, inventories, checkNBT);
        return getCountInNetwork(stack, map, checkNBT);
    }
    
    public static int getCountInNetwork(final ItemStack stack, final Map<InvWithLocation, Integer> inventories, final boolean checkNBT) {
        int count = 0;
        for (final InvWithLocation inv : inventories.keySet()) {
            count += inventories.get(inv);
        }
        return count;
    }
    
    public static Map<InvWithLocation, Integer> getInventoriesWithItemInNetwork(final ItemStack stack, final ICorporeaSpark spark, final boolean checkNBT) {
        final List<InvWithLocation> inventories = getInventoriesOnNetwork(spark);
        return getInventoriesWithItemInNetwork(stack, inventories, checkNBT);
    }
    
    public static Map<InvWithLocation, Integer> getInventoriesWithItemInNetwork(final ItemStack stack, final List<InvWithLocation> inventories, final boolean checkNBT) {
        final Map<InvWithLocation, Integer> countMap = new HashMap<InvWithLocation, Integer>();
        final List<IWrappedInventory> wrappedInventories = BotaniaAPI.internalHandler.wrapInventory(inventories);
        for (final IWrappedInventory inv : wrappedInventories) {
            final CorporeaRequest request = new CorporeaRequest(stack, checkNBT, -1);
            inv.countItems(request);
            if (request.foundItems > 0) {
                countMap.put(inv.getWrappedObject(), request.foundItems);
            }
        }
        return countMap;
    }
    
    public static List<ItemStack> requestItem(final ItemStack stack, final ICorporeaSpark spark, final boolean checkNBT, final boolean doit) {
        return requestItem(stack, stack.func_190916_E(), spark, checkNBT, doit);
    }
    
    public static List<ItemStack> requestItem(final String name, final int count, final ICorporeaSpark spark, final boolean doit) {
        return requestItem(name, count, spark, false, doit);
    }
    
    public static List<ItemStack> requestItem(final Object matcher, final int itemCount, final ICorporeaSpark spark, final boolean checkNBT, final boolean doit) {
        final List<ItemStack> stacks = new ArrayList<ItemStack>();
        final CorporeaRequestEvent event = new CorporeaRequestEvent(matcher, itemCount, spark, checkNBT, doit);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return stacks;
        }
        final List<InvWithLocation> inventories = getInventoriesOnNetwork(spark);
        final List<IWrappedInventory> inventoriesW = BotaniaAPI.internalHandler.wrapInventory(inventories);
        final Map<ICorporeaInterceptor, ICorporeaSpark> interceptors = new HashMap<ICorporeaInterceptor, ICorporeaSpark>();
        final CorporeaRequest request = new CorporeaRequest(matcher, checkNBT, itemCount);
        for (final IWrappedInventory inv : inventoriesW) {
            final ICorporeaSpark invSpark = inv.getSpark();
            final InvWithLocation originalInventory = inv.getWrappedObject();
            if (originalInventory.world.func_175625_s(originalInventory.pos) instanceof ICorporeaInterceptor) {
                final ICorporeaInterceptor interceptor = (ICorporeaInterceptor)originalInventory.world.func_175625_s(originalInventory.pos);
                interceptor.interceptRequest(matcher, itemCount, invSpark, spark, stacks, inventories, doit);
                interceptors.put(interceptor, invSpark);
            }
            if (doit) {
                stacks.addAll(inv.extractItems(request));
            }
            else {
                stacks.addAll(inv.countItems(request));
            }
        }
        for (final ICorporeaInterceptor interceptor2 : interceptors.keySet()) {
            interceptor2.interceptRequestLast(matcher, itemCount, interceptors.get(interceptor2), spark, stacks, inventories, doit);
        }
        CorporeaHelper.lastRequestMatches = request.foundItems;
        CorporeaHelper.lastRequestExtractions = request.extractedItems;
        return stacks;
    }
    
    public static ICorporeaSpark getSparkForInventory(final InvWithLocation inv) {
        final TileEntity tile = inv.world.func_175625_s(inv.pos);
        return getSparkForBlock(tile.func_145831_w(), tile.func_174877_v());
    }
    
    public static ICorporeaSpark getSparkForBlock(final World world, final BlockPos pos) {
        final List<Entity> sparks = world.func_175647_a((Class)Entity.class, new AxisAlignedBB(pos.func_177984_a(), pos.func_177982_a(1, 2, 1)), Predicates.instanceOf((Class)ICorporeaSpark.class));
        return sparks.isEmpty() ? null : ((ICorporeaSpark)sparks.get(0));
    }
    
    public static boolean doesBlockHaveSpark(final World world, final BlockPos pos) {
        return getSparkForBlock(world, pos) != null;
    }
    
    public static boolean stacksMatch(final ItemStack stack1, final ItemStack stack2, final boolean checkNBT) {
        return !stack1.func_190926_b() && !stack2.func_190926_b() && stack1.func_77969_a(stack2) && (!checkNBT || ItemStack.func_77970_a(stack1, stack2));
    }
    
    public static boolean stacksMatch(final ItemStack stack, String s) {
        if (stack.func_190926_b()) {
            return false;
        }
        boolean contains = false;
        for (final String wc : CorporeaHelper.WILDCARD_STRINGS) {
            if (s.endsWith(wc)) {
                contains = true;
                s = s.substring(0, s.length() - wc.length());
            }
            else if (s.startsWith(wc)) {
                contains = true;
                s = s.substring(wc.length());
            }
            if (contains) {
                break;
            }
        }
        final String name = stripControlCodes(stack.func_82833_r().toLowerCase().trim());
        return equalOrContain(name, s, contains) || equalOrContain(name + "s", s, contains) || equalOrContain(name + "es", s, contains) || (name.endsWith("y") && equalOrContain(name.substring(0, name.length() - 1) + "ies", s, contains));
    }
    
    public static void clearCache() {
        CorporeaHelper.cachedNetworks.clear();
    }
    
    public static boolean equalOrContain(final String s1, final String s2, final boolean contain) {
        return contain ? s1.contains(s2) : s1.equals(s2);
    }
    
    public static void registerAutoCompleteController(final ICorporeaAutoCompleteController controller) {
        CorporeaHelper.autoCompleteControllers.add(controller);
    }
    
    public static boolean shouldAutoComplete() {
        for (final ICorporeaAutoCompleteController controller : CorporeaHelper.autoCompleteControllers) {
            if (controller.shouldAutoComplete()) {
                return true;
            }
        }
        return false;
    }
    
    public static String stripControlCodes(final String str) {
        return CorporeaHelper.patternControlCode.matcher(str).replaceAll("");
    }
    
    public static int signalStrengthForRequestSize(final int requestSize) {
        if (requestSize <= 0) {
            return 0;
        }
        if (requestSize >= 16384) {
            return 15;
        }
        return Math.min(15, MathHelper.func_151239_c(requestSize) + 1);
    }
    
    static {
        empty = (List)ImmutableList.of();
        cachedNetworks = new WeakHashMap<List<ICorporeaSpark>, List<InvWithLocation>>();
        autoCompleteControllers = new ArrayList<ICorporeaAutoCompleteController>();
        patternControlCode = Pattern.compile("(?i)\\u00A7[0-9A-FK-OR]");
        WILDCARD_STRINGS = new String[] { "...", "~", "+", "?", "*" };
        CorporeaHelper.lastRequestMatches = 0;
        CorporeaHelper.lastRequestExtractions = 0;
    }
}
