// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import net.minecraft.init.Blocks;
import appeng.api.definitions.IMaterials;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.world.chunk.Chunk;
import appeng.api.definitions.IParts;
import com.google.common.collect.Lists;
import java.util.Collections;
import appeng.api.util.AEColor;
import appeng.api.definitions.IItemDefinition;
import net.minecraft.init.Items;
import appeng.hooks.TickHandler;
import appeng.util.prioritylist.IPartitionList;
import net.minecraft.item.crafting.IRecipe;
import appeng.api.storage.IMEMonitor;
import appeng.api.networking.IGridNode;
import appeng.me.GridAccessException;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.AENetworkProxy;
import appeng.api.config.SecurityPermissions;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.IGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGrid;
import appeng.core.AELog;
import appeng.core.features.AEFeature;
import appeng.me.GridNode;
import appeng.api.networking.storage.IBaseMonitor;
import appeng.api.storage.IMEMonitorHandlerReceiver;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.AEApi;
import appeng.api.networking.storage.IStorageGrid;
import appeng.core.stats.Stats;
import appeng.api.config.PowerMultiplier;
import com.google.common.base.Preconditions;
import appeng.api.config.Actionable;
import appeng.api.storage.data.IAEStack;
import appeng.api.networking.security.IActionSource;
import appeng.api.storage.IMEInventory;
import appeng.api.networking.energy.IEnergySource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.translation.I18n;
import com.google.common.collect.Iterables;
import java.util.Collection;
import net.minecraft.util.registry.RegistryNamespaced;
import net.minecraftforge.common.util.FakePlayerFactory;
import java.security.InvalidParameterException;
import net.minecraft.world.WorldServer;
import net.minecraft.item.Item;
import appeng.api.config.AccessRestriction;
import appeng.api.implementations.items.IAEItemPowerStorage;
import appeng.api.implementations.items.IAEWrench;
import net.minecraft.entity.EntityLivingBase;
import cofh.api.item.IToolHammer;
import net.minecraftforge.fluids.FluidStack;
import appeng.fluids.util.AEFluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import appeng.api.storage.data.IAEFluidStack;
import appeng.api.storage.data.IAEItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.client.Minecraft;
import appeng.util.item.AEItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import appeng.api.util.DimensionalCoord;
import net.minecraftforge.fml.common.FMLCommonHandler;
import appeng.core.AppEng;
import appeng.core.sync.GuiHostType;
import appeng.core.sync.GuiBridge;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import appeng.api.config.SearchBoxMode;
import appeng.integration.Integrations;
import appeng.api.config.SortOrder;
import java.util.Iterator;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AEPartLocation;
import java.text.DecimalFormat;
import appeng.api.config.PowerUnits;
import appeng.core.AEConfig;
import appeng.util.helpers.P2PHelper;
import appeng.util.helpers.ItemComparisonHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.WeakHashMap;
import java.util.Random;
import net.minecraft.block.Block;

public class Platform
{
    public static final Block AIR_BLOCK;
    public static final int DEF_OFFSET = 16;
    private static final boolean CLIENT_INSTALL;
    private static final Random RANDOM_GENERATOR;
    private static final WeakHashMap<World, EntityPlayer> FAKE_PLAYERS;
    private static final ItemComparisonHelper ITEM_COMPARISON_HELPER;
    private static final P2PHelper P2P_HELPER;
    
    public static ItemComparisonHelper itemComparisons() {
        return Platform.ITEM_COMPARISON_HELPER;
    }
    
    public static P2PHelper p2p() {
        return Platform.P2P_HELPER;
    }
    
    public static Random getRandom() {
        return Platform.RANDOM_GENERATOR;
    }
    
    public static float getRandomFloat() {
        return Platform.RANDOM_GENERATOR.nextFloat();
    }
    
    public static String formatPowerLong(final long n, final boolean isRate) {
        double p = n / 100.0;
        final PowerUnits displayUnits = AEConfig.instance().selectedPowerUnit();
        p = PowerUnits.AE.convertTo(displayUnits, p);
        final String[] preFixes = { "k", "M", "G", "T", "P", "T", "P", "E", "Z", "Y" };
        final String unitName = displayUnits.name();
        String level = "";
        for (int offset = 0; p > 1000.0 && offset < preFixes.length; p /= 1000.0, level = preFixes[offset], ++offset) {}
        final DecimalFormat df = new DecimalFormat("#.##");
        return df.format(p) + ' ' + level + unitName + (isRate ? "/t" : "");
    }
    
    public static AEPartLocation crossProduct(final AEPartLocation forward, final AEPartLocation up) {
        final int west_x = forward.yOffset * up.zOffset - forward.zOffset * up.yOffset;
        final int west_y = forward.zOffset * up.xOffset - forward.xOffset * up.zOffset;
        final int west_z = forward.xOffset * up.yOffset - forward.yOffset * up.xOffset;
        switch (west_x + west_y * 2 + west_z * 3) {
            case 1: {
                return AEPartLocation.EAST;
            }
            case -1: {
                return AEPartLocation.WEST;
            }
            case 2: {
                return AEPartLocation.UP;
            }
            case -2: {
                return AEPartLocation.DOWN;
            }
            case 3: {
                return AEPartLocation.SOUTH;
            }
            case -3: {
                return AEPartLocation.NORTH;
            }
            default: {
                return AEPartLocation.INTERNAL;
            }
        }
    }
    
    public static EnumFacing crossProduct(final EnumFacing forward, final EnumFacing up) {
        final int west_x = forward.func_96559_d() * up.func_82599_e() - forward.func_82599_e() * up.func_96559_d();
        final int west_y = forward.func_82599_e() * up.func_82601_c() - forward.func_82601_c() * up.func_82599_e();
        final int west_z = forward.func_82601_c() * up.func_96559_d() - forward.func_96559_d() * up.func_82601_c();
        switch (west_x + west_y * 2 + west_z * 3) {
            case 1: {
                return EnumFacing.EAST;
            }
            case -1: {
                return EnumFacing.WEST;
            }
            case 2: {
                return EnumFacing.UP;
            }
            case -2: {
                return EnumFacing.DOWN;
            }
            case 3: {
                return EnumFacing.SOUTH;
            }
            case -3: {
                return EnumFacing.NORTH;
            }
            default: {
                return EnumFacing.NORTH;
            }
        }
    }
    
    public static <T extends Enum> T rotateEnum(T ce, final boolean backwards, final EnumSet validOptions) {
        do {
            if (backwards) {
                ce = prevEnum(ce);
            }
            else {
                ce = nextEnum(ce);
            }
        } while (!validOptions.contains(ce) || isNotValidSetting(ce));
        return ce;
    }
    
    private static <T extends Enum> T prevEnum(final T ce) {
        final EnumSet valList = EnumSet.allOf(ce.getClass());
        int pLoc = ce.ordinal() - 1;
        if (pLoc < 0) {
            pLoc = valList.size() - 1;
        }
        if (pLoc < 0 || pLoc >= valList.size()) {
            pLoc = 0;
        }
        int pos = 0;
        for (final Object g : valList) {
            if (pos == pLoc) {
                return (T)g;
            }
            ++pos;
        }
        return null;
    }
    
    public static <T extends Enum> T nextEnum(final T ce) {
        final EnumSet valList = EnumSet.allOf(ce.getClass());
        int pLoc = ce.ordinal() + 1;
        if (pLoc >= valList.size()) {
            pLoc = 0;
        }
        if (pLoc < 0 || pLoc >= valList.size()) {
            pLoc = 0;
        }
        int pos = 0;
        for (final Object g : valList) {
            if (pos == pLoc) {
                return (T)g;
            }
            ++pos;
        }
        return null;
    }
    
    private static boolean isNotValidSetting(final Enum e) {
        if (e == SortOrder.INVTWEAKS && !Integrations.invTweaks().isEnabled()) {
            return true;
        }
        final boolean isJEI = e == SearchBoxMode.JEI_AUTOSEARCH || e == SearchBoxMode.JEI_AUTOSEARCH_KEEP || e == SearchBoxMode.JEI_MANUAL_SEARCH || e == SearchBoxMode.JEI_MANUAL_SEARCH_KEEP;
        return isJEI && !Integrations.jei().isEnabled();
    }
    
    public static void openGUI(@Nonnull final EntityPlayer p, @Nullable final TileEntity tile, @Nullable final AEPartLocation side, @Nonnull final GuiBridge type) {
        if (isClient()) {
            return;
        }
        int x = (int)p.field_70165_t;
        int y = (int)p.field_70163_u;
        int z = (int)p.field_70161_v;
        if (tile != null) {
            x = tile.func_174877_v().func_177958_n();
            y = tile.func_174877_v().func_177956_o();
            z = tile.func_174877_v().func_177952_p();
        }
        if ((type.getType().isItem() && tile == null) || type.hasPermissions(tile, x, y, z, side, p)) {
            if (tile == null && type.getType() == GuiHostType.ITEM) {
                p.openGui((Object)AppEng.instance(), type.ordinal() << 4, p.func_130014_f_(), p.field_71071_by.field_70461_c, 0, 0);
            }
            else if (tile == null || type.getType() == GuiHostType.ITEM) {
                p.openGui((Object)AppEng.instance(), type.ordinal() << 4 | 0x8, p.func_130014_f_(), x, y, z);
            }
            else {
                p.openGui((Object)AppEng.instance(), type.ordinal() << 4 | side.ordinal(), tile.func_145831_w(), x, y, z);
            }
        }
    }
    
    public static boolean isClient() {
        return FMLCommonHandler.instance().getEffectiveSide().isClient();
    }
    
    public static boolean isClientInstall() {
        return Platform.CLIENT_INSTALL;
    }
    
    public static boolean hasPermissions(final DimensionalCoord dc, final EntityPlayer player) {
        return dc.getWorld().canMineBlockBody(player, dc.getPos());
    }
    
    public static boolean isBlockAir(final World w, final BlockPos pos) {
        try {
            return w.func_180495_p(pos).func_177230_c().isAir(w.func_180495_p(pos), (IBlockAccess)w, pos);
        }
        catch (final Throwable e) {
            return false;
        }
    }
    
    public static ItemStack[] getBlockDrops(final World w, final BlockPos pos) {
        List<ItemStack> out = new ArrayList<ItemStack>();
        final IBlockState state = w.func_180495_p(pos);
        if (state != null) {
            out = state.func_177230_c().getDrops((IBlockAccess)w, pos, state, 0);
        }
        if (out == null) {
            return new ItemStack[0];
        }
        return out.toArray(new ItemStack[out.size()]);
    }
    
    public static AEPartLocation cycleOrientations(final AEPartLocation dir, final boolean upAndDown) {
        if (upAndDown) {
            switch (dir) {
                case NORTH: {
                    return AEPartLocation.SOUTH;
                }
                case SOUTH: {
                    return AEPartLocation.EAST;
                }
                case EAST: {
                    return AEPartLocation.WEST;
                }
                case WEST: {
                    return AEPartLocation.NORTH;
                }
                case UP: {
                    return AEPartLocation.UP;
                }
                case DOWN: {
                    return AEPartLocation.DOWN;
                }
                case INTERNAL: {
                    return AEPartLocation.INTERNAL;
                }
            }
        }
        else {
            switch (dir) {
                case UP: {
                    return AEPartLocation.DOWN;
                }
                case DOWN: {
                    return AEPartLocation.NORTH;
                }
                case NORTH: {
                    return AEPartLocation.SOUTH;
                }
                case SOUTH: {
                    return AEPartLocation.EAST;
                }
                case EAST: {
                    return AEPartLocation.WEST;
                }
                case WEST: {
                    return AEPartLocation.UP;
                }
                case INTERNAL: {
                    return AEPartLocation.INTERNAL;
                }
            }
        }
        return AEPartLocation.INTERNAL;
    }
    
    public static NBTTagCompound openNbtData(final ItemStack i) {
        NBTTagCompound compound = i.func_77978_p();
        if (compound == null) {
            i.func_77982_d(compound = new NBTTagCompound());
        }
        return compound;
    }
    
    public static void spawnDrops(final World w, final BlockPos pos, final List<ItemStack> drops) {
        if (isServer()) {
            for (final ItemStack i : drops) {
                if (!i.func_190926_b() && i.func_190916_E() > 0) {
                    final double offset_x = (getRandomInt() % 32 - 16) / 82;
                    final double offset_y = (getRandomInt() % 32 - 16) / 82;
                    final double offset_z = (getRandomInt() % 32 - 16) / 82;
                    final EntityItem ei = new EntityItem(w, 0.5 + offset_x + pos.func_177958_n(), 0.5 + offset_y + pos.func_177956_o(), 0.2 + offset_z + pos.func_177952_p(), i.func_77946_l());
                    w.func_72838_d((Entity)ei);
                }
            }
        }
    }
    
    public static boolean isServer() {
        return FMLCommonHandler.instance().getEffectiveSide().isServer();
    }
    
    public static int getRandomInt() {
        return Math.abs(Platform.RANDOM_GENERATOR.nextInt());
    }
    
    public static boolean isModLoaded(final String modid) {
        try {
            return Loader.isModLoaded(modid);
        }
        catch (final Throwable t) {
            for (final ModContainer f : Loader.instance().getActiveModList()) {
                if (f.getModId().equals(modid)) {
                    return true;
                }
            }
            return false;
        }
    }
    
    public static ItemStack findMatchingRecipeOutput(final InventoryCrafting ic, final World world) {
        return CraftingManager.func_82787_a(ic, world);
    }
    
    @SideOnly(Side.CLIENT)
    public static List<String> getTooltip(final Object o) {
        if (o == null) {
            return new ArrayList<String>();
        }
        ItemStack itemStack = ItemStack.field_190927_a;
        if (o instanceof AEItemStack) {
            final AEItemStack ais = (AEItemStack)o;
            return ais.getToolTip();
        }
        if (!(o instanceof ItemStack)) {
            return new ArrayList<String>();
        }
        itemStack = (ItemStack)o;
        try {
            final ITooltipFlag.TooltipFlags tooltipFlag = Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL;
            return itemStack.func_82840_a((EntityPlayer)Minecraft.func_71410_x().field_71439_g, (ITooltipFlag)tooltipFlag);
        }
        catch (final Exception errB) {
            return new ArrayList<String>();
        }
    }
    
    public static String getModId(final IAEItemStack is) {
        if (is == null) {
            return "** Null";
        }
        final String n = ((AEItemStack)is).getModID();
        return (n == null) ? "** Null" : n;
    }
    
    public static String getModId(final IAEFluidStack fs) {
        if (fs == null || fs.getFluidStack() == null) {
            return "** Null";
        }
        final String n = FluidRegistry.getModId(fs.getFluidStack());
        return (n == null) ? "** Null" : n;
    }
    
    public static String getItemDisplayName(final Object o) {
        if (o == null) {
            return "** Null";
        }
        ItemStack itemStack = ItemStack.field_190927_a;
        if (o instanceof AEItemStack) {
            final String n = ((AEItemStack)o).getDisplayName();
            return (n == null) ? "** Null" : n;
        }
        if (!(o instanceof ItemStack)) {
            return "**Invalid Object";
        }
        itemStack = (ItemStack)o;
        try {
            String name = itemStack.func_82833_r();
            if (name == null || name.isEmpty()) {
                name = itemStack.func_77973_b().func_77667_c(itemStack);
            }
            return (name == null) ? "** Null" : name;
        }
        catch (final Exception errA) {
            try {
                final String n2 = itemStack.func_77977_a();
                return (n2 == null) ? "** Null" : n2;
            }
            catch (final Exception errB) {
                return "** Exception";
            }
        }
    }
    
    public static String getFluidDisplayName(final Object o) {
        if (o == null) {
            return "** Null";
        }
        FluidStack fluidStack = null;
        if (o instanceof AEFluidStack) {
            fluidStack = ((AEFluidStack)o).getFluidStack();
        }
        else {
            if (!(o instanceof FluidStack)) {
                return "**Invalid Object";
            }
            fluidStack = (FluidStack)o;
        }
        String n = fluidStack.getLocalizedName();
        if (n == null || "".equalsIgnoreCase(n)) {
            n = fluidStack.getUnlocalizedName();
        }
        return (n == null) ? "** Null" : n;
    }
    
    public static boolean isWrench(final EntityPlayer player, final ItemStack eq, final BlockPos pos) {
        if (!eq.func_190926_b()) {
            try {
                if (eq.func_77973_b() instanceof IToolHammer) {
                    return ((IToolHammer)eq.func_77973_b()).isUsable(eq, (EntityLivingBase)player, pos);
                }
            }
            catch (final Throwable t) {}
            if (eq.func_77973_b() instanceof IAEWrench) {
                final IAEWrench wrench = (IAEWrench)eq.func_77973_b();
                return wrench.canWrench(eq, player, pos);
            }
        }
        return false;
    }
    
    public static boolean isChargeable(final ItemStack i) {
        if (i.func_190926_b()) {
            return false;
        }
        final Item it = i.func_77973_b();
        return it instanceof IAEItemPowerStorage && ((IAEItemPowerStorage)it).getPowerFlow(i) != AccessRestriction.READ;
    }
    
    public static EntityPlayer getPlayer(final WorldServer w) {
        if (w == null) {
            throw new InvalidParameterException("World is null.");
        }
        final EntityPlayer wrp = Platform.FAKE_PLAYERS.get(w);
        if (wrp != null) {
            return wrp;
        }
        final EntityPlayer p = (EntityPlayer)FakePlayerFactory.getMinecraft(w);
        Platform.FAKE_PLAYERS.put((World)w, p);
        return p;
    }
    
    public static int MC2MEColor(final int color) {
        switch (color) {
            case 4: {
                return 0;
            }
            case 0: {
                return 1;
            }
            case 15: {
                return 2;
            }
            case 3: {
                return 3;
            }
            case 1: {
                return 4;
            }
            case 11: {
                return 5;
            }
            case 2: {
                return 6;
            }
            default: {
                return -1;
            }
        }
    }
    
    public static int findEmpty(final RegistryNamespaced registry, final int minId, final int maxId) {
        for (int x = minId; x < maxId; ++x) {
            if (registry.func_148754_a(x) == null) {
                return x;
            }
        }
        return -1;
    }
    
    public static int findEmpty(final Object[] l) {
        for (int x = 0; x < l.length; ++x) {
            if (l[x] == null) {
                return x;
            }
        }
        return -1;
    }
    
    @Nullable
    public static <T> T pickRandom(final Collection<T> outs) {
        if (outs.isEmpty()) {
            return null;
        }
        final int index = Platform.RANDOM_GENERATOR.nextInt(outs.size());
        return (T)Iterables.get((Iterable)outs, index, (Object)null);
    }
    
    public static AEPartLocation rotateAround(final AEPartLocation forward, final AEPartLocation axis) {
        if (axis == AEPartLocation.INTERNAL || forward == AEPartLocation.INTERNAL) {
            return forward;
        }
        Label_0364: {
            switch (forward) {
                case DOWN: {
                    switch (axis) {
                        case DOWN: {
                            return forward;
                        }
                        case UP: {
                            return forward;
                        }
                        case NORTH: {
                            return AEPartLocation.EAST;
                        }
                        case SOUTH: {
                            return AEPartLocation.WEST;
                        }
                        case EAST: {
                            return AEPartLocation.NORTH;
                        }
                        case WEST: {
                            return AEPartLocation.SOUTH;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
                case UP: {
                    switch (axis) {
                        case NORTH: {
                            return AEPartLocation.WEST;
                        }
                        case SOUTH: {
                            return AEPartLocation.EAST;
                        }
                        case EAST: {
                            return AEPartLocation.SOUTH;
                        }
                        case WEST: {
                            return AEPartLocation.NORTH;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
                case NORTH: {
                    switch (axis) {
                        case UP: {
                            return AEPartLocation.WEST;
                        }
                        case DOWN: {
                            return AEPartLocation.EAST;
                        }
                        case EAST: {
                            return AEPartLocation.UP;
                        }
                        case WEST: {
                            return AEPartLocation.DOWN;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
                case SOUTH: {
                    switch (axis) {
                        case UP: {
                            return AEPartLocation.EAST;
                        }
                        case DOWN: {
                            return AEPartLocation.WEST;
                        }
                        case EAST: {
                            return AEPartLocation.DOWN;
                        }
                        case WEST: {
                            return AEPartLocation.UP;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
                case EAST: {
                    switch (axis) {
                        case UP: {
                            return AEPartLocation.NORTH;
                        }
                        case DOWN: {
                            return AEPartLocation.SOUTH;
                        }
                        case NORTH: {
                            return AEPartLocation.UP;
                        }
                        case SOUTH: {
                            return AEPartLocation.DOWN;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
                case WEST: {
                    switch (axis) {
                        case UP: {
                            return AEPartLocation.SOUTH;
                        }
                        case DOWN: {
                            return AEPartLocation.NORTH;
                        }
                        case NORTH: {
                            return AEPartLocation.DOWN;
                        }
                        case SOUTH: {
                            return AEPartLocation.UP;
                        }
                        default: {
                            break Label_0364;
                        }
                    }
                    break;
                }
            }
        }
        return forward;
    }
    
    public static EnumFacing rotateAround(final EnumFacing forward, final EnumFacing axis) {
        Label_0356: {
            switch (forward) {
                case DOWN: {
                    switch (axis) {
                        case DOWN: {
                            return forward;
                        }
                        case UP: {
                            return forward;
                        }
                        case NORTH: {
                            return EnumFacing.EAST;
                        }
                        case SOUTH: {
                            return EnumFacing.WEST;
                        }
                        case EAST: {
                            return EnumFacing.NORTH;
                        }
                        case WEST: {
                            return EnumFacing.SOUTH;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
                case UP: {
                    switch (axis) {
                        case NORTH: {
                            return EnumFacing.WEST;
                        }
                        case SOUTH: {
                            return EnumFacing.EAST;
                        }
                        case EAST: {
                            return EnumFacing.SOUTH;
                        }
                        case WEST: {
                            return EnumFacing.NORTH;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
                case NORTH: {
                    switch (axis) {
                        case UP: {
                            return EnumFacing.WEST;
                        }
                        case DOWN: {
                            return EnumFacing.EAST;
                        }
                        case EAST: {
                            return EnumFacing.UP;
                        }
                        case WEST: {
                            return EnumFacing.DOWN;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
                case SOUTH: {
                    switch (axis) {
                        case UP: {
                            return EnumFacing.EAST;
                        }
                        case DOWN: {
                            return EnumFacing.WEST;
                        }
                        case EAST: {
                            return EnumFacing.DOWN;
                        }
                        case WEST: {
                            return EnumFacing.UP;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
                case EAST: {
                    switch (axis) {
                        case UP: {
                            return EnumFacing.NORTH;
                        }
                        case DOWN: {
                            return EnumFacing.SOUTH;
                        }
                        case NORTH: {
                            return EnumFacing.UP;
                        }
                        case SOUTH: {
                            return EnumFacing.DOWN;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
                case WEST: {
                    switch (axis) {
                        case UP: {
                            return EnumFacing.SOUTH;
                        }
                        case DOWN: {
                            return EnumFacing.NORTH;
                        }
                        case NORTH: {
                            return EnumFacing.DOWN;
                        }
                        case SOUTH: {
                            return EnumFacing.UP;
                        }
                        default: {
                            break Label_0356;
                        }
                    }
                    break;
                }
            }
        }
        return forward;
    }
    
    @SideOnly(Side.CLIENT)
    public static String gui_localize(final String string) {
        return I18n.func_74838_a(string);
    }
    
    public static LookDirection getPlayerRay(final EntityPlayer playerIn, final float eyeOffset) {
        double reachDistance = 5.0;
        final double x = playerIn.field_70169_q + (playerIn.field_70165_t - playerIn.field_70169_q);
        final double y = playerIn.field_70167_r + (playerIn.field_70163_u - playerIn.field_70167_r) + playerIn.func_70047_e();
        final double z = playerIn.field_70166_s + (playerIn.field_70161_v - playerIn.field_70166_s);
        final float playerPitch = playerIn.field_70127_C + (playerIn.field_70125_A - playerIn.field_70127_C);
        final float playerYaw = playerIn.field_70126_B + (playerIn.field_70177_z - playerIn.field_70126_B);
        final float yawRayX = MathHelper.func_76126_a(-playerYaw * 0.017453292f - 3.1415927f);
        final float yawRayZ = MathHelper.func_76134_b(-playerYaw * 0.017453292f - 3.1415927f);
        final float pitchMultiplier = -MathHelper.func_76134_b(-playerPitch * 0.017453292f);
        final float eyeRayY = MathHelper.func_76126_a(-playerPitch * 0.017453292f);
        final float eyeRayX = yawRayX * pitchMultiplier;
        final float eyeRayZ = yawRayZ * pitchMultiplier;
        if (playerIn instanceof EntityPlayerMP) {
            reachDistance = ((EntityPlayerMP)playerIn).field_71134_c.getBlockReachDistance();
        }
        final Vec3d from = new Vec3d(x, y, z);
        final Vec3d to = from.func_72441_c(eyeRayX * reachDistance, eyeRayY * reachDistance, eyeRayZ * reachDistance);
        return new LookDirection(from, to);
    }
    
    public static RayTraceResult rayTrace(final EntityPlayer p, final boolean hitBlocks, final boolean hitEntities) {
        final World w = p.func_130014_f_();
        final float f = 1.0f;
        float f2 = p.field_70127_C + (p.field_70125_A - p.field_70127_C) * 1.0f;
        final float f3 = p.field_70126_B + (p.field_70177_z - p.field_70126_B) * 1.0f;
        final double d0 = p.field_70169_q + (p.field_70165_t - p.field_70169_q) * 1.0;
        final double d2 = p.field_70167_r + (p.field_70163_u - p.field_70167_r) * 1.0 + 1.62 - p.func_70033_W();
        final double d3 = p.field_70166_s + (p.field_70161_v - p.field_70166_s) * 1.0;
        final Vec3d vec3 = new Vec3d(d0, d2, d3);
        final float f4 = MathHelper.func_76134_b(-f3 * 0.017453292f - 3.1415927f);
        final float f5 = MathHelper.func_76126_a(-f3 * 0.017453292f - 3.1415927f);
        final float f6 = -MathHelper.func_76134_b(-f2 * 0.017453292f);
        final float f7 = MathHelper.func_76126_a(-f2 * 0.017453292f);
        final float f8 = f5 * f6;
        final float f9 = f4 * f6;
        final double d4 = 32.0;
        final Vec3d vec4 = vec3.func_72441_c(f8 * 32.0, f7 * 32.0, f9 * 32.0);
        final AxisAlignedBB bb = new AxisAlignedBB(Math.min(vec3.field_72450_a, vec4.field_72450_a), Math.min(vec3.field_72448_b, vec4.field_72448_b), Math.min(vec3.field_72449_c, vec4.field_72449_c), Math.max(vec3.field_72450_a, vec4.field_72450_a), Math.max(vec3.field_72448_b, vec4.field_72448_b), Math.max(vec3.field_72449_c, vec4.field_72449_c)).func_72314_b(16.0, 16.0, 16.0);
        Entity entity = null;
        double closest = 9999999.0;
        if (hitEntities) {
            final List list = w.func_72839_b((Entity)p, bb);
            for (int l = 0; l < list.size(); ++l) {
                final Entity entity2 = list.get(l);
                if (!entity2.field_70128_L && entity2 != p && !(entity2 instanceof EntityItem) && entity2.func_70089_S()) {
                    if (!entity2.func_184215_y((Entity)p)) {
                        f2 = 0.3f;
                        final AxisAlignedBB boundingBox = entity2.func_174813_aQ().func_72314_b((double)f2, (double)f2, (double)f2);
                        final RayTraceResult RayTraceResult = boundingBox.func_72327_a(vec3, vec4);
                        if (RayTraceResult != null) {
                            final double nd = vec3.func_72436_e(RayTraceResult.field_72307_f);
                            if (nd < closest) {
                                entity = entity2;
                                closest = nd;
                            }
                        }
                    }
                }
            }
        }
        RayTraceResult pos = null;
        Vec3d vec5 = null;
        if (hitBlocks) {
            vec5 = new Vec3d(d0, d2, d3);
            pos = w.func_72901_a(vec3, vec4, true);
        }
        if (entity != null && pos != null && pos.field_72307_f.func_72436_e(vec5) > closest) {
            pos = new RayTraceResult(entity);
        }
        else if (entity != null && pos == null) {
            pos = new RayTraceResult(entity);
        }
        return pos;
    }
    
    public static <T extends IAEStack<T>> T poweredExtraction(final IEnergySource energy, final IMEInventory<T> cell, final T request, final IActionSource src) {
        return poweredExtraction(energy, cell, request, src, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T poweredExtraction(final IEnergySource energy, final IMEInventory<T> cell, final T request, final IActionSource src, final Actionable mode) {
        Preconditions.checkNotNull((Object)energy);
        Preconditions.checkNotNull((Object)cell);
        Preconditions.checkNotNull((Object)request);
        Preconditions.checkNotNull((Object)src);
        Preconditions.checkNotNull((Object)mode);
        final T possible = cell.extractItems(request.copy(), Actionable.SIMULATE, src);
        long retrieved = 0L;
        if (possible != null) {
            retrieved = possible.getStackSize();
        }
        final double energyFactor = Math.max(1.0, cell.getChannel().transferFactor());
        final double availablePower = energy.extractAEPower(retrieved / energyFactor, Actionable.SIMULATE, PowerMultiplier.CONFIG);
        final long itemToExtract = Math.min((long)(availablePower * energyFactor + 0.9), retrieved);
        if (itemToExtract <= 0L) {
            return null;
        }
        if (mode == Actionable.MODULATE) {
            energy.extractAEPower(retrieved / energyFactor, Actionable.MODULATE, PowerMultiplier.CONFIG);
            possible.setStackSize(itemToExtract);
            final T ret = cell.extractItems(possible, Actionable.MODULATE, src);
            if (ret != null) {
                src.player().ifPresent(player -> Stats.ItemsExtracted.addToPlayer(player, (int)ret.getStackSize()));
            }
            return ret;
        }
        return possible.setStackSize(itemToExtract);
    }
    
    public static <T extends IAEStack<T>> T poweredInsert(final IEnergySource energy, final IMEInventory<T> cell, final T input, final IActionSource src) {
        return poweredInsert(energy, cell, input, src, Actionable.MODULATE);
    }
    
    public static <T extends IAEStack<T>> T poweredInsert(final IEnergySource energy, final IMEInventory<T> cell, final T input, final IActionSource src, final Actionable mode) {
        Preconditions.checkNotNull((Object)energy);
        Preconditions.checkNotNull((Object)cell);
        Preconditions.checkNotNull((Object)input);
        Preconditions.checkNotNull((Object)src);
        Preconditions.checkNotNull((Object)mode);
        final T possible = cell.injectItems(input.copy(), Actionable.SIMULATE, src);
        long stored = input.getStackSize();
        if (possible != null) {
            stored -= possible.getStackSize();
        }
        final double energyFactor = Math.max(1.0, cell.getChannel().transferFactor());
        final double availablePower = energy.extractAEPower(stored / energyFactor, Actionable.SIMULATE, PowerMultiplier.CONFIG);
        final long itemToAdd = Math.min((long)(availablePower * energyFactor + 0.9), stored);
        if (itemToAdd <= 0L) {
            return input;
        }
        if (mode != Actionable.MODULATE) {
            final T ret = ((IAEStack<IAEStack<T>>)input).copy().setStackSize(input.getStackSize() - itemToAdd);
            return (T)((ret != null && ret.getStackSize() > 0L) ? ret : null);
        }
        energy.extractAEPower(stored / energyFactor, Actionable.MODULATE, PowerMultiplier.CONFIG);
        if (itemToAdd < input.getStackSize()) {
            final long original = input.getStackSize();
            final T split = input.copy();
            split.decStackSize(itemToAdd);
            input.setStackSize(itemToAdd);
            split.add(cell.injectItems(input, Actionable.MODULATE, src));
            src.player().ifPresent(player -> {
                final long diff = original - split.getStackSize();
                Stats.ItemsInserted.addToPlayer(player, (int)diff);
                return;
            });
            return split;
        }
        final T ret = cell.injectItems(input, Actionable.MODULATE, src);
        src.player().ifPresent(player -> {
            final long diff2 = (ret == null) ? input.getStackSize() : (input.getStackSize() - ret.getStackSize());
            Stats.ItemsInserted.addToPlayer(player, (int)diff2);
            return;
        });
        return ret;
    }
    
    public static void postChanges(final IStorageGrid gs, final ItemStack removed, final ItemStack added, final IActionSource src) {
        for (final IStorageChannel<?> chan : AEApi.instance().storage().storageChannels()) {
            final IItemList<?> myChanges = chan.createList();
            if (!removed.func_190926_b()) {
                final IMEInventory myInv = AEApi.instance().registries().cell().getCellInventory(removed, null, chan);
                if (myInv != null) {
                    myInv.getAvailableItems(myChanges);
                    for (final IAEStack is : myChanges) {
                        is.setStackSize(-is.getStackSize());
                    }
                }
            }
            if (!added.func_190926_b()) {
                final IMEInventory myInv = AEApi.instance().registries().cell().getCellInventory(added, null, chan);
                if (myInv != null) {
                    myInv.getAvailableItems(myChanges);
                }
            }
            gs.postAlterationOfStoredItems(chan, (Iterable<? extends IAEStack<?>>)myChanges, src);
        }
    }
    
    public static <T extends IAEStack<T>> void postListChanges(final IItemList<T> before, final IItemList<T> after, final IMEMonitorHandlerReceiver<T> meMonitorPassthrough, final IActionSource source) {
        final List<T> changes = new ArrayList<T>();
        for (final T is : before) {
            is.setStackSize(-is.getStackSize());
        }
        for (final T is : after) {
            before.add(is);
        }
        for (final T is : before) {
            if (is.getStackSize() != 0L) {
                changes.add(is);
            }
        }
        if (!changes.isEmpty()) {
            meMonitorPassthrough.postChange(null, changes, source);
        }
    }
    
    public static boolean securityCheck(final GridNode a, final GridNode b) {
        if (a.getLastSecurityKey() == -1L && b.getLastSecurityKey() == -1L) {
            return true;
        }
        if (a.getLastSecurityKey() == b.getLastSecurityKey()) {
            return true;
        }
        final boolean a_isSecure = isPowered(a.getGrid()) && a.getLastSecurityKey() != -1L;
        final boolean b_isSecure = isPowered(b.getGrid()) && b.getLastSecurityKey() != -1L;
        if (AEConfig.instance().isFeatureEnabled(AEFeature.LOG_SECURITY_AUDITS)) {
            final String locationA = a.getGridBlock().isWorldAccessible() ? a.getGridBlock().getLocation().toString() : "notInWorld";
            final String locationB = b.getGridBlock().isWorldAccessible() ? b.getGridBlock().getLocation().toString() : "notInWorld";
            AELog.info("Audit: Node A [isSecure=%b, key=%d, playerID=%d, location={%s}] vs Node B[isSecure=%b, key=%d, playerID=%d, location={%s}]", a_isSecure, a.getLastSecurityKey(), a.getPlayerID(), locationA, b_isSecure, b.getLastSecurityKey(), b.getPlayerID(), locationB);
        }
        if (a_isSecure && b_isSecure) {
            return false;
        }
        if (!a_isSecure && b_isSecure) {
            return checkPlayerPermissions(b.getGrid(), a.getPlayerID());
        }
        return !a_isSecure || b_isSecure || checkPlayerPermissions(a.getGrid(), b.getPlayerID());
    }
    
    private static boolean isPowered(final IGrid grid) {
        if (grid == null) {
            return false;
        }
        final IEnergyGrid eg = grid.getCache(IEnergyGrid.class);
        return eg.isNetworkPowered();
    }
    
    private static boolean checkPlayerPermissions(final IGrid grid, final int playerID) {
        if (grid == null) {
            return true;
        }
        final ISecurityGrid gs = grid.getCache(ISecurityGrid.class);
        return gs == null || !gs.isAvailable() || gs.hasPermission(playerID, SecurityPermissions.BUILD);
    }
    
    public static void configurePlayer(final EntityPlayer player, final AEPartLocation side, final TileEntity tile) {
        float pitch = 0.0f;
        float yaw = 0.0f;
        switch (side) {
            case DOWN: {
                pitch = 90.0f;
                break;
            }
            case EAST: {
                yaw = -90.0f;
                break;
            }
            case NORTH: {
                yaw = 180.0f;
                break;
            }
            case SOUTH: {
                yaw = 0.0f;
            }
            case UP: {
                pitch = 90.0f;
                break;
            }
            case WEST: {
                yaw = 90.0f;
                break;
            }
        }
        player.field_70165_t = tile.func_174877_v().func_177958_n() + 0.5;
        player.field_70163_u = tile.func_174877_v().func_177956_o() + 0.5;
        player.field_70161_v = tile.func_174877_v().func_177952_p() + 0.5;
        final float field_70125_A = pitch;
        player.field_70726_aT = field_70125_A;
        player.field_70727_aS = field_70125_A;
        player.field_70125_A = field_70125_A;
        final float field_70177_z = yaw;
        player.field_71109_bG = field_70177_z;
        player.field_71107_bF = field_70177_z;
        player.field_70177_z = field_70177_z;
    }
    
    public static boolean canAccess(final AENetworkProxy gridProxy, final IActionSource src) {
        try {
            if (src.player().isPresent()) {
                return gridProxy.getSecurity().hasPermission(src.player().get(), SecurityPermissions.BUILD);
            }
            if (!src.machine().isPresent()) {
                return false;
            }
            final IActionHost te = src.machine().get();
            final IGridNode n = te.getActionableNode();
            if (n == null) {
                return false;
            }
            final int playerID = n.getPlayerID();
            return gridProxy.getSecurity().hasPermission(playerID, SecurityPermissions.BUILD);
        }
        catch (final GridAccessException gae) {
            return false;
        }
    }
    
    public static ItemStack extractItemsByRecipe(final IEnergySource energySrc, final IActionSource mySrc, final IMEMonitor<IAEItemStack> src, final World w, final IRecipe r, final ItemStack output, final InventoryCrafting ci, final ItemStack providedTemplate, final int slot, final IItemList<IAEItemStack> items, final Actionable realForFake, final IPartitionList<IAEItemStack> filter) {
        if (energySrc.extractAEPower(1.0, Actionable.SIMULATE, PowerMultiplier.CONFIG) > 0.9) {
            if (providedTemplate == null) {
                return ItemStack.field_190927_a;
            }
            final AEItemStack ae_req = AEItemStack.fromItemStack(providedTemplate);
            ae_req.setStackSize(1L);
            if (filter == null || filter.isListed(ae_req)) {
                final IAEItemStack ae_ext = src.extractItems(ae_req, realForFake, mySrc);
                if (ae_ext != null) {
                    final ItemStack extracted = ae_ext.createItemStack();
                    if (!extracted.func_190926_b()) {
                        energySrc.extractAEPower(1.0, realForFake, PowerMultiplier.CONFIG);
                        return extracted;
                    }
                }
            }
            final boolean checkFuzzy = ae_req.getOre().isPresent() || providedTemplate.func_77952_i() == 32767 || providedTemplate.func_77942_o() || providedTemplate.func_77984_f();
            if (items != null && checkFuzzy) {
                for (final IAEItemStack x : items) {
                    final ItemStack sh = x.getDefinition();
                    if ((itemComparisons().isEqualItemType(providedTemplate, sh) || ae_req.sameOre(x)) && !ItemStack.func_179545_c(sh, output)) {
                        final ItemStack cp = sh.func_77946_l();
                        cp.func_190920_e(1);
                        ci.func_70299_a(slot, cp);
                        if (r.func_77569_a(ci, w) && ItemStack.func_179545_c(r.func_77572_b(ci), output)) {
                            final IAEItemStack ax = x.copy();
                            ax.setStackSize(1L);
                            if (filter == null || filter.isListed(ax)) {
                                final IAEItemStack ex = src.extractItems(ax, realForFake, mySrc);
                                if (ex != null) {
                                    energySrc.extractAEPower(1.0, realForFake, PowerMultiplier.CONFIG);
                                    return ex.createItemStack();
                                }
                            }
                        }
                        ci.func_70299_a(slot, providedTemplate);
                    }
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public static ItemStack getContainerItem(final ItemStack stackInSlot) {
        if (stackInSlot == null) {
            return ItemStack.field_190927_a;
        }
        final Item i = stackInSlot.func_77973_b();
        if (i != null && i.hasContainerItem(stackInSlot)) {
            ItemStack ci = i.getContainerItem(stackInSlot.func_77946_l());
            if (!ci.func_190926_b() && ci.func_77984_f() && ci.func_77952_i() == ci.func_77958_k()) {
                ci = ItemStack.field_190927_a;
            }
            return ci;
        }
        if (stackInSlot.func_190916_E() > 1) {
            stackInSlot.func_190920_e(stackInSlot.func_190916_E() - 1);
            return stackInSlot;
        }
        return ItemStack.field_190927_a;
    }
    
    public static void notifyBlocksOfNeighbors(final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            TickHandler.INSTANCE.addCallable(world, new BlockUpdate(pos));
        }
    }
    
    public static boolean canRepair(final AEFeature type, final ItemStack a, final ItemStack b) {
        if (b.func_190926_b() || a.func_190926_b()) {
            return false;
        }
        if (type == AEFeature.CERTUS_QUARTZ_TOOLS) {
            final IItemDefinition certusQuartzCrystal = AEApi.instance().definitions().materials().certusQuartzCrystal();
            return certusQuartzCrystal.isSameAs(b);
        }
        return type == AEFeature.NETHER_QUARTZ_TOOLS && Items.field_151128_bU == b.func_77973_b();
    }
    
    public static List<ItemStack> findPreferred(final ItemStack[] is) {
        final IParts parts = AEApi.instance().definitions().parts();
        for (final ItemStack stack : is) {
            if (parts.cableGlass().sameAs(AEColor.TRANSPARENT, stack)) {
                return Collections.singletonList(stack);
            }
            if (parts.cableCovered().sameAs(AEColor.TRANSPARENT, stack)) {
                return Collections.singletonList(stack);
            }
            if (parts.cableSmart().sameAs(AEColor.TRANSPARENT, stack)) {
                return Collections.singletonList(stack);
            }
            if (parts.cableDenseSmart().sameAs(AEColor.TRANSPARENT, stack)) {
                return Collections.singletonList(stack);
            }
        }
        return Lists.newArrayList((Object[])is);
    }
    
    public static void sendChunk(final Chunk c, final int verticalBits) {
        try {
            final WorldServer ws = (WorldServer)c.func_177412_p();
            final PlayerChunkMap pm = ws.func_184164_w();
            final PlayerChunkMapEntry playerInstance = pm.func_187301_b(c.field_76635_g, c.field_76647_h);
            if (playerInstance != null) {
                playerInstance.func_187267_a((Packet)new SPacketChunkData(c, verticalBits));
            }
        }
        catch (final Throwable t) {
            AELog.debug(t);
        }
    }
    
    public static float getEyeOffset(final EntityPlayer player) {
        assert player.field_70170_p.field_72995_K : "Valid only on client";
        return (float)(player.field_70163_u + player.func_70047_e() - player.getDefaultEyeHeight());
    }
    
    public static boolean isRecipePrioritized(final ItemStack what) {
        final IMaterials materials = AEApi.instance().definitions().materials();
        boolean isPurified = materials.purifiedCertusQuartzCrystal().isSameAs(what);
        isPurified |= materials.purifiedFluixCrystal().isSameAs(what);
        isPurified |= materials.purifiedNetherQuartzCrystal().isSameAs(what);
        return isPurified;
    }
    
    static {
        AIR_BLOCK = Blocks.field_150350_a;
        CLIENT_INSTALL = FMLCommonHandler.instance().getSide().isClient();
        RANDOM_GENERATOR = new Random();
        FAKE_PLAYERS = new WeakHashMap<World, EntityPlayer>();
        ITEM_COMPARISON_HELPER = new ItemComparisonHelper();
        P2P_HELPER = new P2PHelper();
    }
}
