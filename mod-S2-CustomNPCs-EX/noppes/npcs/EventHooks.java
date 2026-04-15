// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.controllers.CustomGuiController;
import noppes.npcs.api.entity.IPlayer;
import noppes.npcs.api.event.CustomGuiEvent;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.api.wrapper.PlayerWrapper;
import noppes.npcs.api.wrapper.ContainerCustomChestWrapper;
import noppes.npcs.api.event.CustomContainerEvent;
import java.util.Iterator;
import noppes.npcs.controllers.ScriptContainer;
import noppes.npcs.api.event.ProjectileEvent;
import noppes.npcs.api.entity.IProjectile;
import noppes.npcs.entity.EntityProjectile;
import noppes.npcs.api.entity.IEntityItem;
import noppes.npcs.api.item.IItemScripted;
import noppes.npcs.api.event.ItemEvent;
import noppes.npcs.api.wrapper.ItemScriptedWrapper;
import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.api.event.QuestEvent;
import noppes.npcs.controllers.data.Quest;
import org.apache.commons.lang3.StringUtils;
import noppes.npcs.controllers.data.ForgeScriptData;
import noppes.npcs.api.IWorld;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;
import noppes.npcs.api.entity.IEntity;
import noppes.npcs.api.event.ForgeEvent;
import noppes.npcs.controllers.ScriptController;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.inventory.Container;
import noppes.npcs.api.NpcAPI;
import net.minecraft.entity.item.EntityItem;
import noppes.npcs.api.event.PlayerEvent;
import noppes.npcs.controllers.data.PlayerScriptData;
import noppes.npcs.api.handler.IFactionHandler;
import noppes.npcs.api.event.HandlerEvent;
import noppes.npcs.api.handler.IRecipeHandler;
import noppes.npcs.api.IPos;
import noppes.npcs.api.wrapper.BlockPosWrapper;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.event.BlockEvent;
import noppes.npcs.controllers.IScriptBlockHandler;
import noppes.npcs.api.event.RoleEvent;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.entity.EntityDialogNpc;
import noppes.npcs.api.handler.data.IDialogOption;
import noppes.npcs.api.handler.data.IDialog;
import noppes.npcs.api.event.DialogEvent;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.controllers.data.Dialog;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.api.wrapper.WrapperNpcAPI;
import net.minecraftforge.fml.common.eventhandler.Event;
import noppes.npcs.constants.EnumScriptType;
import noppes.npcs.api.event.NpcEvent;
import noppes.npcs.entity.EntityNPCInterface;

public class EventHooks
{
    public static boolean onNPCAttacksMelee(final EntityNPCInterface npc, final NpcEvent.MeleeAttackEvent event) {
        if (npc.script.isClient()) {
            return false;
        }
        npc.script.runScript(EnumScriptType.ATTACK_MELEE, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCRangedLaunched(final EntityNPCInterface npc, final NpcEvent.RangedLaunchedEvent event) {
        if (npc.script.isClient()) {
            return;
        }
        npc.script.runScript(EnumScriptType.RANGED_LAUNCHED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCTarget(final EntityNPCInterface npc, final NpcEvent.TargetEvent event) {
        if (npc.script.isClient()) {
            return false;
        }
        npc.script.runScript(EnumScriptType.TARGET, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCTargetLost(final EntityNPCInterface npc, final EntityLivingBase prevtarget) {
        if (npc.script.isClient()) {
            return false;
        }
        final NpcEvent.TargetLostEvent event = new NpcEvent.TargetLostEvent(npc.wrappedNPC, prevtarget);
        npc.script.runScript(EnumScriptType.TARGET_LOST, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCInteract(final EntityNPCInterface npc, final EntityPlayer player) {
        if (npc.script.isClient()) {
            return false;
        }
        final NpcEvent.InteractEvent event = new NpcEvent.InteractEvent(npc.wrappedNPC, player);
        event.setCanceled(npc.isAttacking() || npc.isKilled() || npc.faction.isAggressiveToPlayer(player));
        npc.script.runScript(EnumScriptType.INTERACT, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCDamaged(final EntityNPCInterface npc, final NpcEvent.DamagedEvent event) {
        if (npc.script.isClient()) {
            return false;
        }
        event.setCanceled(npc.isKilled());
        npc.script.runScript(EnumScriptType.DAMAGED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCInit(final EntityNPCInterface npc) {
        if (npc.script.isClient()) {
            return;
        }
        final NpcEvent.InitEvent event = new NpcEvent.InitEvent(npc.wrappedNPC);
        npc.script.runScript(EnumScriptType.INIT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCCollide(final EntityNPCInterface npc, final Entity entity) {
        if (npc.script.isClient()) {
            return;
        }
        final NpcEvent.CollideEvent event = new NpcEvent.CollideEvent(npc.wrappedNPC, entity);
        npc.script.runScript(EnumScriptType.COLLIDE, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCTick(final EntityNPCInterface npc) {
        if (npc.script.isClient()) {
            return;
        }
        final NpcEvent.UpdateEvent event = new NpcEvent.UpdateEvent(npc.wrappedNPC);
        npc.script.runScript(EnumScriptType.TICK, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCDied(final EntityNPCInterface npc, final NpcEvent.DiedEvent event) {
        if (npc.script.isClient()) {
            return;
        }
        npc.script.runScript(EnumScriptType.DIED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCDialogOption(final EntityNPCInterface npc, final EntityPlayerMP player, final Dialog dialog, final DialogOption option) {
        if (npc.script.isClient()) {
            return false;
        }
        final DialogEvent.OptionEvent event = new DialogEvent.OptionEvent(npc.wrappedNPC, (EntityPlayer)player, dialog, option);
        if (!(npc instanceof EntityDialogNpc)) {
            npc.script.runScript(EnumScriptType.DIALOG_OPTION, event);
        }
        PlayerData.get((EntityPlayer)player).scriptData.runScript(EnumScriptType.DIALOG_OPTION, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCDialog(final EntityNPCInterface npc, final EntityPlayer player, final Dialog dialog) {
        if (npc.script.isClient()) {
            return false;
        }
        final DialogEvent.OpenEvent event = new DialogEvent.OpenEvent(npc.wrappedNPC, player, dialog);
        if (!(npc instanceof EntityDialogNpc)) {
            npc.script.runScript(EnumScriptType.DIALOG, event);
        }
        PlayerData.get(player).scriptData.runScript(EnumScriptType.DIALOG, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCDialogClose(final EntityNPCInterface npc, final EntityPlayerMP player, final Dialog dialog) {
        if (npc.script.isClient()) {
            return;
        }
        final DialogEvent.CloseEvent event = new DialogEvent.CloseEvent(npc.wrappedNPC, (EntityPlayer)player, dialog);
        if (!(npc instanceof EntityDialogNpc)) {
            npc.script.runScript(EnumScriptType.DIALOG_CLOSE, event);
        }
        PlayerData.get((EntityPlayer)player).scriptData.runScript(EnumScriptType.DIALOG_CLOSE, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCKills(final EntityNPCInterface npc, final EntityLivingBase entityLiving) {
        if (npc.script.isClient()) {
            return;
        }
        final NpcEvent.KilledEntityEvent event = new NpcEvent.KilledEntityEvent(npc.wrappedNPC, entityLiving);
        npc.script.runScript(EnumScriptType.KILL, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onNPCRole(final EntityNPCInterface npc, final RoleEvent event) {
        if (npc.script.isClient()) {
            return false;
        }
        npc.script.runScript(EnumScriptType.ROLE, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onNPCTimer(final EntityNPCInterface npc, final int id) {
        final NpcEvent.TimerEvent event = new NpcEvent.TimerEvent(npc.wrappedNPC, id);
        npc.script.runScript(EnumScriptType.TIMER, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptBlockInteract(final IScriptBlockHandler handler, final EntityPlayer player, final int side, final float hitX, final float hitY, final float hitZ) {
        if (handler.isClient()) {
            return false;
        }
        final BlockEvent.InteractEvent event = new BlockEvent.InteractEvent(handler.getBlock(), player, side, hitX, hitY, hitZ);
        handler.runScript(EnumScriptType.INTERACT, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockCollide(final IScriptBlockHandler handler, final Entity entityIn) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.CollidedEvent event = new BlockEvent.CollidedEvent(handler.getBlock(), entityIn);
        handler.runScript(EnumScriptType.COLLIDE, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockRainFill(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.RainFillEvent event = new BlockEvent.RainFillEvent(handler.getBlock());
        handler.runScript(EnumScriptType.RAIN_FILLED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static float onScriptBlockFallenUpon(final IScriptBlockHandler handler, final Entity entity, final float distance) {
        if (handler.isClient()) {
            return distance;
        }
        final BlockEvent.EntityFallenUponEvent event = new BlockEvent.EntityFallenUponEvent(handler.getBlock(), entity, distance);
        handler.runScript(EnumScriptType.FALLEN_UPON, event);
        if (WrapperNpcAPI.EVENT_BUS.post((Event)event)) {
            return 0.0f;
        }
        return event.distanceFallen;
    }
    
    public static void onScriptBlockClicked(final IScriptBlockHandler handler, final EntityPlayer player) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.ClickedEvent event = new BlockEvent.ClickedEvent(handler.getBlock(), player);
        handler.runScript(EnumScriptType.CLICKED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockBreak(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.BreakEvent event = new BlockEvent.BreakEvent(handler.getBlock());
        handler.runScript(EnumScriptType.BROKEN, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptBlockHarvest(final IScriptBlockHandler handler, final EntityPlayer player) {
        if (handler.isClient()) {
            return false;
        }
        final BlockEvent.HarvestedEvent event = new BlockEvent.HarvestedEvent(handler.getBlock(), player);
        handler.runScript(EnumScriptType.HARVESTED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptBlockExploded(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return false;
        }
        final BlockEvent.ExplodedEvent event = new BlockEvent.ExplodedEvent(handler.getBlock());
        handler.runScript(EnumScriptType.EXPLODED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockNeighborChanged(final IScriptBlockHandler handler, final BlockPos changedPos) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.NeighborChangedEvent event = new BlockEvent.NeighborChangedEvent(handler.getBlock(), new BlockPosWrapper(changedPos));
        handler.runScript(EnumScriptType.NEIGHBOR_CHANGED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockRedstonePower(final IScriptBlockHandler handler, final int prevPower, final int power) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.RedstoneEvent event = new BlockEvent.RedstoneEvent(handler.getBlock(), prevPower, power);
        handler.runScript(EnumScriptType.REDSTONE, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockInit(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.InitEvent event = new BlockEvent.InitEvent(handler.getBlock());
        handler.runScript(EnumScriptType.INIT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockUpdate(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return;
        }
        final BlockEvent.UpdateEvent event = new BlockEvent.UpdateEvent(handler.getBlock());
        handler.runScript(EnumScriptType.TICK, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptBlockDoorToggle(final IScriptBlockHandler handler) {
        if (handler.isClient()) {
            return false;
        }
        final BlockEvent.DoorToggleEvent event = new BlockEvent.DoorToggleEvent(handler.getBlock());
        handler.runScript(EnumScriptType.DOOR_TOGGLE, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptBlockTimer(final IScriptBlockHandler handler, final int id) {
        final BlockEvent.TimerEvent event = new BlockEvent.TimerEvent(handler.getBlock(), id);
        handler.runScript(EnumScriptType.TIMER, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onGlobalRecipesLoaded(final IRecipeHandler handler) {
        final HandlerEvent.RecipesLoadedEvent event = new HandlerEvent.RecipesLoadedEvent(handler);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onGlobalFactionsLoaded(final IFactionHandler handler) {
        final HandlerEvent.FactionsLoadedEvent event = new HandlerEvent.FactionsLoadedEvent(handler);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerInit(final PlayerScriptData handler) {
        final PlayerEvent.InitEvent event = new PlayerEvent.InitEvent(handler.getPlayer());
        handler.runScript(EnumScriptType.INIT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerTick(final PlayerScriptData handler) {
        final PlayerEvent.UpdateEvent event = new PlayerEvent.UpdateEvent(handler.getPlayer());
        handler.runScript(EnumScriptType.TICK, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerInteract(final PlayerScriptData handler, final PlayerEvent.InteractEvent event) {
        handler.runScript(EnumScriptType.INTERACT, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerAttack(final PlayerScriptData handler, final PlayerEvent.AttackEvent event) {
        handler.runScript(EnumScriptType.ATTACK, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerBreak(final PlayerScriptData handler, final PlayerEvent.BreakEvent event) {
        handler.runScript(EnumScriptType.BROKEN, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerToss(final PlayerScriptData handler, final EntityItem entityItem) {
        final PlayerEvent.TossEvent event = new PlayerEvent.TossEvent(handler.getPlayer(), NpcAPI.Instance().getIItemStack(entityItem.func_92059_d()));
        handler.runScript(EnumScriptType.TOSS, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerLevelUp(final PlayerScriptData handler, final int change) {
        final PlayerEvent.LevelUpEvent event = new PlayerEvent.LevelUpEvent(handler.getPlayer(), change);
        handler.runScript(EnumScriptType.LEVEL_UP, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerPickUp(final PlayerScriptData handler, final EntityItem entityItem) {
        final PlayerEvent.PickUpEvent event = new PlayerEvent.PickUpEvent(handler.getPlayer(), NpcAPI.Instance().getIItemStack(entityItem.func_92059_d()));
        handler.runScript(EnumScriptType.PICKUP, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerContainerOpen(final PlayerScriptData handler, final Container container) {
        final PlayerEvent.ContainerOpen event = new PlayerEvent.ContainerOpen(handler.getPlayer(), NpcAPI.Instance().getIContainer(container));
        handler.runScript(EnumScriptType.CONTAINER_OPEN, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerContainerClose(final PlayerScriptData handler, final Container container) {
        final PlayerEvent.ContainerClosed event = new PlayerEvent.ContainerClosed(handler.getPlayer(), NpcAPI.Instance().getIContainer(container));
        handler.runScript(EnumScriptType.CONTAINER_CLOSED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerDeath(final PlayerScriptData handler, final DamageSource source, final Entity entity) {
        final PlayerEvent.DiedEvent event = new PlayerEvent.DiedEvent(handler.getPlayer(), source, entity);
        handler.runScript(EnumScriptType.DIED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerKills(final PlayerScriptData handler, final EntityLivingBase entityLiving) {
        final PlayerEvent.KilledEntityEvent event = new PlayerEvent.KilledEntityEvent(handler.getPlayer(), entityLiving);
        handler.runScript(EnumScriptType.KILL, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerTimer(final PlayerData data, final int id) {
        final PlayerScriptData handler = data.scriptData;
        final PlayerEvent.TimerEvent event = new PlayerEvent.TimerEvent(handler.getPlayer(), id);
        handler.runScript(EnumScriptType.TIMER, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerDamaged(final PlayerScriptData handler, final PlayerEvent.DamagedEvent event) {
        handler.runScript(EnumScriptType.DAMAGED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerLogin(final PlayerScriptData handler) {
        final PlayerEvent.LoginEvent event = new PlayerEvent.LoginEvent(handler.getPlayer());
        handler.runScript(EnumScriptType.LOGIN, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerLogout(final PlayerScriptData handler) {
        final PlayerEvent.LogoutEvent event = new PlayerEvent.LogoutEvent(handler.getPlayer());
        handler.runScript(EnumScriptType.LOGOUT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerChat(final PlayerScriptData handler, final PlayerEvent.ChatEvent event) {
        handler.runScript(EnumScriptType.CHAT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerRanged(final PlayerScriptData handler, final PlayerEvent.RangedLaunchedEvent event) {
        handler.runScript(EnumScriptType.RANGED_LAUNCHED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onPlayerDamagedEntity(final PlayerScriptData handler, final PlayerEvent.DamagedEntityEvent event) {
        handler.runScript(EnumScriptType.DAMAGED_ENTITY, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void OnPlayerFactionChange(final PlayerScriptData handler, final PlayerEvent.FactionUpdateEvent event) {
        if (handler.isClient()) {
            return;
        }
        handler.runScript(EnumScriptType.FACTION_UPDATE, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onPlayerKeyPressed(final EntityPlayerMP player, final int button, final boolean isCtrlPressed, final boolean isShiftPressed, final boolean isAltPressed, final boolean isMetaPressed) {
        final PlayerScriptData handler = PlayerData.get((EntityPlayer)player).scriptData;
        final Event event = new PlayerEvent.KeyPressedEvent(handler.getPlayer(), button, isCtrlPressed, isAltPressed, isShiftPressed, isMetaPressed);
        handler.runScript(EnumScriptType.KEY_PRESSED, event);
        WrapperNpcAPI.EVENT_BUS.post(event);
    }
    
    public static void onForgeEntityEvent(final EntityEvent event) {
        if (!ScriptController.Instance.forgeScripts.isEnabled()) {
            return;
        }
        final IEntity e = NpcAPI.Instance().getIEntity(event.getEntity());
        onForgeEvent(new ForgeEvent.EntityEvent(event, e), (Event)event);
    }
    
    public static void onForgeWorldEvent(final WorldEvent event) {
        if (!ScriptController.Instance.forgeScripts.isEnabled()) {
            return;
        }
        final IWorld e = NpcAPI.Instance().getIWorld((WorldServer)event.getWorld());
        onForgeEvent(new ForgeEvent.WorldEvent(event, e), (Event)event);
    }
    
    public static void onForgeInit(final ForgeScriptData handler) {
        final ForgeEvent.InitEvent event = new ForgeEvent.InitEvent();
        handler.runScript(EnumScriptType.INIT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onForgeEvent(final ForgeEvent ev, final Event event) {
        final ForgeScriptData data = ScriptController.Instance.forgeScripts;
        if (!data.isEnabled()) {
            return;
        }
        String eventName = event.getClass().getName();
        final int i = eventName.lastIndexOf(".");
        eventName = StringUtils.uncapitalize(eventName.substring(i + 1).replace("$", ""));
        if (event.isCancelable()) {
            ev.setCanceled(event.isCanceled());
        }
        data.runScript(eventName, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)ev);
        if (event.isCancelable()) {
            event.setCanceled(ev.isCanceled());
        }
    }
    
    public static boolean onQuestStarted(final PlayerScriptData handler, final Quest quest) {
        if (handler.isClient()) {
            return false;
        }
        final QuestEvent.QuestStartEvent event = new QuestEvent.QuestStartEvent(handler.getPlayer(), quest);
        handler.runScript(EnumScriptType.QUEST_START, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onQuestFinished(final PlayerScriptData handler, final Quest quest) {
        if (handler.isClient()) {
            return;
        }
        final QuestEvent.QuestCompletedEvent event = new QuestEvent.QuestCompletedEvent(handler.getPlayer(), quest);
        handler.runScript(EnumScriptType.QUEST_COMPLETED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onQuestTurnedIn(final PlayerScriptData handler, final QuestEvent.QuestTurnedInEvent event) {
        if (handler.isClient()) {
            return;
        }
        handler.runScript(EnumScriptType.QUEST_TURNIN, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptItemInit(final ItemScriptedWrapper handler) {
        if (handler.isClient()) {
            return;
        }
        final ItemEvent.InitEvent event = new ItemEvent.InitEvent(handler);
        handler.runScript(EnumScriptType.INIT, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScriptItemUpdate(final ItemScriptedWrapper handler, final EntityPlayer player) {
        if (handler.isClient()) {
            return;
        }
        final ItemEvent.UpdateEvent event = new ItemEvent.UpdateEvent(handler, PlayerData.get(player).scriptData.getPlayer());
        handler.runScript(EnumScriptType.TICK, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptItemTossed(final ItemScriptedWrapper handler, final EntityPlayer player, final EntityItem entity) {
        final ItemEvent.TossedEvent event = new ItemEvent.TossedEvent(handler, PlayerData.get(player).scriptData.getPlayer(), (IEntityItem)NpcAPI.Instance().getIEntity((Entity)entity));
        handler.runScript(EnumScriptType.TOSSED, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptItemPickedUp(final ItemScriptedWrapper handler, final EntityPlayer player, final EntityItem entity) {
        final ItemEvent.PickedUpEvent event = new ItemEvent.PickedUpEvent(handler, PlayerData.get(player).scriptData.getPlayer(), (IEntityItem)NpcAPI.Instance().getIEntity((Entity)entity));
        handler.runScript(EnumScriptType.PICKEDUP, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptItemSpawn(final ItemScriptedWrapper handler, final EntityItem entity) {
        final ItemEvent.SpawnEvent event = new ItemEvent.SpawnEvent(handler, (IEntityItem)NpcAPI.Instance().getIEntity((Entity)entity));
        handler.runScript(EnumScriptType.SPAWN, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptItemInteract(final ItemScriptedWrapper handler, final ItemEvent.InteractEvent event) {
        handler.runScript(EnumScriptType.INTERACT, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static boolean onScriptItemAttack(final ItemScriptedWrapper handler, final ItemEvent.AttackEvent event) {
        handler.runScript(EnumScriptType.ATTACK, event);
        return WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onProjectileTick(final EntityProjectile projectile) {
        final ProjectileEvent.UpdateEvent event = new ProjectileEvent.UpdateEvent((IProjectile)NpcAPI.Instance().getIEntity((Entity)projectile));
        for (final ScriptContainer script : projectile.scripts) {
            if (script.isValid()) {
                script.run(EnumScriptType.PROJECTILE_TICK, event);
            }
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onProjectileImpact(final EntityProjectile projectile, final ProjectileEvent.ImpactEvent event) {
        for (final ScriptContainer script : projectile.scripts) {
            if (script.isValid()) {
                script.run(EnumScriptType.PROJECTILE_IMPACT, event);
            }
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onCustomChestClosed(final CustomContainerEvent.CloseEvent event) {
        final ContainerCustomChestWrapper container = (ContainerCustomChestWrapper)event.container;
        if (!container.script.isValid()) {
            return;
        }
        container.script.run(EnumScriptType.CUSTOM_CHEST_CLOSED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onCustomChestClicked(final CustomContainerEvent.SlotClickedEvent event) {
        final ContainerCustomChestWrapper container = (ContainerCustomChestWrapper)event.container;
        if (!container.script.isValid()) {
            return;
        }
        container.script.run(EnumScriptType.CUSTOM_CHEST_CLICKED, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onWorldScriptEvent(final noppes.npcs.api.event.WorldEvent.ScriptCommandEvent event) {
        ScriptController.Instance.playerScripts.runScript(EnumScriptType.SCRIPT_COMMAND, event);
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onCustomGuiButton(final PlayerWrapper player, final ICustomGui gui, final int buttonId) {
        final CustomGuiEvent.ButtonEvent event = new CustomGuiEvent.ButtonEvent(player, gui, buttonId);
        CustomGuiController.onButton(event);
    }
    
    public static void onCustomGuiSlot(final PlayerWrapper player, final ICustomGui gui, final int slotId) {
        final CustomGuiEvent.SlotEvent event = new CustomGuiEvent.SlotEvent(player, gui, slotId, player.getOpenContainer().getSlot(slotId));
        CustomGuiController.onSlotChange(event);
    }
    
    public static void onCustomGuiScrollClick(final PlayerWrapper player, final ICustomGui gui, final int scrollId, final int scrollIndex, final String[] selection, final boolean doubleClick) {
        final CustomGuiEvent.ScrollEvent event = new CustomGuiEvent.ScrollEvent(player, gui, scrollId, scrollIndex, selection, doubleClick);
        CustomGuiController.onScrollClick(event);
    }
    
    public static void onCustomGuiClose(final PlayerWrapper player, final ICustomGui gui) {
        final CustomGuiEvent.CloseEvent event = new CustomGuiEvent.CloseEvent(player, gui);
        CustomGuiController.onClose(event);
    }
}
