// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.command;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraft.inventory.IContainerListener;
import com.brandon3055.brandonscore.inventory.ContainerPlayerAccess;
import java.io.IOException;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.FileOutputStream;
import org.apache.commons.io.IOUtils;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.FileInputStream;
import net.minecraft.world.World;
import com.google.common.base.Charsets;
import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.command.PlayerNotFoundException;
import java.io.File;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.utils.InventoryUtils;
import net.minecraft.entity.EntityList;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.eventhandler.IEventListener;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import java.util.Iterator;
import java.util.function.Function;
import java.util.Comparator;
import net.minecraftforge.common.MinecraftForge;
import java.lang.reflect.Method;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import com.brandon3055.brandonscore.lib.PairKV;
import java.util.Map;
import java.util.HashMap;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import com.brandon3055.brandonscore.network.PacketDispatcher;
import com.brandon3055.brandonscore.handlers.BCEventHandler;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.ChunkProviderServer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketChunkData;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.WorldServer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraft.nbt.NBTBase;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import com.brandon3055.brandonscore.handlers.HandHelper;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.server.management.PlayerProfileCache;
import net.minecraft.block.Block;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import codechicken.lib.reflect.ObfMapping;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import java.util.Random;
import net.minecraft.command.CommandBase;

public class BCUtilCommands extends CommandBase
{
    private static Random rand;
    
    public String func_71517_b() {
        return "bcore_util";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/bcore_util help";
    }
    
    public int func_82362_a() {
        return 3;
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0) {
            this.help(sender);
            return;
        }
        try {
            final String function = args[0];
            if (function.equals("nbt")) {
                this.functionNBT(server, sender, args);
            }
            else if (function.equals("regenchunk")) {
                this.regenChunk(server, sender, args);
            }
            else if (function.equals("noclip")) {
                this.toggleNoClip(server, sender, args);
            }
            else if (function.equals("uuid")) {
                this.getUUID(server, sender, args);
            }
            else if (function.equals("player_access")) {
                this.playerAccess(server, sender, args);
            }
            else if (function.equals("dump_event_listeners")) {
                dumpEventListeners(sender);
            }
            else if (!function.equals("light") || ObfMapping.obfuscated) {
                if (function.equals("eggify")) {
                    this.eggify(server, sender, args);
                }
                else if (function.equals("pingblock")) {
                    this.pingBlock(server, sender, args);
                }
                else {
                    this.help(sender);
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new CommandException(e.getMessage(), new Object[0]);
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 2 && args[0].equals("player_access")) {
            final PlayerProfileCache cache = server.func_152358_ax();
            final List<String> list = new ArrayList<String>();
            list.add("list");
            list.addAll(Lists.newArrayList((Object[])cache.func_152654_a()));
            return func_175762_a(args, (Collection)list);
        }
        if (args.length == 2 && args[0].equals("pingblock")) {
            return func_175762_a(args, (Collection)Block.field_149771_c.func_148742_b());
        }
        return func_71530_a(args, new String[] { "nbt", "regenchunk", "noclip", "uuid", "player_access", "dump_event_listeners", "eggify", "pingblock" });
    }
    
    private void help(final ICommandSender sender) {
        ChatHelper.message(sender, "The following are a list of Brandon's Core Utility Commands", new Style().func_150238_a(TextFormatting.AQUA).func_150228_d(Boolean.valueOf(true)));
        ChatHelper.message(sender, "/bcore_util nbt", TextFormatting.BLUE);
        ChatHelper.message(sender, "-Prints the NBT tag of the stack you are holding to chat and to the console.", TextFormatting.GRAY);
        ChatHelper.message(sender, "/bcore_util regenchunk [radius]", TextFormatting.BLUE);
        ChatHelper.message(sender, "-Regenerates the chunk(s) at your position.", TextFormatting.GRAY);
        ChatHelper.message(sender, "/bcore_util noclip", TextFormatting.BLUE);
        ChatHelper.message(sender, "-Toggles noclip allowing you to fly through blocks as if in spectator mode... Or fall into the void if you dont have flight", TextFormatting.GRAY);
    }
    
    private void functionNBT(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
        final ItemStack stack = HandHelper.getMainFirst(player);
        if (stack.func_190926_b()) {
            throw new CommandException("You are not holding an item!", new Object[0]);
        }
        if (!stack.func_77942_o()) {
            throw new CommandException("That stack has no NBT tag!", new Object[0]);
        }
        final NBTTagCompound compound = stack.func_77978_p();
        LogHelperBC.logNBT(compound);
        final StringBuilder builder = new StringBuilder();
        LogHelperBC.buildNBT(builder, (NBTBase)compound, "", "Tag", false);
        final String[] lines = builder.toString().split("\n");
        DataUtils.forEach(lines, s -> ChatHelper.message(sender, s, TextFormatting.GOLD));
    }
    
    private void regenChunk(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        int rad = 0;
        if (args.length > 1) {
            rad = func_175755_a(args[1]);
        }
        LogHelperBC.dev(rad);
        for (int xOffset = -rad; xOffset <= rad; ++xOffset) {
            for (int yOffset = -rad; yOffset <= rad; ++yOffset) {
                final WorldServer world = (WorldServer)sender.func_130014_f_();
                final EntityPlayer player = (EntityPlayer)func_71521_c(sender);
                final int chunkX = player.field_70176_ah + xOffset;
                final int chunkZ = player.field_70164_aj + yOffset;
                final Chunk oldChunk = world.func_72964_e(chunkX, chunkZ);
                final ChunkProviderServer chunkProviderServer = world.func_72863_F();
                final IChunkGenerator chunkGenerate = chunkProviderServer.field_186029_c;
                final Chunk newChunk = chunkGenerate.func_185932_a(chunkX, chunkZ);
                for (int x = 0; x < 16; ++x) {
                    for (int z = 0; z < 16; ++z) {
                        for (int y = 0; y < world.func_72800_K(); ++y) {
                            final BlockPos chunkPos = new BlockPos(x, y, z);
                            final BlockPos absPos = new BlockPos(x + chunkX * 16, y, z + chunkZ * 16);
                            final IBlockState newState = newChunk.func_177435_g(chunkPos);
                            world.func_175656_a(absPos, newState);
                            final TileEntity tileEntity = newChunk.func_177424_a(chunkPos, Chunk.EnumCreateEntityType.IMMEDIATE);
                            if (tileEntity != null) {
                                world.func_175690_a(absPos, tileEntity);
                            }
                        }
                    }
                }
                oldChunk.func_177446_d(false);
                oldChunk.func_186030_a((IChunkProvider)chunkProviderServer, chunkGenerate);
                final PlayerChunkMap playerChunkMap = world.func_184164_w();
                if (playerChunkMap == null) {
                    return;
                }
                oldChunk.func_177427_f(true);
                oldChunk.func_76603_b();
                final PlayerChunkMapEntry watcher = playerChunkMap.func_187301_b(oldChunk.field_76635_g, oldChunk.field_76647_h);
                if (watcher != null) {
                    watcher.func_187267_a((Packet)new SPacketChunkData(oldChunk, 65535));
                }
            }
        }
    }
    
    private void toggleNoClip(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final String name = sender.func_70005_c_();
        final EntityPlayerMP player = func_71521_c(sender);
        final boolean enabled = BCEventHandler.noClipPlayers.contains(name);
        if (enabled) {
            BCEventHandler.noClipPlayers.remove(name);
            PacketDispatcher.sendNoClip(player, false);
            sender.func_145747_a((ITextComponent)new TextComponentString("NoClip Disabled!"));
        }
        else {
            BCEventHandler.noClipPlayers.add(name);
            PacketDispatcher.sendNoClip(player, true);
            sender.func_145747_a((ITextComponent)new TextComponentString("NoClip Enabled!"));
        }
    }
    
    private void getUUID(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        EntityPlayerMP player = func_71521_c(sender);
        if (args.length == 2) {
            player = func_184888_a(server, sender, args[1]);
        }
        final TextComponentString comp = new TextComponentString(player.func_70005_c_() + "'s UUID: " + TextFormatting.UNDERLINE + player.func_110124_au());
        final Style style = new Style();
        style.func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, player.func_110124_au().toString()));
        style.func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("Click to get text")));
        comp.func_150255_a(style);
        sender.func_145747_a((ITextComponent)comp);
    }
    
    public static void dumpEventListeners(final ICommandSender sender) throws CommandException {
        final Map<String, Map<Class<?>, List<PairKV<EventPriority, Method>>>> eventListenerMap = new HashMap<String, Map<Class<?>, List<PairKV<EventPriority, Method>>>>();
        dumpBus("EVENT_BUS", MinecraftForge.EVENT_BUS, eventListenerMap);
        dumpBus("ORE_GEN_BUS", MinecraftForge.ORE_GEN_BUS, eventListenerMap);
        dumpBus("TERRAIN_GEN_BUS", MinecraftForge.TERRAIN_GEN_BUS, eventListenerMap);
        final StringBuilder builder = new StringBuilder("\n");
        for (final String bus : eventListenerMap.keySet()) {
            builder.append("Dumping listeners for bus: ").append(bus).append("\n");
            final Map<Class<?>, List<PairKV<EventPriority, Method>>> busListeners = eventListenerMap.get(bus);
            final List<Class<?>> sortedClasses = Lists.newArrayList((Iterable)busListeners.keySet());
            sortedClasses.sort(Comparator.comparing((Function<? super Class<?>, ? extends Comparable>)Class::getName));
            for (final Class<?> eventClass : sortedClasses) {
                final List<PairKV<EventPriority, Method>> listenerList = busListeners.get(eventClass);
                listenerList.sort(Comparator.comparingInt(value -> value.getKey().ordinal()));
                builder.append("    Handlers for event: ").append(eventClass).append("\n");
                for (final PairKV<EventPriority, Method> listener : listenerList) {
                    final Method m = listener.getValue();
                    builder.append("        ").append(listener.getKey()).append(" ").append(m.getDeclaringClass().getName()).append(" ").append(m.getName()).append("(").append(separateWithCommas(m.getParameterTypes())).append(")\n");
                }
                builder.append("\n");
            }
        }
        LogHelperBC.info((Object)builder.toString());
        for (final String s : builder.toString().split("\n")) {
            sender.func_145747_a((ITextComponent)new TextComponentString(s));
        }
    }
    
    private static String separateWithCommas(final Class<?>[] types) {
        final StringBuilder sb = new StringBuilder();
        for (int j = 0; j < types.length; ++j) {
            sb.append(types[j].getTypeName());
            if (j < types.length - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }
    
    private static void dumpBus(final String name, final EventBus bus, final Map<String, Map<Class<?>, List<PairKV<EventPriority, Method>>>> baseMap) throws CommandException {
        final Map<Class<?>, List<PairKV<EventPriority, Method>>> map = baseMap.computeIfAbsent(name, eventBus -> new HashMap());
        try {
            final ConcurrentHashMap<Object, ArrayList<IEventListener>> listeners = (ConcurrentHashMap<Object, ArrayList<IEventListener>>)ReflectionHelper.getPrivateValue((Class)EventBus.class, (Object)bus, new String[] { "listeners" });
            for (final Object obj : listeners.keySet()) {
                for (final Method method : obj.getClass().getMethods()) {
                    final SubscribeEvent anno;
                    if ((anno = method.getAnnotation(SubscribeEvent.class)) != null) {
                        for (final Class<?> parameter : method.getParameterTypes()) {
                            if (Event.class.isAssignableFrom(parameter)) {
                                map.computeIfAbsent(parameter, aClass -> new ArrayList()).add((Object)new PairKV(anno.priority(), method));
                            }
                        }
                    }
                }
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new CommandException(e.getMessage(), new Object[0]);
        }
    }
    
    private void eggify(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = func_71521_c(sender);
        final Entity entity = this.traceEntity((EntityPlayer)player);
        if (entity == null) {
            player.func_145747_a((ITextComponent)new TextComponentString("You must be looking at an entity!"));
            return;
        }
        final ItemStack spawnEgg = new ItemStack(Items.field_151063_bx);
        final NBTTagCompound data = entity.func_189511_e(new NBTTagCompound());
        data.func_74778_a("id", String.valueOf(EntityList.func_191301_a(entity)));
        spawnEgg.func_77983_a("EntityTag", (NBTBase)data);
        data.func_82580_o("Pos");
        data.func_82580_o("Motion");
        data.func_82580_o("Rotation");
        data.func_82580_o("FallDistance");
        data.func_82580_o("Fire");
        data.func_82580_o("Air");
        data.func_82580_o("OnGround");
        data.func_82580_o("Dimension");
        data.func_82580_o("Invulnerable");
        data.func_82580_o("PortalCooldown");
        data.func_82580_o("UUID");
        data.func_82580_o("UUIDLeast");
        data.func_82580_o("UUIDMost");
        InventoryUtils.givePlayerStack((EntityPlayer)player, spawnEgg);
    }
    
    private void pingBlock(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            throw new WrongUsageException("Usage: /bcore_util pingblock <block> [meta] [rad]", new Object[0]);
        }
        final Block block = CommandBase.func_147180_g(sender, args[1]);
        final int meta = (args.length > 2) ? func_175764_a(args[2], 0, 15) : -1;
        final int range = (args.length > 3) ? func_175764_a(args[3], 3, 128) : 32;
        sender.func_145747_a((ITextComponent)new TextComponentString("Searching for first " + args[1] + " within " + range + " Blocks"));
        final Iterable<BlockPos> positions = BlockPos.func_177980_a(sender.func_180425_c().func_177982_a(-range, -range, -range), sender.func_180425_c().func_177982_a(range, range, range));
        final List<BlockPos> found = new ArrayList<BlockPos>();
        for (final BlockPos pos : positions) {
            final IBlockState state = sender.func_130014_f_().func_180495_p(pos);
            if (state.func_177230_c() == block && (meta == -1 || meta == block.func_176201_c(state))) {
                found.add(pos);
            }
        }
        sender.func_145747_a((ITextComponent)new TextComponentString("Found " + found.size() + " matches"));
        found.forEach(blockPos -> {
            new TextComponentString("Match At " + blockPos);
            final TextComponentString textComponentString;
            sender.func_145747_a((ITextComponent)textComponentString);
        });
    }
    
    @Nullable
    protected Entity traceEntity(final EntityPlayer player) {
        Entity entity = null;
        final List<Entity> list = player.field_70170_p.func_72839_b((Entity)player, player.func_174813_aQ().func_186662_g(20.0));
        double d0 = 0.0;
        final Vec3d start = new Vec3d(player.field_70165_t, player.field_70163_u + player.func_70047_e(), player.field_70161_v);
        final Vec3d look = player.func_70040_Z();
        final Vec3d end = new Vec3d(player.field_70165_t + look.field_72450_a * 20.0, player.field_70163_u + player.func_70047_e() + look.field_72448_b * 20.0, player.field_70161_v + look.field_72449_c * 20.0);
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity2 = list.get(i);
            final AxisAlignedBB axisalignedbb = entity2.func_174813_aQ().func_186662_g(0.2);
            final RayTraceResult raytraceresult = axisalignedbb.func_72327_a(start, end);
            if (raytraceresult != null) {
                final double d2 = start.func_72436_e(raytraceresult.field_72307_f);
                if (d2 < d0 || d0 == 0.0) {
                    entity = entity2;
                    d0 = d2;
                }
            }
        }
        return entity;
    }
    
    private void playerAccess(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            throw new CommandException("Please specify a player or use the list option to view all known players.", new Object[0]);
        }
        String target = args[1];
        final PlayerProfileCache cache = server.func_152358_ax();
        final File playersFolder = new File(server.func_130014_f_().func_72860_G().func_75765_b(), "playerdata");
        final File[] playerArray = playersFolder.listFiles((dir, name) -> name.endsWith(".dat"));
        if (playerArray == null) {
            throw new PlayerNotFoundException("There are no players in the playerdata folder");
        }
        final Map<String, File> playerFiles = new HashMap<String, File>();
        for (final File file : playerArray) {
            playerFiles.put(file.getName().replace(".dat", ""), file);
        }
        final Map<UUID, GameProfile> playerMap = new HashMap<UUID, GameProfile>();
        for (final String stringId : playerFiles.keySet()) {
            try {
                final UUID uuid = UUID.fromString(stringId);
                final GameProfile profile = cache.func_152652_a(uuid);
                playerMap.put(uuid, profile);
            }
            catch (final Throwable e) {
                sender.func_145747_a(new TextComponentString("Detected possible non-playerdata file in playerdata folder: " + playerFiles.get(stringId) + ". Skipping").func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
            }
        }
        if (target.equals("list")) {
            sender.func_145747_a((ITextComponent)new TextComponentString("################## All Known Players ##################"));
            for (final UUID uuid2 : playerMap.keySet()) {
                final GameProfile profile2 = playerMap.get(uuid2);
                boolean online = false;
                for (final EntityPlayer player : server.func_184103_al().func_181057_v()) {
                    if (player.func_146103_bH().getId().equals(uuid2)) {
                        online = true;
                        break;
                    }
                }
                final ITextComponent message = (ITextComponent)new TextComponentString((online ? (TextFormatting.GREEN + "[Online]: ") : (TextFormatting.GRAY + "[Offline]: ")) + profile2.getName());
                final boolean offline = UUID.nameUUIDFromBytes(("OfflinePlayer:" + profile2.getName()).getBytes(Charsets.UTF_8)).equals(uuid2);
                if (offline) {
                    message.func_150257_a(new TextComponentString(" (Offline Account)").func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                }
                final ITextComponent messageHover = new TextComponentString("Last Seen: \n").func_150257_a((ITextComponent)new TextComponentString(TextFormatting.GRAY + "UUID: " + uuid2 + "\n")).func_150257_a((ITextComponent)new TextComponentString(TextFormatting.GOLD + "-Click to access player."));
                final Style msgStyle = new Style();
                msgStyle.func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, "/bcore_util player_access " + uuid2));
                msgStyle.func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, messageHover));
                message.func_150255_a(msgStyle);
                sender.func_145747_a(message);
            }
            return;
        }
        GameProfile profile3 = null;
        if (cache.field_152661_c.containsKey(target)) {
            profile3 = cache.func_152655_a(target);
            target = profile3.getId().toString();
        }
        else {
            try {
                profile3 = cache.func_152652_a(UUID.fromString(target));
            }
            catch (final IllegalArgumentException ex) {}
            if (profile3 == null) {
                throw new CommandException("Could not find the specified player name or uuid!", new Object[0]);
            }
        }
        final EntityPlayerMP playerSender = func_71521_c(sender);
        EntityPlayer targetPlayer = (EntityPlayer)server.func_184103_al().func_177451_a(profile3.getId());
        if (targetPlayer == null) {
            final File playerFile = getPlayerFile(server, target);
            targetPlayer = new OfflinePlayer((EntityPlayer)playerSender, (World)server.func_71218_a(0), profile3, playerFile);
        }
        if (playerSender == targetPlayer) {
            throw new CommandException("This command only works on other players!", new Object[0]);
        }
        openPlayerAccessUI(server, playerSender, targetPlayer);
    }
    
    public static File getPlayerFile(final MinecraftServer server, final String uuid) throws CommandException {
        final File playerFolder = new File(server.func_130014_f_().func_72860_G().func_75765_b(), "playerdata");
        final File[] playerArray = playerFolder.listFiles();
        if (playerArray == null) {
            throw new PlayerNotFoundException("There are no players in the playerdata folder");
        }
        for (final File file : playerArray) {
            if (file.getName().replace(".dat", "").equals(uuid)) {
                return file;
            }
        }
        throw new PlayerNotFoundException("Could not find a data file for the specified player!");
    }
    
    public static NBTTagCompound readPlayerCompound(final File playerData) throws CommandException {
        DataInputStream is = null;
        try {
            is = new DataInputStream(new GZIPInputStream(new FileInputStream(playerData)));
            final NBTTagCompound compound = CompressedStreamTools.func_74794_a(is);
            IOUtils.closeQuietly((InputStream)is);
            return compound;
        }
        catch (final Exception e) {
            e.printStackTrace();
            throw new CommandException(e.toString(), new Object[0]);
        }
        finally {
            IOUtils.closeQuietly((InputStream)is);
        }
    }
    
    public static void writePlayerCompound(final File playerFile, final NBTTagCompound playerCompound) throws IOException {
        DataOutputStream os = null;
        try {
            os = new DataOutputStream(new GZIPOutputStream(new FileOutputStream(playerFile)));
            CompressedStreamTools.func_74800_a(playerCompound, (DataOutput)os);
            IOUtils.closeQuietly((OutputStream)os);
        }
        catch (final Exception e) {
            e.printStackTrace();
            throw new IOException(e);
        }
        finally {
            IOUtils.closeQuietly((OutputStream)os);
        }
    }
    
    public static void openPlayerAccessUI(final MinecraftServer server, final EntityPlayerMP player, final EntityPlayer playerAccess) {
        player.func_71117_bO();
        player.func_71128_l();
        final int windowId = player.field_71139_cq;
        PacketDispatcher.sendOpenPlayerAccessUI(player, windowId);
        PacketDispatcher.sendPlayerAccessUIUpdate(player, playerAccess);
        player.field_71070_bA = new ContainerPlayerAccess((EntityPlayer)player, playerAccess, server);
        player.field_71070_bA.field_75152_c = windowId;
        player.field_71070_bA.func_75132_a((IContainerListener)player);
        MinecraftForge.EVENT_BUS.post((Event)new PlayerContainerEvent.Open((EntityPlayer)player, player.field_71070_bA));
    }
    
    static {
        BCUtilCommands.rand = new Random();
    }
    
    public static class OfflinePlayer extends EntityPlayer
    {
        private final EntityPlayer accessedBy;
        private final File playerFile;
        private NBTTagCompound playerCompound;
        
        public OfflinePlayer(final EntityPlayer accessedBy, final World worldIn, final GameProfile gameProfileIn, final File playerFile) throws CommandException {
            super(worldIn, gameProfileIn);
            this.accessedBy = accessedBy;
            this.playerFile = playerFile;
            this.field_71071_by = new InventoryPlayer(this) {
                public void func_70296_d() {
                    OfflinePlayer.this.saveOfflinePlayer();
                }
                
                public void func_174888_l() {
                    super.func_174888_l();
                    OfflinePlayer.this.saveOfflinePlayer();
                }
            };
            this.func_70020_e(this.playerCompound = BCUtilCommands.readPlayerCompound(playerFile));
        }
        
        public void tpTo(final EntityPlayer player) {
            this.field_70165_t = player.field_70165_t;
            this.field_70163_u = player.field_70163_u;
            this.field_70161_v = player.field_70161_v;
            this.field_71093_bK = player.field_71093_bK;
            this.saveOfflinePlayer();
        }
        
        public boolean func_175149_v() {
            return false;
        }
        
        public boolean func_184812_l_() {
            return false;
        }
        
        public void saveOfflinePlayer() {
            this.func_189511_e(this.playerCompound);
            try {
                BCUtilCommands.writePlayerCompound(this.playerFile, this.playerCompound);
            }
            catch (final IOException e) {
                e.printStackTrace();
                this.accessedBy.func_145747_a((ITextComponent)new TextComponentString("An error occurred while saving the player's inventory!\n" + e.toString() + "\nFull error is in server console."));
            }
        }
    }
}
