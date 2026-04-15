// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.util.ClassInheritanceMultiMap;
import net.minecraftforge.event.world.ChunkDataEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import noppes.npcs.api.wrapper.ItemStackWrapper;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import noppes.npcs.api.wrapper.WrapperEntityData;
import noppes.npcs.controllers.data.MarkData;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import java.util.concurrent.Callable;
import com.google.common.util.concurrent.ListenableFutureTask;
import java.util.concurrent.Executors;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandGive;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.CommandEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Iterator;
import noppes.npcs.controllers.data.PlayerQuestData;
import noppes.npcs.quests.QuestKill;
import noppes.npcs.controllers.data.QuestData;
import net.minecraft.entity.EntityList;
import noppes.npcs.controllers.data.Line;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.controllers.ServerCloneController;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.items.ItemSoulstoneEmpty;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityVillager;

public class ServerEventsHandler
{
    public static EntityVillager Merchant;
    public static Entity mounted;
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.EntityInteract event) {
        final ItemStack item = event.getEntityPlayer().func_184614_ca();
        if (item == null) {
            return;
        }
        final boolean isRemote = event.getEntityPlayer().field_70170_p.field_72995_K;
        final boolean npcInteracted = event.getTarget() instanceof EntityNPCInterface;
        if (!isRemote && CustomNpcs.OpsOnly && !event.getEntityPlayer().func_184102_h().func_184103_al().func_152596_g(event.getEntityPlayer().func_146103_bH())) {
            return;
        }
        if (!isRemote && item.func_77973_b() == CustomItems.soulstoneEmpty && event.getTarget() instanceof EntityLivingBase) {
            ((ItemSoulstoneEmpty)item.func_77973_b()).store((EntityLivingBase)event.getTarget(), item, event.getEntityPlayer());
        }
        if (item.func_77973_b() == CustomItems.wand && npcInteracted && !isRemote) {
            final CustomNpcsPermissions instance = CustomNpcsPermissions.Instance;
            if (!CustomNpcsPermissions.hasPermission(event.getEntityPlayer(), CustomNpcsPermissions.NPC_GUI)) {
                return;
            }
            event.setCanceled(true);
            NoppesUtilServer.sendOpenGui(event.getEntityPlayer(), EnumGuiType.MainMenuDisplay, (EntityNPCInterface)event.getTarget());
        }
        else if (item.func_77973_b() == CustomItems.cloner && !isRemote && !(event.getTarget() instanceof EntityPlayer)) {
            final NBTTagCompound compound = new NBTTagCompound();
            if (!event.getTarget().func_184198_c(compound)) {
                return;
            }
            final PlayerData data = PlayerData.get(event.getEntityPlayer());
            ServerCloneController.Instance.cleanTags(compound);
            if (!Server.sendDataChecked((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.CLONE, compound)) {
                event.getEntityPlayer().func_145747_a((ITextComponent)new TextComponentString("Entity too big to clone"));
            }
            data.cloned = compound;
            event.setCanceled(true);
        }
        else if (item.func_77973_b() == CustomItems.scripter && !isRemote && npcInteracted) {
            final CustomNpcsPermissions instance2 = CustomNpcsPermissions.Instance;
            if (!CustomNpcsPermissions.hasPermission(event.getEntityPlayer(), CustomNpcsPermissions.NPC_GUI)) {
                return;
            }
            NoppesUtilServer.setEditingNpc(event.getEntityPlayer(), (EntityNPCInterface)event.getTarget());
            event.setCanceled(true);
            Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.GUI, EnumGuiType.Script.ordinal(), 0, 0, 0);
        }
        else if (item.func_77973_b() == CustomItems.mount) {
            final CustomNpcsPermissions instance3 = CustomNpcsPermissions.Instance;
            if (!CustomNpcsPermissions.hasPermission(event.getEntityPlayer(), CustomNpcsPermissions.TOOL_MOUNTER)) {
                return;
            }
            event.setCanceled(true);
            ServerEventsHandler.mounted = event.getTarget();
            if (isRemote) {
                CustomNpcs.proxy.openGui(MathHelper.func_76128_c(ServerEventsHandler.mounted.field_70165_t), MathHelper.func_76128_c(ServerEventsHandler.mounted.field_70163_u), MathHelper.func_76128_c(ServerEventsHandler.mounted.field_70161_v), EnumGuiType.MobSpawnerMounter, event.getEntityPlayer());
            }
        }
        else if (item.func_77973_b() == CustomItems.wand && event.getTarget() instanceof EntityVillager) {
            final CustomNpcsPermissions instance4 = CustomNpcsPermissions.Instance;
            if (!CustomNpcsPermissions.hasPermission(event.getEntityPlayer(), CustomNpcsPermissions.EDIT_VILLAGER)) {
                return;
            }
            event.setCanceled(true);
            ServerEventsHandler.Merchant = (EntityVillager)event.getTarget();
            if (!isRemote) {
                final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
                player.openGui((Object)CustomNpcs.instance, EnumGuiType.MerchantAdd.ordinal(), player.field_70170_p, 0, 0, 0);
                final MerchantRecipeList merchantrecipelist = ServerEventsHandler.Merchant.func_70934_b((EntityPlayer)player);
                if (merchantrecipelist != null) {
                    Server.sendData(player, EnumPacketClient.VILLAGER_LIST, merchantrecipelist);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void invoke(final LivingDeathEvent event) {
        if (event.getEntityLiving().field_70170_p.field_72995_K) {
            return;
        }
        final Entity source = NoppesUtilServer.GetDamageSourcee(event.getSource());
        if (source != null) {
            if (source instanceof EntityNPCInterface && event.getEntityLiving() != null) {
                final EntityNPCInterface npc = (EntityNPCInterface)source;
                final Line line = npc.advanced.getKillLine();
                if (line != null) {
                    npc.saySurrounding(Line.formatTarget(line, event.getEntityLiving()));
                }
                EventHooks.onNPCKills(npc, event.getEntityLiving());
            }
            EntityPlayer player = null;
            if (source instanceof EntityPlayer) {
                player = (EntityPlayer)source;
            }
            else if (source instanceof EntityNPCInterface && ((EntityNPCInterface)source).getOwner() instanceof EntityPlayer) {
                player = (EntityPlayer)((EntityNPCInterface)source).getOwner();
            }
            if (player != null) {
                this.doQuest(player, event.getEntityLiving(), true);
                if (event.getEntityLiving() instanceof EntityNPCInterface) {
                    this.doFactionPoints(player, (EntityNPCInterface)event.getEntityLiving());
                }
            }
        }
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final PlayerData data = PlayerData.get((EntityPlayer)event.getEntityLiving());
            data.save(false);
        }
    }
    
    private void doFactionPoints(final EntityPlayer player, final EntityNPCInterface npc) {
        npc.advanced.factions.addPoints(player);
    }
    
    private void doQuest(final EntityPlayer player, final EntityLivingBase entity, final boolean all) {
        final PlayerData pdata = PlayerData.get(player);
        final PlayerQuestData playerdata = pdata.questData;
        String entityName = EntityList.func_75621_b((Entity)entity);
        if (entity instanceof EntityPlayer) {
            entityName = "Player";
        }
        for (final QuestData data : playerdata.activeQuests.values()) {
            if (data.quest.type != 2 && data.quest.type != 4) {
                continue;
            }
            if (data.quest.type == 4 && all) {
                final List<EntityPlayer> list = player.field_70170_p.func_72872_a((Class)EntityPlayer.class, entity.func_174813_aQ().func_72314_b(10.0, 10.0, 10.0));
                for (final EntityPlayer pl : list) {
                    if (pl != player) {
                        this.doQuest(pl, entity, false);
                    }
                }
            }
            String name = entityName;
            final QuestKill quest = (QuestKill)data.quest.questInterface;
            if (quest.targets.containsKey(entity.func_70005_c_())) {
                name = entity.func_70005_c_();
            }
            else if (!quest.targets.containsKey(name)) {
                continue;
            }
            final HashMap<String, Integer> killed = quest.getKilled(data);
            if (killed.containsKey(name) && killed.get(name) >= quest.targets.get(name)) {
                continue;
            }
            int amount = 0;
            if (killed.containsKey(name)) {
                amount = killed.get(name);
            }
            killed.put(name, amount + 1);
            quest.setKilled(data, killed);
            pdata.updateClient = true;
        }
        playerdata.checkQuestCompletion(player, 2);
        playerdata.checkQuestCompletion(player, 4);
    }
    
    @SubscribeEvent
    public void pickUp(final EntityItemPickupEvent event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K) {
            return;
        }
        final PlayerQuestData playerdata = PlayerData.get(event.getEntityPlayer()).questData;
        playerdata.checkQuestCompletion(event.getEntityPlayer(), 0);
    }
    
    @SubscribeEvent
    public void commandGive(final CommandEvent event) {
        if (!(event.getSender().func_130014_f_() instanceof WorldServer) || !(event.getCommand() instanceof CommandGive)) {
            return;
        }
        try {
            final EntityPlayer player = (EntityPlayer)CommandBase.func_184888_a(event.getSender().func_184102_h(), event.getSender(), event.getParameters()[0]);
            player.func_184102_h().field_175589_i.add(ListenableFutureTask.create((Callable)Executors.callable(() -> {
                final PlayerQuestData playerdata = PlayerData.get(player).questData;
                playerdata.checkQuestCompletion(player, 0);
            })));
        }
        catch (final Throwable t) {}
    }
    
    @SubscribeEvent
    public void world(final EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || !(event.getEntity() instanceof EntityPlayer)) {
            return;
        }
        final PlayerData data = PlayerData.get((EntityPlayer)event.getEntity());
        data.updateCompanion(event.getWorld());
    }
    
    @SubscribeEvent
    public void populateChunk(final PopulateChunkEvent.Post event) {
        NPCSpawning.performWorldGenSpawning(event.getWorld(), event.getChunkX(), event.getChunkZ(), event.getRand());
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void attachEntity(final AttachCapabilitiesEvent<Entity> event) {
        if (event.getObject() instanceof EntityPlayer) {
            PlayerData.register(event);
        }
        if (event.getObject() instanceof EntityLivingBase) {
            MarkData.register(event);
        }
        if (((Entity)event.getObject()).field_70170_p != null && !((Entity)event.getObject()).field_70170_p.field_72995_K && ((Entity)event.getObject()).field_70170_p instanceof WorldServer) {
            WrapperEntityData.register(event);
        }
    }
    
    @SubscribeEvent
    public void attachItem(final AttachCapabilitiesEvent<ItemStack> event) {
        ItemStackWrapper.register(event);
    }
    
    @SubscribeEvent
    public void savePlayer(final PlayerEvent.SaveToFile event) {
        PlayerData.get(event.getEntityPlayer()).save(false);
    }
    
    @SubscribeEvent
    public void saveChunk(final ChunkDataEvent.Save event) {
        for (final ClassInheritanceMultiMap<Entity> map : event.getChunk().func_177429_s()) {
            for (final Entity e : map) {
                if (e instanceof EntityLivingBase) {
                    MarkData.get((EntityLivingBase)e).save();
                }
            }
        }
    }
    
    @SubscribeEvent
    public void playerTracking(final PlayerEvent.StartTracking event) {
        if (!(event.getTarget() instanceof EntityLivingBase) || event.getTarget().field_70170_p.field_72995_K) {
            return;
        }
        final MarkData data = MarkData.get((EntityLivingBase)event.getTarget());
        if (data.marks.isEmpty()) {
            return;
        }
        Server.sendData((EntityPlayerMP)event.getEntityPlayer(), EnumPacketClient.MARK_DATA, event.getTarget().func_145782_y(), data.getNBT());
    }
}
