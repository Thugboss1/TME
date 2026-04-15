// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.util.LRUHashMap;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.api.entity.data.IPlayerMail;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.controllers.ServerCloneController;
import noppes.npcs.api.handler.ICloneHandler;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.api.handler.IDialogHandler;
import noppes.npcs.api.IDamageSource;
import net.minecraft.util.DamageSource;
import noppes.npcs.util.NBTJsonUtil;
import noppes.npcs.api.INbt;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.CommandNoppesBase;
import java.io.File;
import noppes.npcs.api.IPos;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.api.handler.IQuestHandler;
import noppes.npcs.controllers.RecipeController;
import noppes.npcs.api.handler.IRecipeHandler;
import noppes.npcs.controllers.FactionController;
import noppes.npcs.api.handler.IFactionHandler;
import noppes.npcs.containers.ContainerNpcInterface;
import net.minecraft.inventory.Container;
import noppes.npcs.api.IContainer;
import net.minecraft.inventory.IInventory;
import noppes.npcs.CustomNpcs;
import noppes.npcs.api.IWorld;
import net.minecraft.world.WorldServer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.block.IBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.server.permission.DefaultPermissionLevel;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.entity.EntityCustomNpc;
import noppes.npcs.api.entity.ICustomNpc;
import net.minecraft.world.World;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.IEntity;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import java.util.Map;
import noppes.npcs.api.NpcAPI;

public class WrapperNpcAPI extends NpcAPI
{
    private static final Map<Integer, WorldWrapper> worldCache;
    public static final EventBus EVENT_BUS;
    private static NpcAPI instance;
    
    public static void clearCache() {
        WrapperNpcAPI.worldCache.clear();
        BlockWrapper.clearCache();
    }
    
    @Override
    public IEntity getIEntity(final Entity entity) {
        if (entity == null || entity.field_70170_p.field_72995_K) {
            return null;
        }
        if (entity instanceof EntityNPCInterface) {
            return ((EntityNPCInterface)entity).wrappedNPC;
        }
        return WrapperEntityData.get(entity);
    }
    
    @Override
    public ICustomNpc createNPC(final World world) {
        if (world.field_72995_K) {
            return null;
        }
        final EntityCustomNpc npc = new EntityCustomNpc(world);
        return npc.wrappedNPC;
    }
    
    @Override
    public void registerPermissionNode(final String permission, final int defaultType) {
        if (defaultType < 0 || defaultType > 2) {
            throw new CustomNPCsException("Default type cant be smaller than 0 or larger than 2", new Object[0]);
        }
        if (this.hasPermissionNode(permission)) {
            throw new CustomNPCsException("Permission already exists", new Object[0]);
        }
        final DefaultPermissionLevel level = DefaultPermissionLevel.values()[defaultType];
        PermissionAPI.registerNode(permission, level, permission);
    }
    
    @Override
    public boolean hasPermissionNode(final String permission) {
        return PermissionAPI.getPermissionHandler().getRegisteredNodes().contains(permission);
    }
    
    @Override
    public ICustomNpc spawnNPC(final World world, final int x, final int y, final int z) {
        if (world.field_72995_K) {
            return null;
        }
        final EntityCustomNpc npc = new EntityCustomNpc(world);
        npc.func_70080_a(x + 0.5, (double)y, z + 0.5, 0.0f, 0.0f);
        npc.ais.setStartPos(x, y, z);
        npc.func_70606_j(npc.func_110138_aP());
        world.func_72838_d((Entity)npc);
        return npc.wrappedNPC;
    }
    
    public static NpcAPI Instance() {
        if (WrapperNpcAPI.instance == null) {
            WrapperNpcAPI.instance = new WrapperNpcAPI();
        }
        return WrapperNpcAPI.instance;
    }
    
    @Override
    public EventBus events() {
        return WrapperNpcAPI.EVENT_BUS;
    }
    
    @Override
    public IBlock getIBlock(final World world, final BlockPos pos) {
        return BlockWrapper.createNew(world, pos, world.func_180495_p(pos));
    }
    
    @Override
    public IItemStack getIItemStack(final ItemStack itemstack) {
        if (itemstack == null || itemstack.func_190926_b()) {
            return ItemStackWrapper.AIR;
        }
        return (IItemStack)itemstack.getCapability((Capability)ItemStackWrapper.ITEMSCRIPTEDDATA_CAPABILITY, (EnumFacing)null);
    }
    
    @Override
    public IWorld getIWorld(final WorldServer world) {
        WorldWrapper w = WrapperNpcAPI.worldCache.get(world.field_73011_w.getDimension());
        if (w != null) {
            w.world = world;
            return w;
        }
        WrapperNpcAPI.worldCache.put(world.field_73011_w.getDimension(), w = WorldWrapper.createNew(world));
        return w;
    }
    
    @Override
    public IWorld getIWorld(final int dimensionId) {
        for (final WorldServer world : CustomNpcs.Server.field_71305_c) {
            if (world.field_73011_w.getDimension() == dimensionId) {
                return this.getIWorld(world);
            }
        }
        throw new CustomNPCsException("Unknown dimension id: " + dimensionId, new Object[0]);
    }
    
    @Override
    public IContainer getIContainer(final IInventory inventory) {
        return new ContainerWrapper(inventory);
    }
    
    @Override
    public IContainer getIContainer(final Container container) {
        if (container instanceof ContainerNpcInterface) {
            return ContainerNpcInterface.getOrCreateIContainer((ContainerNpcInterface)container);
        }
        return new ContainerWrapper(container);
    }
    
    @Override
    public IFactionHandler getFactions() {
        this.checkWorld();
        return FactionController.instance;
    }
    
    private void checkWorld() {
        if (CustomNpcs.Server == null || CustomNpcs.Server.func_71241_aa()) {
            throw new CustomNPCsException("No world is loaded right now", new Object[0]);
        }
    }
    
    @Override
    public IRecipeHandler getRecipes() {
        this.checkWorld();
        return RecipeController.instance;
    }
    
    @Override
    public IQuestHandler getQuests() {
        this.checkWorld();
        return QuestController.instance;
    }
    
    @Override
    public IWorld[] getIWorlds() {
        this.checkWorld();
        final IWorld[] worlds = new IWorld[CustomNpcs.Server.field_71305_c.length];
        for (int i = 0; i < CustomNpcs.Server.field_71305_c.length; ++i) {
            worlds[i] = this.getIWorld(CustomNpcs.Server.field_71305_c[i]);
        }
        return worlds;
    }
    
    @Override
    public IPos getIPos(final double x, final double y, final double z) {
        return new BlockPosWrapper(new BlockPos(x, y, z));
    }
    
    @Override
    public File getGlobalDir() {
        return CustomNpcs.Dir;
    }
    
    @Override
    public File getWorldDir() {
        return CustomNpcs.getWorldSaveDirectory();
    }
    
    @Override
    public void registerCommand(final CommandNoppesBase command) {
        CustomNpcs.NoppesCommand.registerCommand(command);
    }
    
    @Override
    public INbt getINbt(final NBTTagCompound compound) {
        if (compound == null) {
            return new NBTWrapper(new NBTTagCompound());
        }
        return new NBTWrapper(compound);
    }
    
    @Override
    public INbt stringToNbt(final String str) {
        if (str == null || str.isEmpty()) {
            throw new CustomNPCsException("Cant cast empty string to nbt", new Object[0]);
        }
        try {
            return this.getINbt(NBTJsonUtil.Convert(str));
        }
        catch (final NBTJsonUtil.JsonException e) {
            throw new CustomNPCsException(e, "Failed converting " + str, new Object[0]);
        }
    }
    
    @Override
    public IDamageSource getIDamageSource(final DamageSource damagesource) {
        return new DamageSourceWrapper(damagesource);
    }
    
    @Override
    public IDialogHandler getDialogs() {
        return DialogController.instance;
    }
    
    @Override
    public ICloneHandler getClones() {
        return ServerCloneController.Instance;
    }
    
    @Override
    public String executeCommand(final IWorld world, final String command) {
        final FakePlayer player = EntityNPCInterface.CommandPlayer;
        player.func_70029_a((World)world.getMCWorld());
        player.func_70107_b(0.0, 0.0, 0.0);
        return NoppesUtilServer.runCommand((World)world.getMCWorld(), BlockPos.field_177992_a, "API", command, null, (ICommandSender)player);
    }
    
    @Override
    public INbt getRawPlayerData(final String uuid) {
        return this.getINbt(PlayerData.loadPlayerData(uuid));
    }
    
    @Override
    public IPlayerMail createMail(final String sender, final String subject) {
        final PlayerMail mail = new PlayerMail();
        mail.sender = sender;
        mail.subject = subject;
        return mail;
    }
    
    @Override
    public ICustomGui createCustomGui(final int id, final int width, final int height, final boolean pauseGame) {
        return new CustomGuiWrapper(id, width, height, pauseGame);
    }
    
    @Override
    public String getRandomName(final int dictionary, final int gender) {
        return CustomNpcs.MARKOV_GENERATOR[dictionary].fetch(gender);
    }
    
    static {
        worldCache = new LRUHashMap<Integer, WorldWrapper>(10);
        EVENT_BUS = new EventBus();
        WrapperNpcAPI.instance = null;
    }
}
