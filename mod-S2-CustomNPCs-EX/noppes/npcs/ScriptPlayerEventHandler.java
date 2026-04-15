// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.api.event.ForgeEvent;
import noppes.npcs.controllers.ScriptController;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraftforge.fml.common.Loader;
import java.lang.reflect.Modifier;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.network.FMLNetworkEvent;
import net.minecraftforge.event.world.GetCollisionBoxesEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.fml.common.eventhandler.GenericEvent;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.reflect.ClassPath;
import net.minecraftforge.fml.common.ModContainer;
import java.lang.reflect.Method;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.util.text.ITextComponent;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.event.ServerChatEvent;
import noppes.npcs.api.entity.IEntity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.items.ItemNbtBook;
import noppes.npcs.controllers.data.PlayerScriptData;
import noppes.npcs.api.item.IItemScripted;
import noppes.npcs.api.event.ItemEvent;
import noppes.npcs.items.ItemScripted;
import noppes.npcs.api.event.PlayerEvent;
import net.minecraft.world.WorldServer;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.wrapper.ItemScriptedWrapper;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class ScriptPlayerEventHandler
{
    @SubscribeEvent
    public void onServerTick(final TickEvent.PlayerTickEvent event) {
        if (event.side != Side.SERVER || event.phase != TickEvent.Phase.START) {
            return;
        }
        final EntityPlayer player = event.player;
        final PlayerData data = PlayerData.get(player);
        if (player.field_70173_aa % 10 == 0) {
            EventHooks.onPlayerTick(data.scriptData);
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack item = player.field_71071_by.func_70301_a(i);
                if (!item.func_190926_b() && item.func_77973_b() == CustomItems.scripted_item) {
                    final ItemScriptedWrapper isw = (ItemScriptedWrapper)NpcAPI.Instance().getIItemStack(item);
                    EventHooks.onScriptItemUpdate(isw, player);
                    if (isw.updateClient) {
                        isw.updateClient = false;
                        Server.sendData((EntityPlayerMP)player, EnumPacketClient.UPDATE_ITEM, i, isw.getMCNbt());
                    }
                }
            }
        }
        if (data.playerLevel != player.field_71068_ca) {
            EventHooks.onPlayerLevelUp(data.scriptData, data.playerLevel - player.field_71068_ca);
            data.playerLevel = player.field_71068_ca;
        }
        data.timers.update();
    }
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.LeftClickBlock event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K || event.getHand() != EnumHand.MAIN_HAND || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        final PlayerEvent.AttackEvent ev = new PlayerEvent.AttackEvent(handler.getPlayer(), 2, NpcAPI.Instance().getIBlock(event.getWorld(), event.getPos()));
        event.setCanceled(EventHooks.onPlayerAttack(handler, ev));
        if (event.getItemStack().func_77973_b() == CustomItems.scripted_item && !event.isCanceled()) {
            final ItemScriptedWrapper isw = ItemScripted.GetWrapper(event.getItemStack());
            final ItemEvent.AttackEvent eve = new ItemEvent.AttackEvent(isw, handler.getPlayer(), 2, NpcAPI.Instance().getIBlock(event.getWorld(), event.getPos()));
            eve.setCanceled(event.isCanceled());
            event.setCanceled(EventHooks.onScriptItemAttack(isw, eve));
        }
    }
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K || event.getHand() != EnumHand.MAIN_HAND || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        if (event.getItemStack().func_77973_b() == CustomItems.nbt_book) {
            ((ItemNbtBook)event.getItemStack().func_77973_b()).blockEvent(event);
            event.setCanceled(true);
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        handler.hadInteract = true;
        final PlayerEvent.InteractEvent ev = new PlayerEvent.InteractEvent(handler.getPlayer(), 2, NpcAPI.Instance().getIBlock(event.getWorld(), event.getPos()));
        event.setCanceled(EventHooks.onPlayerInteract(handler, ev));
        if (event.getItemStack().func_77973_b() == CustomItems.scripted_item && !event.isCanceled()) {
            final ItemScriptedWrapper isw = ItemScripted.GetWrapper(event.getItemStack());
            final ItemEvent.InteractEvent eve = new ItemEvent.InteractEvent(isw, handler.getPlayer(), 2, NpcAPI.Instance().getIBlock(event.getWorld(), event.getPos()));
            event.setCanceled(EventHooks.onScriptItemInteract(isw, eve));
        }
    }
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.EntityInteract event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K || event.getHand() != EnumHand.MAIN_HAND || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        if (event.getItemStack().func_77973_b() == CustomItems.nbt_book) {
            ((ItemNbtBook)event.getItemStack().func_77973_b()).entityEvent(event);
            event.setCanceled(true);
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        final PlayerEvent.InteractEvent ev = new PlayerEvent.InteractEvent(handler.getPlayer(), 1, NpcAPI.Instance().getIEntity(event.getTarget()));
        event.setCanceled(EventHooks.onPlayerInteract(handler, ev));
        if (event.getItemStack().func_77973_b() == CustomItems.scripted_item && !event.isCanceled()) {
            final ItemScriptedWrapper isw = ItemScripted.GetWrapper(event.getItemStack());
            final ItemEvent.InteractEvent eve = new ItemEvent.InteractEvent(isw, handler.getPlayer(), 1, NpcAPI.Instance().getIEntity(event.getTarget()));
            event.setCanceled(EventHooks.onScriptItemInteract(isw, eve));
        }
    }
    
    @SubscribeEvent
    public void invoke(final PlayerInteractEvent.RightClickItem event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K || event.getHand() != EnumHand.MAIN_HAND || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        if (event.getEntityPlayer().func_184812_l_() && event.getEntityPlayer().func_70093_af() && event.getItemStack().func_77973_b() == CustomItems.scripted_item) {
            NoppesUtilServer.sendOpenGui(event.getEntityPlayer(), EnumGuiType.ScriptItem, null);
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        if (handler.hadInteract) {
            handler.hadInteract = false;
            return;
        }
        final PlayerEvent.InteractEvent ev = new PlayerEvent.InteractEvent(handler.getPlayer(), 0, null);
        event.setCanceled(EventHooks.onPlayerInteract(handler, ev));
        if (event.getItemStack().func_77973_b() == CustomItems.scripted_item && !event.isCanceled()) {
            final ItemScriptedWrapper isw = ItemScripted.GetWrapper(event.getItemStack());
            final ItemEvent.InteractEvent eve = new ItemEvent.InteractEvent(isw, handler.getPlayer(), 0, null);
            event.setCanceled(EventHooks.onScriptItemInteract(isw, eve));
        }
    }
    
    @SubscribeEvent
    public void invoke(final ArrowLooseEvent event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        final PlayerEvent.RangedLaunchedEvent ev = new PlayerEvent.RangedLaunchedEvent(handler.getPlayer());
        event.setCanceled(EventHooks.onPlayerRanged(handler, ev));
    }
    
    @SubscribeEvent
    public void invoke(final BlockEvent.BreakEvent event) {
        if (event.getPlayer().field_70170_p.field_72995_K || !(event.getWorld() instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getPlayer()).scriptData;
        final PlayerEvent.BreakEvent ev = new PlayerEvent.BreakEvent(handler.getPlayer(), NpcAPI.Instance().getIBlock(event.getWorld(), event.getPos()), event.getExpToDrop());
        event.setCanceled(EventHooks.onPlayerBreak(handler, ev));
        event.setExpToDrop(ev.exp);
    }
    
    @SubscribeEvent
    public void invoke(final ItemTossEvent event) {
        if (!(event.getPlayer().field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getPlayer()).scriptData;
        event.setCanceled(EventHooks.onPlayerToss(handler, event.getEntityItem()));
    }
    
    @SubscribeEvent
    public void invoke(final EntityItemPickupEvent event) {
        if (!(event.getEntityPlayer().field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        event.setCanceled(EventHooks.onPlayerPickUp(handler, event.getItem()));
    }
    
    @SubscribeEvent
    public void invoke(final PlayerContainerEvent.Open event) {
        if (!(event.getEntityPlayer().field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        EventHooks.onPlayerContainerOpen(handler, event.getContainer());
    }
    
    @SubscribeEvent
    public void invoke(final PlayerContainerEvent.Close event) {
        if (!(event.getEntityPlayer().field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.getEntityPlayer()).scriptData;
        EventHooks.onPlayerContainerClose(handler, event.getContainer());
    }
    
    @SubscribeEvent
    public void invoke(final LivingDeathEvent event) {
        if (!(event.getEntityLiving().field_70170_p instanceof WorldServer)) {
            return;
        }
        final Entity source = NoppesUtilServer.GetDamageSourcee(event.getSource());
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)event.getEntityLiving()).scriptData;
            EventHooks.onPlayerDeath(handler, event.getSource(), source);
        }
        if (source instanceof EntityPlayer) {
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)source).scriptData;
            EventHooks.onPlayerKills(handler, event.getEntityLiving());
        }
    }
    
    @SubscribeEvent
    public void invoke(final LivingHurtEvent event) {
        if (!(event.getEntityLiving().field_70170_p instanceof WorldServer)) {
            return;
        }
        final Entity source = NoppesUtilServer.GetDamageSourcee(event.getSource());
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)event.getEntityLiving()).scriptData;
            final PlayerEvent.DamagedEvent pevent = new PlayerEvent.DamagedEvent(handler.getPlayer(), source, event.getAmount(), event.getSource());
            event.setCanceled(EventHooks.onPlayerDamaged(handler, pevent));
            event.setAmount(pevent.damage);
        }
        if (source instanceof EntityPlayer) {
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)source).scriptData;
            final PlayerEvent.DamagedEntityEvent pevent2 = new PlayerEvent.DamagedEntityEvent(handler.getPlayer(), (Entity)event.getEntityLiving(), event.getAmount(), event.getSource());
            event.setCanceled(EventHooks.onPlayerDamagedEntity(handler, pevent2));
            event.setAmount(pevent2.damage);
        }
    }
    
    @SubscribeEvent
    public void invoke(final LivingAttackEvent event) {
        if (!(event.getEntityLiving().field_70170_p instanceof WorldServer)) {
            return;
        }
        final Entity source = NoppesUtilServer.GetDamageSourcee(event.getSource());
        if (source instanceof EntityPlayer) {
            final PlayerScriptData handler = PlayerData.get((EntityPlayer)source).scriptData;
            final ItemStack item = ((EntityPlayer)source).func_184614_ca();
            final IEntity target = NpcAPI.Instance().getIEntity((Entity)event.getEntityLiving());
            final PlayerEvent.AttackEvent ev = new PlayerEvent.AttackEvent(handler.getPlayer(), 1, target);
            event.setCanceled(EventHooks.onPlayerAttack(handler, ev));
            if (item.func_77973_b() == CustomItems.scripted_item && !event.isCanceled()) {
                final ItemScriptedWrapper isw = ItemScripted.GetWrapper(item);
                final ItemEvent.AttackEvent eve = new ItemEvent.AttackEvent(isw, handler.getPlayer(), 1, target);
                eve.setCanceled(event.isCanceled());
                event.setCanceled(EventHooks.onScriptItemAttack(isw, eve));
            }
        }
    }
    
    @SubscribeEvent
    public void invoke(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.player.field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.player).scriptData;
        EventHooks.onPlayerLogin(handler);
    }
    
    @SubscribeEvent
    public void invoke(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent event) {
        if (!(event.player.field_70170_p instanceof WorldServer)) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get(event.player).scriptData;
        EventHooks.onPlayerLogout(handler);
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void invoke(final ServerChatEvent event) {
        if (!(event.getPlayer().field_70170_p instanceof WorldServer) || event.getPlayer() == EntityNPCInterface.ChatEventPlayer) {
            return;
        }
        final PlayerScriptData handler = PlayerData.get((EntityPlayer)event.getPlayer()).scriptData;
        final String message = event.getMessage();
        final PlayerEvent.ChatEvent ev = new PlayerEvent.ChatEvent(handler.getPlayer(), event.getMessage());
        EventHooks.onPlayerChat(handler, ev);
        event.setCanceled(ev.isCanceled());
        if (!message.equals(ev.message)) {
            final TextComponentTranslation chat = new TextComponentTranslation("", new Object[0]);
            chat.func_150257_a(ForgeHooks.newChatWithLinks(ev.message));
            event.setComponent((ITextComponent)chat);
        }
    }
    
    public ScriptPlayerEventHandler registerForgeEvents() {
        final ForgeEventHandler handler = new ForgeEventHandler();
        try {
            final Method m = handler.getClass().getMethod("forgeEntity", Event.class);
            final Method register = MinecraftForge.EVENT_BUS.getClass().getDeclaredMethod("register", Class.class, Object.class, Method.class, ModContainer.class);
            register.setAccessible(true);
            final List<ClassPath.ClassInfo> list = new ArrayList<ClassPath.ClassInfo>((Collection<? extends ClassPath.ClassInfo>)ClassPath.from(this.getClass().getClassLoader()).getTopLevelClassesRecursive("net.minecraftforge.event"));
            list.addAll((Collection<? extends ClassPath.ClassInfo>)ClassPath.from(this.getClass().getClassLoader()).getTopLevelClassesRecursive("net.minecraftforge.fml.common"));
            for (final ClassPath.ClassInfo info : list) {
                final String name = info.getName();
                if (name.startsWith("net.minecraftforge.event.terraingen")) {
                    continue;
                }
                final Class infoClass = info.load();
                final List<Class> classes = new ArrayList<Class>(Arrays.asList(infoClass.getDeclaredClasses()));
                if (classes.isEmpty()) {
                    classes.add(infoClass);
                }
                for (final Class c : classes) {
                    if (!GenericEvent.class.isAssignableFrom(c) && !EntityEvent.EntityConstructing.class.isAssignableFrom(c) && !WorldEvent.PotentialSpawns.class.isAssignableFrom(c) && !TickEvent.RenderTickEvent.class.isAssignableFrom(c) && !TickEvent.ClientTickEvent.class.isAssignableFrom(c) && !GetCollisionBoxesEvent.class.isAssignableFrom(c) && !FMLNetworkEvent.ClientCustomPacketEvent.class.isAssignableFrom(c)) {
                        if (ItemTooltipEvent.class.isAssignableFrom(c)) {
                            continue;
                        }
                        if (!Event.class.isAssignableFrom(c) || Modifier.isAbstract(c.getModifiers()) || !Modifier.isPublic(c.getModifiers())) {
                            continue;
                        }
                        register.invoke(MinecraftForge.EVENT_BUS, c, handler, m, Loader.instance().activeModContainer());
                    }
                }
            }
            if (PixelmonHelper.Enabled) {
                try {
                    final Field f = ClassLoader.class.getDeclaredField("classes");
                    f.setAccessible(true);
                    final ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
                    final List<Class> classes2 = new ArrayList<Class>((Collection<? extends Class>)f.get(classLoader));
                    for (final Class c2 : classes2) {
                        if (c2.getName().startsWith("com.pixelmonmod.pixelmon.api.events") && Event.class.isAssignableFrom(c2) && !Modifier.isAbstract(c2.getModifiers()) && Modifier.isPublic(c2.getModifiers())) {
                            register.invoke(PixelmonHelper.EVENT_BUS, c2, handler, m, Loader.instance().activeModContainer());
                        }
                    }
                }
                catch (final Exception e) {
                    e.printStackTrace();
                }
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        return this;
    }
    
    public class ForgeEventHandler
    {
        @SubscribeEvent
        public void forgeEntity(final Event event) {
            if (CustomNpcs.Server == null || !ScriptController.Instance.forgeScripts.isEnabled()) {
                return;
            }
            if (event instanceof EntityEvent) {
                final EntityEvent ev = (EntityEvent)event;
                if (ev.getEntity() == null || !(ev.getEntity().field_70170_p instanceof WorldServer)) {
                    return;
                }
                EventHooks.onForgeEntityEvent(ev);
            }
            else if (event instanceof WorldEvent) {
                final WorldEvent ev2 = (WorldEvent)event;
                if (!(ev2.getWorld() instanceof WorldServer)) {
                    return;
                }
                EventHooks.onForgeWorldEvent(ev2);
            }
            else {
                if (event instanceof TickEvent && ((TickEvent)event).side == Side.CLIENT) {
                    return;
                }
                if (event instanceof net.minecraftforge.fml.common.gameevent.PlayerEvent) {
                    final net.minecraftforge.fml.common.gameevent.PlayerEvent ev3 = (net.minecraftforge.fml.common.gameevent.PlayerEvent)event;
                    if (!(ev3.player.field_70170_p instanceof WorldServer)) {
                        return;
                    }
                }
                EventHooks.onForgeEvent(new ForgeEvent(event), event);
            }
        }
    }
}
