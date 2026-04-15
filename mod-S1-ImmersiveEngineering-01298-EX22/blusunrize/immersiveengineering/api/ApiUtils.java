// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api;

import org.lwjgl.util.vector.Vector3f;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import blusunrize.immersiveengineering.common.util.chickenbones.Matrix4;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import com.google.common.util.concurrent.ListenableFutureTask;
import com.google.common.util.concurrent.AtomicDouble;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import blusunrize.immersiveengineering.common.EventHandler;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import blusunrize.immersiveengineering.common.util.network.MessageObstructedConnection;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.IESaveData;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.energy.wires.IWireCoil;
import net.minecraft.nbt.NBTTagInt;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3i;
import org.apache.commons.lang3.tuple.ImmutableTriple;
import java.util.Map;
import java.util.HashSet;
import java.util.HashMap;
import java.util.function.Consumer;
import org.apache.commons.lang3.tuple.Triple;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3d;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import blusunrize.immersiveengineering.api.energy.wires.IImmersiveConnectable;
import net.minecraft.world.World;
import blusunrize.immersiveengineering.api.energy.wires.IICProxy;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.crafting.Ingredient;
import java.util.ArrayList;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import java.util.Collection;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class ApiUtils
{
    public static boolean compareToOreName(final ItemStack stack, final String oreName) {
        if (!isExistingOreName(oreName)) {
            return false;
        }
        final List<ItemStack> s = (List<ItemStack>)OreDictionary.getOres(oreName);
        for (final ItemStack st : s) {
            if (OreDictionary.itemMatches(st, stack, false)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean stackMatchesObject(final ItemStack stack, final Object o) {
        return stackMatchesObject(stack, o, false);
    }
    
    public static boolean stackMatchesObject(final ItemStack stack, final Object o, final boolean checkNBT) {
        if (o instanceof ItemStack) {
            return OreDictionary.itemMatches((ItemStack)o, stack, false) && (!checkNBT || ((ItemStack)o).func_77952_i() == 32767 || Utils.compareItemNBT((ItemStack)o, stack));
        }
        if (o instanceof Collection) {
            for (final Object io : (Collection)o) {
                if (io instanceof ItemStack && OreDictionary.itemMatches((ItemStack)io, stack, false) && (!checkNBT || ((ItemStack)io).func_77952_i() == 32767 || Utils.compareItemNBT((ItemStack)io, stack))) {
                    return true;
                }
            }
        }
        else {
            if (o instanceof IngredientStack) {
                return ((IngredientStack)o).matchesItemStack(stack);
            }
            if (o instanceof ItemStack[]) {
                for (final ItemStack io2 : (ItemStack[])o) {
                    if (OreDictionary.itemMatches(io2, stack, false) && (!checkNBT || io2.func_77952_i() == 32767 || Utils.compareItemNBT(io2, stack))) {
                        return true;
                    }
                }
            }
            else {
                if (o instanceof FluidStack) {
                    final FluidStack fs = FluidUtil.getFluidContained(stack);
                    return fs != null && fs.containsFluid((FluidStack)o);
                }
                if (o instanceof String) {
                    return compareToOreName(stack, (String)o);
                }
            }
        }
        return false;
    }
    
    public static ItemStack copyStackWithAmount(final ItemStack stack, final int amount) {
        if (stack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack s2 = stack.func_77946_l();
        s2.func_190920_e(amount);
        return s2;
    }
    
    public static boolean stacksMatchIngredientList(final List<IngredientStack> list, final NonNullList<ItemStack> stacks) {
        final ArrayList<ItemStack> queryList = new ArrayList<ItemStack>(stacks.size());
        for (final ItemStack s : stacks) {
            if (!s.func_190926_b()) {
                queryList.add(s.func_77946_l());
            }
        }
        for (final IngredientStack ingr : list) {
            if (ingr != null) {
                int amount = ingr.inputSize;
                final Iterator<ItemStack> it = queryList.iterator();
                while (it.hasNext()) {
                    final ItemStack query = it.next();
                    if (!query.func_190926_b()) {
                        if (ingr.matchesItemStackIgnoringSize(query)) {
                            if (query.func_190916_E() > amount) {
                                query.func_190918_g(amount);
                                amount = 0;
                            }
                            else {
                                amount -= query.func_190916_E();
                                query.func_190920_e(0);
                            }
                        }
                        if (query.func_190916_E() <= 0) {
                            it.remove();
                        }
                        if (amount <= 0) {
                            break;
                        }
                        continue;
                    }
                }
                if (amount > 0) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    public static Ingredient createIngredientFromList(final List<ItemStack> list) {
        return Ingredient.func_193369_a((ItemStack[])list.toArray(new ItemStack[list.size()]));
    }
    
    @Deprecated
    public static ComparableItemStack createComparableItemStack(final ItemStack stack) {
        return createComparableItemStack(stack, true);
    }
    
    public static ComparableItemStack createComparableItemStack(final ItemStack stack, final boolean copy) {
        return createComparableItemStack(stack, copy, stack.func_77942_o() && !stack.func_77978_p().func_82582_d());
    }
    
    public static ComparableItemStack createComparableItemStack(final ItemStack stack, final boolean copy, final boolean useNbt) {
        final ComparableItemStack comp = new ComparableItemStack(stack, true, copy);
        comp.setUseNBT(useNbt);
        return comp;
    }
    
    public static boolean isExistingOreName(final String name) {
        return OreDictionary.doesOreNameExist(name) && !OreDictionary.getOres(name).isEmpty();
    }
    
    public static boolean isMetalComponent(final ItemStack stack, final String componentType) {
        return getMetalComponentType(stack, componentType) != null;
    }
    
    public static String getMetalComponentType(final ItemStack stack, final String... componentTypes) {
        final int[] ids = OreDictionary.getOreIDs(stack);
        final String[] oreNames = OreDictionary.getOreNames();
        for (final int id : ids) {
            final String oreName = oreNames[id];
            for (final String componentType : componentTypes) {
                if (oreName.startsWith(componentType)) {
                    return componentType;
                }
            }
        }
        return null;
    }
    
    public static String[] getMetalComponentTypeAndMetal(final ItemStack stack, final String... componentTypes) {
        final int[] ids = OreDictionary.getOreIDs(stack);
        final String[] oreNames = OreDictionary.getOreNames();
        for (final int id : ids) {
            final String oreName = oreNames[id];
            for (final String componentType : componentTypes) {
                if (oreName.startsWith(componentType)) {
                    return new String[] { componentType, oreName.substring(componentType.length()) };
                }
            }
        }
        return null;
    }
    
    public static boolean isIngot(final ItemStack stack) {
        return isMetalComponent(stack, "ingot");
    }
    
    public static boolean isPlate(final ItemStack stack) {
        return isMetalComponent(stack, "plate");
    }
    
    public static int getComponentIngotWorth(final ItemStack stack) {
        final String[] keys = IEApi.prefixToIngotMap.keySet().toArray(new String[IEApi.prefixToIngotMap.size()]);
        final String key = getMetalComponentType(stack, keys);
        if (key != null) {
            final Integer[] relation = IEApi.prefixToIngotMap.get(key);
            if (relation != null && relation.length > 1) {
                final double val = relation[0] / (double)relation[1];
                return (int)val;
            }
        }
        return 0;
    }
    
    public static ItemStack breakStackIntoIngots(final ItemStack stack) {
        final String[] keys = IEApi.prefixToIngotMap.keySet().toArray(new String[IEApi.prefixToIngotMap.size()]);
        final String[] type = getMetalComponentTypeAndMetal(stack, keys);
        if (type != null) {
            final Integer[] relation = IEApi.prefixToIngotMap.get(type[0]);
            if (relation != null && relation.length > 1) {
                final double val = relation[0] / (double)relation[1];
                return copyStackWithAmount(IEApi.getPreferredOreStack("ingot" + type[1]), (int)val);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static Object[] breakStackIntoPreciseIngots(final ItemStack stack) {
        final String[] keys = IEApi.prefixToIngotMap.keySet().toArray(new String[IEApi.prefixToIngotMap.size()]);
        final String[] type = getMetalComponentTypeAndMetal(stack, keys);
        if (type != null) {
            final Integer[] relation = IEApi.prefixToIngotMap.get(type[0]);
            if (relation != null && relation.length > 1) {
                final double val = relation[0] / (double)relation[1];
                return new Object[] { IEApi.getPreferredOreStack("ingot" + type[1]), val };
            }
        }
        return null;
    }
    
    public static boolean canInsertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side) {
        if (!stack.func_190926_b() && inventory != null && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            final ItemStack temp = ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), true);
            return temp.func_190926_b() || temp.func_190916_E() < stack.func_190916_E();
        }
        return false;
    }
    
    public static ItemStack insertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side) {
        if (!stack.func_190926_b() && inventory != null && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            final ItemStack temp = ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), true);
            if (temp.func_190926_b() || temp.func_190916_E() < stack.func_190916_E()) {
                return ItemHandlerHelper.insertItem(handler, stack, false);
            }
        }
        return stack;
    }
    
    public static ItemStack insertStackIntoInventory(final TileEntity inventory, final ItemStack stack, final EnumFacing side, final boolean simulate) {
        if (inventory != null && !stack.func_190926_b() && inventory.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side)) {
            final IItemHandler handler = (IItemHandler)inventory.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, side);
            return ItemHandlerHelper.insertItem(handler, stack.func_77946_l(), simulate);
        }
        return stack;
    }
    
    public static BlockPos toBlockPos(final Object object) {
        if (object instanceof BlockPos) {
            return (BlockPos)object;
        }
        if (object instanceof TileEntity) {
            return ((TileEntity)object).func_174877_v();
        }
        if (object instanceof IICProxy) {
            return ((IICProxy)object).getPos();
        }
        return null;
    }
    
    public static IImmersiveConnectable toIIC(final Object object, final World world) {
        return toIIC(object, world, true);
    }
    
    public static IImmersiveConnectable toIIC(final Object object, final World world, final boolean allowProxies) {
        if (object instanceof IImmersiveConnectable) {
            return (IImmersiveConnectable)object;
        }
        if (object instanceof BlockPos) {
            if (world != null && world.func_175667_e((BlockPos)object)) {
                final TileEntity te = world.func_175625_s((BlockPos)object);
                if (te instanceof IImmersiveConnectable) {
                    return (IImmersiveConnectable)te;
                }
            }
            if (allowProxies) {
                final DimensionBlockPos pos = new DimensionBlockPos((BlockPos)object, world);
                if (ImmersiveNetHandler.INSTANCE.proxies.containsKey(pos)) {
                    return ImmersiveNetHandler.INSTANCE.proxies.get(pos);
                }
            }
        }
        return null;
    }
    
    public static Vec3d getVecForIICAt(final World world, final BlockPos pos, final ImmersiveNetHandler.Connection conn) {
        Vec3d offset = Vec3d.field_186680_a;
        final IImmersiveConnectable iicPos = toIIC(pos, world, false);
        if (iicPos != null) {
            offset = iicPos.getConnectionOffset(conn);
        }
        if (pos.equals((Object)conn.end)) {
            offset = offset.func_72441_c((double)(conn.end.func_177958_n() - conn.start.func_177958_n()), (double)(conn.end.func_177956_o() - conn.start.func_177956_o()), (double)(conn.end.func_177952_p() - conn.start.func_177952_p()));
        }
        return offset;
    }
    
    public static Vec3d addVectors(final Vec3d vec0, final Vec3d vec1) {
        return vec0.func_72441_c(vec1.field_72450_a, vec1.field_72448_b, vec1.field_72449_c);
    }
    
    public static double acosh(final double x) {
        return Math.log(x + Math.sqrt(x + 1.0) * Math.sqrt(x - 1.0));
    }
    
    public static Vec3d[] getConnectionCatenary(final ImmersiveNetHandler.Connection connection, final Vec3d start, final Vec3d end) {
        final boolean vertical = end.field_72450_a == start.field_72450_a && end.field_72449_c == start.field_72449_c;
        connection.across = end.func_178788_d(start);
        if (vertical) {
            final Vec3d[] ret = new Vec3d[18];
            final double height = end.field_72448_b - start.field_72448_b;
            connection.horizontalLength = Math.abs(height);
            for (int i = 0; i < 18; ++i) {
                ret[i] = new Vec3d(start.field_72450_a, start.field_72448_b + i * height / 17.0, start.field_72449_c);
            }
            return ret;
        }
        return getConnectionCatenary(start, end, connection.cableType.getSlack(), connection);
    }
    
    public static Vec3d[] getConnectionCatenary(final Vec3d start, final Vec3d end, final double slack) {
        return getConnectionCatenary(start, end, slack, null);
    }
    
    public static Vec3d[] getConnectionCatenary(final Vec3d start, final Vec3d end, final double slack, @Nullable final ImmersiveNetHandler.Connection c) {
        final double dx = end.field_72450_a - start.field_72450_a;
        final double dy = end.field_72448_b - start.field_72448_b;
        final double dz = end.field_72449_c - start.field_72449_c;
        final double dw = Math.sqrt(dx * dx + dz * dz);
        final double k = Math.sqrt(dx * dx + dy * dy + dz * dz) * slack;
        double l = 0.0;
        int limiter = 0;
        while (limiter < 300) {
            ++limiter;
            l += 0.01;
            if (Math.sinh(l) / l >= Math.sqrt(k * k - dy * dy) / dw) {
                break;
            }
        }
        final double a = dw / 2.0 / l;
        final double offsetX = (0.0 + dw - a * Math.log((k + dy) / (k - dy))) * 0.5;
        final double offsetY = (dy + 0.0 - k * Math.cosh(l) / Math.sinh(l)) * 0.5;
        if (c != null) {
            c.catOffsetX = offsetX;
            c.catOffsetY = offsetY;
            c.catA = a;
            c.horizontalLength = dw;
        }
        final Vec3d[] vex = new Vec3d[18];
        vex[0] = new Vec3d(start.field_72450_a, start.field_72448_b, start.field_72449_c);
        for (int i = 1; i < 17; ++i) {
            final float posRelative = i / 17.0f;
            final double x = 0.0 + dx * posRelative;
            final double z = 0.0 + dz * posRelative;
            final double y = a * Math.cosh((dw * posRelative - offsetX) / a) + offsetY;
            vex[i] = new Vec3d(start.field_72450_a + x, start.field_72448_b + y, start.field_72449_c + z);
        }
        vex[17] = new Vec3d(end.field_72450_a, end.field_72448_b, end.field_72449_c);
        return vex;
    }
    
    public static double getDim(final Vec3d vec, final int dim) {
        return (dim == 0) ? vec.field_72450_a : ((dim == 1) ? vec.field_72448_b : vec.field_72449_c);
    }
    
    public static BlockPos offsetDim(final BlockPos p, final int dim, final int amount) {
        return p.func_177982_a((dim == 0) ? amount : 0, (dim == 1) ? amount : 0, (dim == 2) ? amount : 0);
    }
    
    public static Vec3d offsetDim(final Vec3d p, final int dim, final double amount) {
        return p.func_72441_c((dim == 0) ? amount : 0.0, (dim == 1) ? amount : 0.0, (dim == 2) ? amount : 0.0);
    }
    
    public static boolean raytraceAlongCatenary(final ImmersiveNetHandler.Connection conn, final World w, final Predicate<Triple<BlockPos, Vec3d, Vec3d>> shouldStop, final Consumer<Triple<BlockPos, Vec3d, Vec3d>> close) {
        final Vec3d vStart = getVecForIICAt(w, conn.start, conn);
        final Vec3d vEnd = getVecForIICAt(w, conn.end, conn);
        return raytraceAlongCatenaryRelative(conn, shouldStop, close, vStart, vEnd);
    }
    
    @Deprecated
    public static boolean raytraceAlongCatenary(final ImmersiveNetHandler.Connection conn, final Predicate<Triple<BlockPos, Vec3d, Vec3d>> shouldStop, final Consumer<Triple<BlockPos, Vec3d, Vec3d>> close, final Vec3d vStart, final Vec3d vEnd) {
        return raytraceAlongCatenaryRelative(conn, shouldStop, close, vStart.func_178786_a((double)conn.start.func_177958_n(), (double)conn.start.func_177956_o(), (double)conn.start.func_177952_p()), vEnd.func_178786_a((double)conn.start.func_177958_n(), (double)conn.start.func_177956_o(), (double)conn.start.func_177952_p()));
    }
    
    public static boolean raytraceAlongCatenaryRelative(final ImmersiveNetHandler.Connection conn, final Predicate<Triple<BlockPos, Vec3d, Vec3d>> shouldStop, final Consumer<Triple<BlockPos, Vec3d, Vec3d>> close, final Vec3d vStart, final Vec3d vEnd) {
        conn.getSubVertices(vStart, vEnd);
        final HashMap<BlockPos, Vec3d> halfScanned = new HashMap<BlockPos, Vec3d>();
        final HashSet<BlockPos> done = new HashSet<BlockPos>();
        final HashSet<Triple<BlockPos, Vec3d, Vec3d>> near = new HashSet<Triple<BlockPos, Vec3d, Vec3d>>();
        Vec3d across = vEnd.func_178788_d(vStart);
        across = new Vec3d(across.field_72450_a, 0.0, across.field_72449_c);
        final double lengthHor = across.func_72433_c();
        halfScanned.put(conn.start, vStart);
        halfScanned.put(conn.end, vEnd.func_178786_a((double)(conn.end.func_177958_n() - conn.start.func_177958_n()), (double)(conn.end.func_177956_o() - conn.start.func_177956_o()), (double)(conn.end.func_177952_p() - conn.start.func_177952_p())));
        for (int dim = 0; dim <= 2; dim += 2) {
            final int start = (int)Math.ceil(Math.min(getDim(vStart, dim), getDim(vEnd, dim)));
            for (int end = (int)Math.ceil(Math.max(getDim(vStart, dim), getDim(vEnd, dim))), i = start; i < end; ++i) {
                final double factor = (i - getDim(vStart, dim)) / getDim(across, dim);
                final Vec3d pos = conn.getVecAt(factor);
                if (handleVec(pos, pos, 0, halfScanned, done, shouldStop, near, conn.start)) {
                    return false;
                }
            }
        }
        final boolean vertical = vStart.field_72450_a == vEnd.field_72450_a && vStart.field_72449_c == vEnd.field_72449_c;
        if (vertical) {
            for (int y = (int)Math.ceil(Math.min(vStart.field_72448_b, vEnd.field_72448_b)); y <= Math.floor(Math.max(vStart.field_72448_b, vEnd.field_72448_b)); ++y) {
                final Vec3d pos2 = new Vec3d(vStart.field_72450_a, (double)y, vStart.field_72449_c);
                if (handleVec(pos2, pos2, 0, halfScanned, done, shouldStop, near, conn.start)) {
                    return false;
                }
            }
        }
        else {
            final double min = conn.catA + conn.catOffsetY + vStart.field_72448_b;
            for (int i = 0; i < 2; ++i) {
                final double factor = (i == 0) ? 1.0 : -1.0;
                final double max = (i == 0) ? vEnd.field_72448_b : vStart.field_72448_b;
                for (int y2 = (int)Math.ceil(min); y2 <= Math.floor(max); ++y2) {
                    final double yReal = y2 - vStart.field_72448_b;
                    final double posRel = (factor * acosh((yReal - conn.catOffsetY) / conn.catA) * conn.catA + conn.catOffsetX) / lengthHor;
                    final Vec3d pos3 = new Vec3d(vStart.field_72450_a + across.field_72450_a * posRel, (double)y2, vStart.field_72449_c + across.field_72449_c * posRel);
                    if (posRel >= 0.0 && posRel <= 1.0 && handleVec(pos3, pos3, 0, halfScanned, done, shouldStop, near, conn.start)) {
                        return false;
                    }
                }
            }
        }
        for (final Triple<BlockPos, Vec3d, Vec3d> p : near) {
            close.accept(p);
        }
        for (final Map.Entry<BlockPos, Vec3d> p2 : halfScanned.entrySet()) {
            if (shouldStop.test((Triple<BlockPos, Vec3d, Vec3d>)new ImmutableTriple((Object)p2.getKey(), (Object)p2.getValue(), (Object)p2.getValue()))) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean handleVec(final Vec3d pos, final Vec3d origPos, final int start, final HashMap<BlockPos, Vec3d> halfScanned, final HashSet<BlockPos> done, final Predicate<Triple<BlockPos, Vec3d, Vec3d>> shouldStop, final HashSet<Triple<BlockPos, Vec3d, Vec3d>> near, final BlockPos offset) {
        final double DELTA_HIT = 1.0E-5;
        final double EPSILON = 1.0E-5;
        boolean calledOther = false;
        for (int i = start; i < 3; ++i) {
            final double coord = getDim(pos, i);
            double diff = coord - Math.floor(coord);
            if (diff < 1.0E-5) {
                if (handleVec(offsetDim(pos, i, -(diff + 1.0E-5)), origPos, i + 1, halfScanned, done, shouldStop, near, offset)) {
                    return true;
                }
                calledOther = true;
            }
            diff = Math.ceil(coord) - coord;
            if (diff < 1.0E-5) {
                if (handleVec(offsetDim(pos, i, diff + 1.0E-5), origPos, i + 1, halfScanned, done, shouldStop, near, offset)) {
                    return true;
                }
                calledOther = true;
            }
        }
        if (!calledOther) {
            final BlockPos blockPos = new BlockPos(pos);
            return handlePos(origPos.func_178786_a((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p()), blockPos.func_177971_a((Vec3i)offset), halfScanned, done, shouldStop, near);
        }
        return false;
    }
    
    private static boolean handlePos(final Vec3d pos, final BlockPos posB, final HashMap<BlockPos, Vec3d> halfScanned, final HashSet<BlockPos> done, final Predicate<Triple<BlockPos, Vec3d, Vec3d>> shouldStop, final HashSet<Triple<BlockPos, Vec3d, Vec3d>> near) {
        final double DELTA_NEAR = 0.3;
        if (!done.contains(posB)) {
            if (halfScanned.containsKey(posB) && !pos.equals((Object)halfScanned.get(posB))) {
                final Triple<BlockPos, Vec3d, Vec3d> added = (Triple<BlockPos, Vec3d, Vec3d>)new ImmutableTriple((Object)posB, (Object)halfScanned.get(posB), (Object)pos);
                final boolean stop = shouldStop.test(added);
                done.add(posB);
                halfScanned.remove(posB);
                near.removeIf(t -> ((BlockPos)t.getLeft()).equals((Object)posB));
                if (stop) {
                    return true;
                }
                for (int i = 0; i < 3; ++i) {
                    final double coord = getDim(pos, i);
                    double diff = coord - Math.floor(coord);
                    if (diff < 0.3) {
                        near.add((Triple<BlockPos, Vec3d, Vec3d>)new ImmutableTriple((Object)offsetDim(posB, i, -1), added.getMiddle(), added.getRight()));
                    }
                    diff = Math.ceil(coord) - coord;
                    if (diff < 0.3) {
                        near.add((Triple<BlockPos, Vec3d, Vec3d>)new ImmutableTriple((Object)offsetDim(posB, i, 1), added.getMiddle(), added.getRight()));
                    }
                }
            }
            else {
                halfScanned.put(posB, pos);
            }
        }
        return false;
    }
    
    public static WireType getWireTypeFromNBT(final NBTTagCompound tag, final String key) {
        if (tag.func_74781_a(key) instanceof NBTTagInt) {
            final int i = tag.func_74762_e(key);
            return (i == 1) ? WireType.ELECTRUM : ((i == 2) ? WireType.STEEL : ((i == 3) ? WireType.STRUCTURE_ROPE : ((i == 4) ? WireType.STRUCTURE_STEEL : WireType.COPPER)));
        }
        return WireType.getValue(tag.func_74779_i(key));
    }
    
    public static EnumActionResult doCoilUse(final IWireCoil coil, final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        TileEntity tileEntity = world.func_175625_s(pos);
        if (!(tileEntity instanceof IImmersiveConnectable) || !((IImmersiveConnectable)tileEntity).canConnect()) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final TargetingInfo target = new TargetingInfo(side, hitX, hitY, hitZ);
        final WireType wire = coil.getWireType(stack);
        final BlockPos masterPos = ((IImmersiveConnectable)tileEntity).getConnectionMaster(wire, target);
        final Vec3i offset = (Vec3i)pos.func_177973_b((Vec3i)masterPos);
        tileEntity = world.func_175625_s(masterPos);
        if (!(tileEntity instanceof IImmersiveConnectable) || !((IImmersiveConnectable)tileEntity).canConnect()) {
            return EnumActionResult.PASS;
        }
        if (!((IImmersiveConnectable)tileEntity).canConnectCable(wire, target, offset) || !coil.canConnectCable(stack, tileEntity)) {
            if (!world.field_72995_K) {
                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.wrongCable", new Object[0]), true);
            }
            return EnumActionResult.FAIL;
        }
        if (!world.field_72995_K) {
            if (!ItemNBTHelper.hasKey(stack, "linkingPos")) {
                ItemNBTHelper.setIntArray(stack, "linkingPos", new int[] { world.field_73011_w.getDimension(), masterPos.func_177958_n(), masterPos.func_177956_o(), masterPos.func_177952_p(), offset.func_177958_n(), offset.func_177956_o(), offset.func_177952_p() });
                final NBTTagCompound targetNbt = new NBTTagCompound();
                target.writeToNBT(targetNbt);
                ItemNBTHelper.setTagCompound(stack, "targettingInfo", targetNbt);
            }
            else {
                final int[] array = ItemNBTHelper.getIntArray(stack, "linkingPos");
                final BlockPos linkPos = new BlockPos(array[1], array[2], array[3]);
                Vec3i offsetLink = BlockPos.field_177959_e;
                if (array.length == 7) {
                    offsetLink = new Vec3i(array[4], array[5], array[6]);
                }
                final TileEntity tileEntityLinkingPos = world.func_175625_s(linkPos);
                final int distanceSq = (int)Math.ceil(linkPos.func_177951_i((Vec3i)masterPos));
                int maxLengthSq = coil.getMaxLength(stack);
                maxLengthSq *= maxLengthSq;
                if (array[0] != world.field_73011_w.getDimension()) {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.wrongDimension", new Object[0]), true);
                }
                else if (linkPos.equals((Object)masterPos)) {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.sameConnection", new Object[0]), true);
                }
                else if (distanceSq > maxLengthSq) {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.tooFar", new Object[0]), true);
                }
                else {
                    final TargetingInfo targetLink = TargetingInfo.readFromNBT(ItemNBTHelper.getTagCompound(stack, "targettingInfo"));
                    if (!(tileEntityLinkingPos instanceof IImmersiveConnectable) || !((IImmersiveConnectable)tileEntityLinkingPos).canConnectCable(wire, targetLink, offsetLink) || !((IImmersiveConnectable)tileEntityLinkingPos).getConnectionMaster(wire, targetLink).equals((Object)linkPos) || !coil.canConnectCable(stack, tileEntityLinkingPos)) {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.invalidPoint", new Object[0]), true);
                    }
                    else {
                        final IImmersiveConnectable nodeHere = (IImmersiveConnectable)tileEntity;
                        final IImmersiveConnectable nodeLink = (IImmersiveConnectable)tileEntityLinkingPos;
                        boolean connectionExists = false;
                        final Set<ImmersiveNetHandler.Connection> outputs = ImmersiveNetHandler.INSTANCE.getConnections(world, Utils.toCC(nodeHere));
                        if (outputs != null) {
                            for (final ImmersiveNetHandler.Connection con : outputs) {
                                if (con.end.equals((Object)Utils.toCC(nodeLink))) {
                                    connectionExists = true;
                                }
                            }
                        }
                        if (connectionExists) {
                            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.connectionExists", new Object[0]), true);
                        }
                        else {
                            final Set<BlockPos> ignore = new HashSet<BlockPos>();
                            ignore.addAll(nodeHere.getIgnored(nodeLink));
                            ignore.addAll(nodeLink.getIgnored(nodeHere));
                            final ImmersiveNetHandler.Connection tmpConn = new ImmersiveNetHandler.Connection(Utils.toCC(nodeHere), Utils.toCC(nodeLink), wire, (int)Math.sqrt(distanceSq));
                            final Vec3d start = nodeHere.getConnectionOffset(tmpConn, target, (Vec3i)pos.func_177973_b((Vec3i)masterPos));
                            final Vec3d end = nodeLink.getConnectionOffset(tmpConn, targetLink, offsetLink).func_72441_c((double)(linkPos.func_177958_n() - masterPos.func_177958_n()), (double)(linkPos.func_177956_o() - masterPos.func_177956_o()), (double)(linkPos.func_177952_p() - masterPos.func_177952_p()));
                            final BlockPos.MutableBlockPos failedReason = new BlockPos.MutableBlockPos();
                            final boolean canSee = raytraceAlongCatenaryRelative(tmpConn, p -> {
                                if (ignore.contains(p.getLeft())) {
                                    return false;
                                }
                                else {
                                    final IBlockState state2 = world.func_180495_p((BlockPos)p.getLeft());
                                    if (preventsConnection(world, (BlockPos)p.getLeft(), state2, (Vec3d)p.getMiddle(), (Vec3d)p.getRight())) {
                                        failedReason.func_189533_g((Vec3i)p.getLeft());
                                        return true;
                                    }
                                    else {
                                        return false;
                                    }
                                }
                            }, p -> {}, start, end);
                            if (canSee) {
                                final ImmersiveNetHandler.Connection conn = ImmersiveNetHandler.INSTANCE.addAndGetConnection(world, Utils.toCC(nodeHere), Utils.toCC(nodeLink), (int)Math.sqrt(distanceSq), wire);
                                nodeHere.connectCable(wire, target, nodeLink, offset);
                                nodeLink.connectCable(wire, targetLink, nodeHere, offsetLink);
                                ImmersiveNetHandler.INSTANCE.addBlockData(world, conn);
                                IESaveData.setDirty(world.field_73011_w.getDimension());
                                Utils.unlockIEAdvancement(player, "main/connect_wire");
                                if (!player.field_71075_bZ.field_75098_d) {
                                    coil.consumeWire(stack, (int)Math.sqrt(distanceSq));
                                }
                                ((TileEntity)nodeHere).func_70296_d();
                                world.func_175641_c(masterPos, ((TileEntity)nodeHere).func_145838_q(), -1, 0);
                                IBlockState state = world.func_180495_p(masterPos);
                                world.func_184138_a(masterPos, state, state, 3);
                                ((TileEntity)nodeLink).func_70296_d();
                                world.func_175641_c(linkPos, ((TileEntity)nodeLink).func_145838_q(), -1, 0);
                                state = world.func_180495_p(linkPos);
                                world.func_184138_a(linkPos, state, state, 3);
                            }
                            else {
                                player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.warning.cantSee", new Object[0]), true);
                                ImmersiveEngineering.packetHandler.sendToAllAround((IMessage)new MessageObstructedConnection(tmpConn, (BlockPos)failedReason, player.field_70170_p), new NetworkRegistry.TargetPoint(player.field_70170_p.field_73011_w.getDimension(), player.field_70165_t, player.field_70163_u, player.field_70161_v, 64.0));
                            }
                        }
                    }
                }
                ItemNBTHelper.remove(stack, "linkingPos");
                ItemNBTHelper.remove(stack, "targettingInfo");
            }
        }
        return EnumActionResult.SUCCESS;
    }
    
    public static Object convertToValidRecipeInput(final Object input) {
        if (input instanceof ItemStack) {
            return input;
        }
        if (input instanceof Item) {
            return new ItemStack((Item)input);
        }
        if (input instanceof Block) {
            return new ItemStack((Block)input);
        }
        if (input instanceof List) {
            return input;
        }
        if (!(input instanceof String)) {
            throw new RuntimeException("Recipe Inputs must always be ItemStack, Item, Block or String (OreDictionary name), " + input + " is invalid");
        }
        if (!isExistingOreName((String)input)) {
            return null;
        }
        final List<ItemStack> l = (List<ItemStack>)OreDictionary.getOres((String)input);
        if (!l.isEmpty()) {
            return l;
        }
        return null;
    }
    
    public static IngredientStack createIngredientStack(final Object input, final boolean preferWildcard) {
        if (input instanceof IngredientStack) {
            return (IngredientStack)input;
        }
        if (input instanceof ItemStack) {
            return new IngredientStack((ItemStack)input);
        }
        if (input instanceof Item) {
            if (preferWildcard) {
                return new IngredientStack(new ItemStack((Item)input, 1, 32767));
            }
            return new IngredientStack(new ItemStack((Item)input));
        }
        else if (input instanceof Block) {
            if (preferWildcard) {
                return new IngredientStack(new ItemStack((Block)input, 1, 32767));
            }
            return new IngredientStack(new ItemStack((Block)input));
        }
        else {
            if (input instanceof Ingredient) {
                return new IngredientStack(Arrays.asList(((Ingredient)input).func_193365_a()));
            }
            if (input instanceof List) {
                if (((List)input).isEmpty()) {
                    return new IngredientStack(ItemStack.field_190927_a);
                }
                if (((List)input).get(0) instanceof ItemStack) {
                    return new IngredientStack((List<ItemStack>)input);
                }
                if (((List)input).get(0) instanceof String) {
                    final ArrayList<ItemStack> itemList = new ArrayList<ItemStack>();
                    for (final String s : (List)input) {
                        itemList.addAll((Collection<? extends ItemStack>)OreDictionary.getOres(s));
                    }
                    return new IngredientStack(itemList);
                }
            }
            else {
                if (input instanceof ItemStack[]) {
                    return new IngredientStack(Arrays.asList((ItemStack[])input));
                }
                if (input instanceof String[]) {
                    final ArrayList<ItemStack> itemList = new ArrayList<ItemStack>();
                    for (final String s2 : (String[])input) {
                        itemList.addAll((Collection<? extends ItemStack>)OreDictionary.getOres(s2));
                    }
                    return new IngredientStack(itemList);
                }
                if (input instanceof String) {
                    return new IngredientStack((String)input);
                }
                if (input instanceof FluidStack) {
                    return new IngredientStack((FluidStack)input);
                }
            }
            throw new RuntimeException("Recipe Ingredients must always be ItemStack, Item, Block, List<ItemStack>, String (OreDictionary name) or FluidStack; " + input + " is invalid");
        }
    }
    
    public static IngredientStack createIngredientStack(final Object input) {
        return createIngredientStack(input, false);
    }
    
    public static ItemStack getItemStackFromObject(final Object o) {
        if (o instanceof ItemStack) {
            return (ItemStack)o;
        }
        if (o instanceof Item) {
            return new ItemStack((Item)o);
        }
        if (o instanceof Block) {
            return new ItemStack((Block)o);
        }
        if (o instanceof List) {
            return ((List)o).get(0);
        }
        if (!(o instanceof String)) {
            return ItemStack.field_190927_a;
        }
        if (!isExistingOreName((String)o)) {
            return ItemStack.field_190927_a;
        }
        final List<ItemStack> l = (List<ItemStack>)OreDictionary.getOres((String)o);
        if (!l.isEmpty()) {
            return l.get(0);
        }
        return ItemStack.field_190927_a;
    }
    
    public static boolean hasPlayerIngredient(final EntityPlayer player, final IngredientStack ingredient) {
        int amount = ingredient.inputSize;
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack itemstack = player.func_184586_b(hand);
            if (ingredient.matchesItemStackIgnoringSize(itemstack)) {
                amount -= itemstack.func_190916_E();
                if (amount <= 0) {
                    return true;
                }
            }
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (ingredient.matchesItemStackIgnoringSize(itemstack)) {
                amount -= itemstack.func_190916_E();
                if (amount <= 0) {
                    return true;
                }
            }
        }
        return amount <= 0;
    }
    
    @Deprecated
    public static void consumePlayerIngredient(final EntityPlayer player, final IngredientStack ingredient) {
        consumePlayerIngredientAndConfirm(player, ingredient);
    }
    
    public static boolean consumePlayerIngredientAndConfirm(final EntityPlayer player, final IngredientStack ingredient) {
        int amount = ingredient.inputSize;
        for (final EnumHand hand : EnumHand.values()) {
            final ItemStack itemstack = player.func_184586_b(hand);
            if (ingredient.matchesItemStackIgnoringSize(itemstack)) {
                final int taken = Math.min(amount, itemstack.func_190916_E());
                amount -= taken;
                itemstack.func_190918_g(taken);
                if (itemstack.func_190916_E() <= 0) {
                    player.func_184611_a(hand, ItemStack.field_190927_a);
                }
                if (amount <= 0) {
                    return true;
                }
            }
        }
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack itemstack = player.field_71071_by.func_70301_a(i);
            if (ingredient.matchesItemStackIgnoringSize(itemstack)) {
                final int taken2 = Math.min(amount, itemstack.func_190916_E());
                amount -= taken2;
                itemstack.func_190918_g(taken2);
                if (itemstack.func_190916_E() <= 0) {
                    player.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                }
                if (amount <= 0) {
                    return true;
                }
            }
        }
        return amount <= 0;
    }
    
    public static Map<String, Integer> sortMap(final Map<String, Integer> map, final boolean inverse) {
        final TreeMap<String, Integer> sortedMap = new TreeMap<String, Integer>(new ValueComparator(map, inverse));
        sortedMap.putAll(map);
        return sortedMap;
    }
    
    public static <T extends TileEntity & IEBlockInterfaces.IGeneralMultiblock> void checkForNeedlessTicking(final T te) {
        if (!te.func_145831_w().field_72995_K && te.isLogicDummy()) {
            EventHandler.REMOVE_FROM_TICKING.add(te);
        }
    }
    
    public static boolean preventsConnection(final World worldIn, final BlockPos pos, final IBlockState state, final Vec3d a, final Vec3d b) {
        if (state.func_177230_c().func_176209_a(state, false)) {
            final List<AxisAlignedBB> aabbs = new ArrayList<AxisAlignedBB>(1);
            state.func_185908_a(worldIn, pos, Block.field_185505_j.func_186670_a(pos), (List)aabbs, (Entity)null, false);
            for (AxisAlignedBB aabb : aabbs) {
                aabb = aabb.func_72317_d((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p())).func_186662_g(1.0E-5);
                if (aabb.func_72318_a(a) || aabb.func_72318_a(b)) {
                    return true;
                }
            }
            final RayTraceResult rayResult = state.func_185910_a(worldIn, pos, a.func_72441_c((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p()), b.func_72441_c((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p()));
            return rayResult != null && rayResult.field_72313_a == RayTraceResult.Type.BLOCK;
        }
        return false;
    }
    
    public static void knockbackNoSource(final EntityLivingBase entity, final double strength, final double xRatio, final double zRatio) {
        entity.field_70160_al = true;
        final float factor = MathHelper.func_76133_a(xRatio * xRatio + zRatio * zRatio);
        entity.field_70159_w /= 2.0;
        entity.field_70179_y /= 2.0;
        entity.field_70159_w -= xRatio / factor * strength;
        entity.field_70179_y -= zRatio / factor * strength;
        if (entity.field_70122_E) {
            entity.field_70181_x /= 2.0;
            entity.field_70181_x += strength;
            if (entity.field_70181_x > 0.4) {
                entity.field_70181_x = 0.4;
            }
        }
    }
    
    public static ImmersiveNetHandler.Connection raytraceWires(final World world, final Vec3d start, final Vec3d end, @Nullable final ImmersiveNetHandler.Connection ignored) {
        final Map<BlockPos, ImmersiveNetHandler.BlockWireInfo> inDim = (Map<BlockPos, ImmersiveNetHandler.BlockWireInfo>)ImmersiveNetHandler.INSTANCE.blockWireMap.func_76041_a(world.field_73011_w.getDimension());
        final AtomicReference<ImmersiveNetHandler.Connection> ret = new AtomicReference<ImmersiveNetHandler.Connection>();
        final AtomicDouble minDistSq = new AtomicDouble(Double.POSITIVE_INFINITY);
        if (inDim != null) {
            Utils.rayTrace(start, end, world, pos -> {
                if (inDim.containsKey(pos)) {
                    final ImmersiveNetHandler.BlockWireInfo info = inDim.get(pos);
                    for (int i = 0; i < 2; ++i) {
                        final Set<Triple<ImmersiveNetHandler.Connection, Vec3d, Vec3d>> conns = (i == 0) ? info.in : info.near;
                        conns.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Triple<ImmersiveNetHandler.Connection, Vec3d, Vec3d> conn = (Triple<ImmersiveNetHandler.Connection, Vec3d, Vec3d>)iterator.next();
                            final ImmersiveNetHandler.Connection c = (ImmersiveNetHandler.Connection)conn.getLeft();
                            if (ignored == null || !c.hasSameConnectors(ignored)) {
                                final Vec3d startRelative = start.func_72441_c((double)(-pos.func_177958_n()), (double)(-pos.func_177956_o()), (double)(-pos.func_177952_p()));
                                final Vec3d across = ((Vec3d)conn.getRight()).func_178788_d((Vec3d)conn.getMiddle());
                                final double t = Utils.getCoeffForMinDistance(startRelative, (Vec3d)conn.getMiddle(), across);
                                final double t2 = MathHelper.func_151237_a(0.0, t, 1.0);
                                final Vec3d closest = ((Vec3d)conn.getMiddle()).func_72441_c(t2 * across.field_72450_a, t2 * across.field_72448_b, t2 * across.field_72449_c);
                                final double distSq = closest.func_72436_e(startRelative);
                                if (distSq < minDistSq.get()) {
                                    ret.set(c);
                                    minDistSq.set(distSq);
                                }
                                else {
                                    continue;
                                }
                            }
                        }
                    }
                }
                return;
            });
        }
        return ret.get();
    }
    
    public static ImmersiveNetHandler.Connection getConnectionMovedThrough(final World world, final EntityLivingBase e) {
        final Vec3d start = e.func_174824_e(0.0f);
        final Vec3d end = e.func_174824_e(1.0f);
        return raytraceWires(world, start, end, null);
    }
    
    public static ImmersiveNetHandler.Connection getTargetConnection(final World world, final EntityPlayer player, final ImmersiveNetHandler.Connection ignored, final double maxDistance) {
        final Vec3d look = player.func_70040_Z();
        final Vec3d start = player.func_174824_e(1.0f);
        final Vec3d end = start.func_178787_e(look.func_186678_a(maxDistance));
        ImmersiveNetHandler.Connection ret = raytraceWires(world, start, end, ignored);
        if (ret != null) {
            final Vec3d across = new Vec3d((Vec3i)ret.end).func_178788_d(new Vec3d((Vec3i)ret.start));
            if (across.func_72430_b(player.func_70040_Z()) < 0.0) {
                ret = ImmersiveNetHandler.INSTANCE.getReverseConnection(world.field_73011_w.getDimension(), ret);
            }
        }
        return ret;
    }
    
    public static void addFutureServerTask(final World world, final Runnable task) {
        if (world.func_73046_m() != null) {
            synchronized (world.func_73046_m().field_175589_i) {
                world.func_73046_m().field_175589_i.add(ListenableFutureTask.create(task, (Object)null));
            }
        }
    }
    
    public static void callFromOtherThread(final Consumer<Runnable> cons, final Runnable r) {
        new Thread(() -> cons.accept(r)).start();
    }
    
    public static void moveConnectionEnd(final ImmersiveNetHandler.Connection conn, final BlockPos newEnd, final World world) {
        final IImmersiveConnectable otherSide = toIIC(conn.start, world);
        final Vec3d start = getVecForIICAt(world, conn.start, conn);
        final Vec3d end = getVecForIICAt(world, conn.end, conn);
        if (otherSide == null || otherSide.moveConnectionTo(conn, newEnd)) {
            ImmersiveNetHandler.INSTANCE.removeConnection(world, conn, start, end);
            final ImmersiveNetHandler.Connection newConn = new ImmersiveNetHandler.Connection(conn.start, newEnd, conn.cableType, conn.length);
            ImmersiveNetHandler.INSTANCE.addConnection(world, conn.start, newConn);
            ImmersiveNetHandler.INSTANCE.addConnection(world, newEnd, new ImmersiveNetHandler.Connection(newEnd, conn.start, conn.cableType, conn.length));
            ImmersiveNetHandler.INSTANCE.addBlockData(world, newConn);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getRegisterSprite(final TextureMap map, final String path) {
        TextureAtlasSprite sprite = map.getTextureExtry(path);
        if (sprite == null) {
            map.func_174942_a(new ResourceLocation(path));
            sprite = map.getTextureExtry(path);
        }
        return sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getRegisterSprite(final TextureMap map, final ResourceLocation path) {
        TextureAtlasSprite sprite = map.getTextureExtry(path.toString());
        if (sprite == null) {
            map.func_174942_a(path);
            sprite = map.getTextureExtry(path.toString());
        }
        return sprite;
    }
    
    @SideOnly(Side.CLIENT)
    public static Function<BakedQuad, BakedQuad> transformQuad(final Matrix4 mat, @Nullable final VertexFormat ignored, final Function<Integer, Integer> colorMultiplier) {
        return new QuadTransformer(mat, (Function)colorMultiplier);
    }
    
    public static class ValueComparator implements Comparator<String>
    {
        Map<String, Integer> base;
        boolean inverse;
        
        public ValueComparator(final Map<String, Integer> base, final boolean inverse) {
            this.base = base;
            this.inverse = inverse;
        }
        
        @Override
        public int compare(final String s0, final String s1) {
            if (this.inverse) {
                if (this.base.get(s0) <= this.base.get(s1)) {
                    return -1;
                }
                return 1;
            }
            else {
                if (this.base.get(s0) >= this.base.get(s1)) {
                    return -1;
                }
                return 1;
            }
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof ValueComparator)) {
                return false;
            }
            final ValueComparator other = (ValueComparator)obj;
            return other.base == this.base && other.inverse == this.inverse;
        }
    }
    
    @SideOnly(Side.CLIENT)
    private static class QuadTransformer implements Function<BakedQuad, BakedQuad>
    {
        private final Matrix4 transform;
        private final Matrix4 normalTransform;
        @Nullable
        private final Function<Integer, Integer> colorTransform;
        private UnpackedBakedQuad.Builder currentQuadBuilder;
        private final Map<VertexFormat, IVertexConsumer> consumers;
        
        private QuadTransformer(final Matrix4 transform, @Nullable final Function<Integer, Integer> colorTransform) {
            this.consumers = new HashMap<VertexFormat, IVertexConsumer>();
            this.transform = transform;
            this.colorTransform = colorTransform;
            this.normalTransform = transform.copy();
            this.normalTransform.transpose().invert();
        }
        
        @Override
        public BakedQuad apply(final BakedQuad q) {
            final IVertexConsumer transformer = this.consumers.computeIfAbsent(q.getFormat(), this::createConsumer);
            assert transformer != null;
            this.currentQuadBuilder = new UnpackedBakedQuad.Builder(q.getFormat());
            q.pipe(transformer);
            return (BakedQuad)this.currentQuadBuilder.build();
        }
        
        private IVertexConsumer createConsumer(final VertexFormat f) {
            int posPos = -1;
            int normPos = -1;
            int colorPos = -1;
            for (int i = 0; i < f.func_177343_g().size(); ++i) {
                if (f.func_177348_c(i).func_177375_c() == VertexFormatElement.EnumUsage.POSITION) {
                    posPos = i;
                }
                else if (f.func_177348_c(i).func_177375_c() == VertexFormatElement.EnumUsage.NORMAL) {
                    normPos = i;
                }
                else if (f.func_177348_c(i).func_177375_c() == VertexFormatElement.EnumUsage.COLOR) {
                    colorPos = i;
                }
            }
            if (posPos == -1) {
                return null;
            }
            final int posPosFinal = posPos;
            final int normPosFinal = normPos;
            final int colorPosFinal = colorPos;
            return (IVertexConsumer)new IVertexConsumer() {
                int tintIndex = -1;
                
                @Nonnull
                public VertexFormat getVertexFormat() {
                    return f;
                }
                
                public void setQuadTint(final int tint) {
                    QuadTransformer.this.currentQuadBuilder.setQuadTint(tint);
                    this.tintIndex = tint;
                }
                
                public void setQuadOrientation(@Nonnull final EnumFacing orientation) {
                    final Vec3d newFront = QuadTransformer.this.normalTransform.apply(new Vec3d(orientation.func_176730_m()));
                    final EnumFacing newOrientation = EnumFacing.func_176737_a((float)newFront.field_72450_a, (float)newFront.field_72448_b, (float)newFront.field_72449_c);
                    QuadTransformer.this.currentQuadBuilder.setQuadOrientation(newOrientation);
                }
                
                public void setApplyDiffuseLighting(final boolean diffuse) {
                    QuadTransformer.this.currentQuadBuilder.setApplyDiffuseLighting(diffuse);
                }
                
                public void setTexture(@Nonnull final TextureAtlasSprite texture) {
                    QuadTransformer.this.currentQuadBuilder.setTexture(texture);
                }
                
                public void put(final int element, @Nonnull float... data) {
                    if (element == posPosFinal && QuadTransformer.this.transform != null) {
                        final Vector3f newPos = QuadTransformer.this.transform.apply(new Vector3f(data[0], data[1], data[2]));
                        data = new float[] { newPos.x, newPos.y, newPos.z };
                    }
                    else if (element == normPosFinal && QuadTransformer.this.normalTransform != null) {
                        final Vector3f newNormal = QuadTransformer.this.normalTransform.apply(new Vector3f(data[0], data[1], data[2]));
                        data = new float[] { newNormal.x, newNormal.y, newNormal.z };
                    }
                    else if (element == colorPosFinal && this.tintIndex != -1 && QuadTransformer.this.colorTransform != null) {
                        final int multiplier = QuadTransformer.this.colorTransform.apply(this.tintIndex);
                        if (multiplier != 0) {
                            final float r = (multiplier >> 16 & 0xFF) / 255.0f;
                            final float g = (multiplier >> 8 & 0xFF) / 255.0f;
                            final float b = (multiplier & 0xFF) / 255.0f;
                            final float[] oldData = data;
                            data = new float[] { oldData[0] * r, oldData[1] * g, oldData[2] * b, oldData[3] };
                        }
                    }
                    QuadTransformer.this.currentQuadBuilder.put(element, data);
                }
            };
        }
    }
}
