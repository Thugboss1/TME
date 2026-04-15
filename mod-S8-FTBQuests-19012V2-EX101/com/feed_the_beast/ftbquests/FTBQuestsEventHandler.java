// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests;

import it.unimi.dsi.fastutil.ints.IntSet;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import it.unimi.dsi.fastutil.ints.IntSets;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import com.feed_the_beast.ftbquests.util.RayMatcher;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.FakePlayer;
import com.feed_the_beast.ftbquests.util.FTBQuestsInventoryListener;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import com.feed_the_beast.ftbquests.events.ClearFileCacheEvent;
import com.feed_the_beast.ftblib.events.FTBLibPreInitRegistryEvent;
import com.feed_the_beast.ftbquests.quest.reward.ToastReward;
import com.feed_the_beast.ftbquests.quest.reward.AdvancementReward;
import com.feed_the_beast.ftbquests.quest.reward.XPLevelsReward;
import com.feed_the_beast.ftbquests.quest.reward.XPReward;
import com.feed_the_beast.ftbquests.quest.reward.CustomReward;
import com.feed_the_beast.ftbquests.quest.reward.CommandReward;
import com.feed_the_beast.ftbquests.quest.reward.LootReward;
import com.feed_the_beast.ftbquests.quest.reward.RandomReward;
import com.feed_the_beast.ftbquests.quest.reward.ChoiceReward;
import com.feed_the_beast.ftbquests.quest.reward.FTBQuestsRewards;
import com.feed_the_beast.ftbquests.quest.reward.ItemReward;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.task.BiomeTask;
import com.feed_the_beast.ftbquests.quest.task.ObservationTask;
import com.feed_the_beast.ftbquests.quest.task.AdvancementTask;
import com.feed_the_beast.ftbquests.quest.task.CheckmarkTask;
import com.feed_the_beast.ftbquests.quest.task.LocationTask;
import com.feed_the_beast.ftbquests.quest.task.StatTask;
import com.feed_the_beast.ftbquests.quest.task.DimensionTask;
import com.feed_the_beast.ftbquests.quest.task.XPTask;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftbquests.quest.task.CustomTask;
import com.feed_the_beast.ftbquests.quest.task.ForgeEnergyTask;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import com.feed_the_beast.ftbquests.quest.task.FluidTask;
import com.feed_the_beast.ftbquests.quest.task.FTBQuestsTasks;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftbquests.quest.task.TaskType;
import com.feed_the_beast.ftbquests.item.ItemCustomIcon;
import com.feed_the_beast.ftbquests.item.ItemLootCrate;
import com.feed_the_beast.ftbquests.item.ItemQuestBook;
import com.feed_the_beast.ftbquests.block.ItemBlockBarrier;
import com.feed_the_beast.ftbquests.block.ItemBlockProgressScreen;
import com.feed_the_beast.ftbquests.block.ItemBlockDetector;
import net.minecraft.item.ItemBlock;
import com.feed_the_beast.ftbquests.block.ItemBlockTaskScreen;
import com.feed_the_beast.ftbquests.block.FTBQuestsBlocks;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.feed_the_beast.ftbquests.tile.TileRewardCollector;
import com.feed_the_beast.ftbquests.tile.TileQuestBarrier;
import com.feed_the_beast.ftbquests.tile.TileLootCrateOpener;
import com.feed_the_beast.ftbquests.tile.TileLootCrateStorage;
import com.feed_the_beast.ftbquests.tile.TileQuestChest;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenPart;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;
import com.feed_the_beast.ftbquests.tile.TileProgressDetector;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenPart;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftbquests.block.BlockRewardCollector;
import com.feed_the_beast.ftbquests.block.BlockQuestBarrier;
import com.feed_the_beast.ftbquests.block.BlockLootCrateOpener;
import com.feed_the_beast.ftbquests.block.BlockLootCrateStorage;
import com.feed_the_beast.ftbquests.block.BlockQuestChest;
import com.feed_the_beast.ftbquests.block.BlockProgressScreenPart;
import com.feed_the_beast.ftbquests.block.BlockProgressScreen;
import com.feed_the_beast.ftbquests.block.BlockDetector;
import com.feed_the_beast.ftbquests.block.BlockProgressDetector;
import com.feed_the_beast.ftbquests.block.BlockTaskScreenPart;
import com.feed_the_beast.ftbquests.block.BlockTaskScreen;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import com.feed_the_beast.ftbquests.quest.task.InteractionTask;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.task.KillTask;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftbquests")
public class FTBQuestsEventHandler
{
    private static List<KillTask> killTasks;
    private static List<Task> autoSubmitTasks;
    private static List<InteractionTask> interactionTasks;
    
    private static Block withName(final Block block, final String name) {
        block.func_149647_a(FTBQuests.TAB);
        block.setRegistryName(name);
        block.func_149663_c("ftbquests." + name);
        return block;
    }
    
    private static Item withName(final Item item, final String name) {
        item.func_77637_a(FTBQuests.TAB);
        item.setRegistryName(name);
        item.func_77655_b("ftbquests." + name);
        return item;
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Block[] { withName((Block)new BlockTaskScreen(), "screen"), withName((Block)new BlockTaskScreenPart(), "screen_part"), withName(new BlockProgressDetector(), "progress_detector"), withName(new BlockDetector(), "detector"), withName((Block)new BlockProgressScreen(), "progress_screen"), withName((Block)new BlockProgressScreenPart(), "progress_screen_part"), withName((Block)new BlockQuestChest(), "chest"), withName((Block)new BlockLootCrateStorage(), "loot_crate_storage"), withName((Block)new BlockLootCrateOpener(), "loot_crate_opener"), withName(new BlockQuestBarrier(), "barrier"), withName((Block)new BlockRewardCollector(), "reward_collector") });
        GameRegistry.registerTileEntity((Class)TileTaskScreenCore.class, new ResourceLocation("ftbquests", "screen_core"));
        GameRegistry.registerTileEntity((Class)TileTaskScreenPart.class, new ResourceLocation("ftbquests", "screen_part"));
        GameRegistry.registerTileEntity((Class)TileProgressDetector.class, new ResourceLocation("ftbquests", "progress_detector"));
        GameRegistry.registerTileEntity((Class)TileProgressScreenCore.class, new ResourceLocation("ftbquests", "progress_screen_core"));
        GameRegistry.registerTileEntity((Class)TileProgressScreenPart.class, new ResourceLocation("ftbquests", "progress_screen_part"));
        GameRegistry.registerTileEntity((Class)TileQuestChest.class, new ResourceLocation("ftbquests", "chest"));
        GameRegistry.registerTileEntity((Class)TileLootCrateStorage.class, new ResourceLocation("ftbquests", "loot_crate_storage"));
        GameRegistry.registerTileEntity((Class)TileLootCrateOpener.class, new ResourceLocation("ftbquests", "loot_crate_opener"));
        GameRegistry.registerTileEntity((Class)TileQuestBarrier.class, new ResourceLocation("ftbquests", "barrier"));
        GameRegistry.registerTileEntity((Class)TileRewardCollector.class, new ResourceLocation("ftbquests", "reward_collector"));
        for (final BlockDetector.Variant variant : BlockDetector.Variant.VALUES) {
            GameRegistry.registerTileEntity((Class)variant.clazz, new ResourceLocation("ftbquests", variant.func_176610_l() + "_detector"));
        }
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemBlockTaskScreen(FTBQuestsBlocks.SCREEN).setRegistryName("screen"), (Item)new ItemBlock(FTBQuestsBlocks.PROGRESS_DETECTOR).setRegistryName("progress_detector"), (Item)new ItemBlockDetector(FTBQuestsBlocks.DETECTOR).setRegistryName("detector"), (Item)new ItemBlockProgressScreen(FTBQuestsBlocks.PROGRESS_SCREEN).setRegistryName("progress_screen"), (Item)new ItemBlock(FTBQuestsBlocks.CHEST).setRegistryName("chest"), (Item)new ItemBlock(FTBQuestsBlocks.LOOT_CRATE_STORAGE).setRegistryName("loot_crate_storage"), (Item)new ItemBlock(FTBQuestsBlocks.LOOT_CRATE_OPENER).setRegistryName("loot_crate_opener"), (Item)new ItemBlockBarrier(FTBQuestsBlocks.BARRIER).setRegistryName("barrier"), (Item)new ItemBlock(FTBQuestsBlocks.REWARD_COLLECTOR).setRegistryName("reward_collector"), withName(new ItemQuestBook(), "book"), withName(new ItemLootCrate(), "lootcrate"), withName(new ItemCustomIcon(), "custom_icon") });
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new TaskType[] { FTBQuestsTasks.ITEM = ((TaskType)new TaskType(ItemTask::new).setRegistryName("item")).setIcon(Icon.getIcon("minecraft:items/diamond")), FTBQuestsTasks.FLUID = ((TaskType)new TaskType(FluidTask::new).setRegistryName("fluid")).setIcon(Icon.getIcon(FluidRegistry.WATER.getStill(new FluidStack(FluidRegistry.WATER, 1000)).toString()).combineWith(Icon.getIcon(FluidTask.TANK_TEXTURE.toString()))), FTBQuestsTasks.FORGE_ENERGY = ((TaskType)new TaskType(ForgeEnergyTask::new).setRegistryName("forge_energy")).setIcon(Icon.getIcon(ForgeEnergyTask.EMPTY_TEXTURE.toString()).combineWith(Icon.getIcon(ForgeEnergyTask.FULL_TEXTURE.toString()))), FTBQuestsTasks.CUSTOM = ((TaskType)new TaskType(CustomTask::new).setRegistryName("custom")).setIcon(GuiIcons.COLOR_HSB), FTBQuestsTasks.XP = ((TaskType)new TaskType(XPTask::new).setRegistryName("xp")).setIcon(Icon.getIcon("minecraft:items/experience_bottle")), FTBQuestsTasks.DIMENSION = ((TaskType)new TaskType(DimensionTask::new).setRegistryName("dimension")).setIcon(Icon.getIcon("minecraft:blocks/portal")), FTBQuestsTasks.STAT = ((TaskType)new TaskType(StatTask::new).setRegistryName("stat")).setIcon(Icon.getIcon("minecraft:items/iron_sword")), FTBQuestsTasks.KILL = ((TaskType)new TaskType(KillTask::new).setRegistryName("kill")).setIcon(Icon.getIcon("minecraft:items/diamond_sword")), FTBQuestsTasks.LOCATION = ((TaskType)new TaskType(LocationTask::new).setRegistryName("location")).setIcon(Icon.getIcon("minecraft:items/compass_00")), FTBQuestsTasks.CHECKMARK = ((TaskType)new TaskType(CheckmarkTask::new).setRegistryName("checkmark")).setIcon(GuiIcons.ACCEPT_GRAY), FTBQuestsTasks.ADVANCEMENT = ((TaskType)new TaskType(AdvancementTask::new).setRegistryName("advancement")).setIcon(Icon.getIcon("minecraft:items/wheat")), FTBQuestsTasks.OBSERVATION = ((TaskType)new TaskType(ObservationTask::new).setRegistryName("observation")).setIcon(GuiIcons.ART), FTBQuestsTasks.INTERACTION = ((TaskType)new TaskType(InteractionTask::new).setRegistryName("interaction")).setIcon(GuiIcons.BELL), FTBQuestsTasks.BIOME = ((TaskType)new TaskType(BiomeTask::new).setRegistryName("biome")).setIcon(Icon.getIcon("minecraft:blocks/sapling_oak")) });
        FTBQuests.PROXY.setTaskGuiProviders();
    }
    
    @SubscribeEvent
    public static void registerRewards(final RegistryEvent.Register<RewardType> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new RewardType[] { FTBQuestsRewards.ITEM = ((RewardType)new RewardType(ItemReward::new).setRegistryName("item")).setIcon(Icon.getIcon("minecraft:items/diamond")), FTBQuestsRewards.CHOICE = ((RewardType)new RewardType(ChoiceReward::new).setRegistryName("choice")).setIcon(GuiIcons.COLOR_RGB).setExcludeFromListRewards(true), FTBQuestsRewards.RANDOM = ((RewardType)new RewardType(RandomReward::new).setRegistryName("random")).setIcon(GuiIcons.DICE).setExcludeFromListRewards(true), FTBQuestsRewards.LOOT = ((RewardType)new RewardType(LootReward::new).setRegistryName("loot")).setIcon(GuiIcons.MONEY_BAG).setExcludeFromListRewards(true), FTBQuestsRewards.COMMAND = ((RewardType)new RewardType(CommandReward::new).setRegistryName("command")).setIcon(Icon.getIcon("minecraft:blocks/command_block_back")), FTBQuestsRewards.CUSTOM = ((RewardType)new RewardType(CustomReward::new).setRegistryName("custom")).setIcon(GuiIcons.COLOR_HSB), FTBQuestsRewards.XP = ((RewardType)new RewardType(XPReward::new).setRegistryName("xp")).setIcon(Icon.getIcon("minecraft:items/experience_bottle")), FTBQuestsRewards.XP_LEVELS = ((RewardType)new RewardType(XPLevelsReward::new).setRegistryName("xp_levels")).setIcon(Icon.getIcon("minecraft:items/experience_bottle")), FTBQuestsRewards.ADVANCEMENT = ((RewardType)new RewardType(AdvancementReward::new).setRegistryName("advancement")).setIcon(Icon.getIcon("minecraft:items/wheat")), FTBQuestsRewards.TOAST = ((RewardType)new RewardType(ToastReward::new).setRegistryName("toast")).setIcon(Icon.getIcon("minecraft:items/sign")) });
        FTBQuests.PROXY.setRewardGuiProviders();
    }
    
    @SubscribeEvent
    public static void registerFTBLib(final FTBLibPreInitRegistryEvent event) {
        event.getRegistry().registerConfigValueProvider("ftbquests_object", () -> new ConfigQuestObject(ClientQuestFile.INSTANCE, 0, (IntSet)IntSets.EMPTY_SET));
    }
    
    @SubscribeEvent
    public static void onFileCacheClear(final ClearFileCacheEvent event) {
        FTBQuestsEventHandler.killTasks = null;
        FTBQuestsEventHandler.autoSubmitTasks = null;
        FTBQuestsEventHandler.interactionTasks = null;
    }
    
    @SubscribeEvent
    public static void onLivingDrops(final LivingDropsEvent event) {
        final EntityLivingBase e = event.getEntityLiving();
        if (e.field_70170_p.field_72995_K || e instanceof EntityPlayer) {
            return;
        }
        if (ServerQuestFile.INSTANCE == null || !ServerQuestFile.INSTANCE.dropLootCrates) {
            return;
        }
        final LootCrate crate = ServerQuestFile.INSTANCE.getRandomLootCrate((Entity)e, e.field_70170_p.field_73012_v);
        if (crate != null) {
            final EntityItem ei = new EntityItem(e.field_70170_p, e.field_70165_t, e.field_70163_u, e.field_70161_v, crate.createStack());
            ei.func_174867_a(10);
            event.getDrops().add(ei);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerKill(final LivingDeathEvent event) {
        if (event.getSource().func_76346_g() instanceof EntityPlayerMP) {
            if (FTBQuestsEventHandler.killTasks == null) {
                FTBQuestsEventHandler.killTasks = ServerQuestFile.INSTANCE.collect(KillTask.class);
            }
            if (FTBQuestsEventHandler.killTasks.isEmpty()) {
                return;
            }
            final EntityPlayerMP player = (EntityPlayerMP)event.getSource().func_76346_g();
            final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
            if (data == null) {
                return;
            }
            for (final KillTask task : FTBQuestsEventHandler.killTasks) {
                final TaskData taskData = data.getTaskData(task);
                if (taskData.progress < task.getMaxProgress() && task.quest.canStartTasks(data)) {
                    ((KillTask.Data)taskData).kill(event.getEntityLiving());
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.player.field_70170_p.field_72995_K && ServerQuestFile.INSTANCE != null) {
            if (FTBQuestsEventHandler.autoSubmitTasks == null) {
                FTBQuestsEventHandler.autoSubmitTasks = ServerQuestFile.INSTANCE.collect(Task.class, o -> o instanceof Task && ((Task)o).autoSubmitOnPlayerTick() > 0);
            }
            if (FTBQuestsEventHandler.autoSubmitTasks.isEmpty()) {
                return;
            }
            final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)event.player);
            if (data == null) {
                return;
            }
            if (FTBQuestsEventHandler.autoSubmitTasks == null || FTBQuestsEventHandler.autoSubmitTasks.isEmpty()) {
                return;
            }
            final long t = event.player.field_70170_p.func_82737_E();
            for (final Task task : FTBQuestsEventHandler.autoSubmitTasks) {
                final long d = task.autoSubmitOnPlayerTick();
                if (d > 0L && t % d == 0L) {
                    final TaskData taskData = data.getTaskData(task);
                    if (taskData.isComplete() || !task.quest.canStartTasks(data)) {
                        continue;
                    }
                    taskData.submitTask((EntityPlayerMP)event.player);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onItemCrafted(final PlayerEvent.ItemCraftedEvent event) {
        if (event.player instanceof EntityPlayerMP && !event.crafting.func_190926_b()) {
            FTBQuestsInventoryListener.detect((EntityPlayerMP)event.player, event.crafting, 0);
        }
    }
    
    @SubscribeEvent
    public static void onItemSmelt(final PlayerEvent.ItemSmeltedEvent event) {
        if (event.player instanceof EntityPlayerMP && !event.smelting.func_190926_b()) {
            FTBQuestsInventoryListener.detect((EntityPlayerMP)event.player, event.smelting, 0);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        if (!event.isWasDeath()) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final EntityPlayer oldPlayer = event.getOriginal();
        if (player instanceof FakePlayer || player.field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            return;
        }
        for (int i = 0; i < oldPlayer.field_71071_by.field_70462_a.size(); ++i) {
            final ItemStack stack = (ItemStack)oldPlayer.field_71071_by.field_70462_a.get(i);
            if (stack.func_77973_b() == FTBQuestsItems.BOOK && player.func_191521_c(stack)) {
                oldPlayer.field_71071_by.field_70462_a.set(i, (Object)ItemStack.field_190927_a);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onPlayerDropsEvent(final PlayerDropsEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player instanceof FakePlayer || player.field_70170_p.func_82736_K().func_82766_b("keepInventory")) {
            return;
        }
        final Iterator<EntityItem> iterator = event.getDrops().listIterator();
        while (iterator.hasNext()) {
            final EntityItem drop = iterator.next();
            final ItemStack stack = drop.func_92059_d();
            if (stack.func_77973_b() == FTBQuestsItems.BOOK && player.func_191521_c(stack)) {
                iterator.remove();
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onBlockRightClick(final PlayerInteractEvent.RightClickBlock event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (FTBQuestsEventHandler.interactionTasks == null) {
            FTBQuestsEventHandler.interactionTasks = ServerQuestFile.INSTANCE.collect(InteractionTask.class);
        }
        if (FTBQuestsEventHandler.interactionTasks.isEmpty()) {
            return;
        }
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)event.getEntityPlayer());
        if (data == null) {
            return;
        }
        final RayMatcher.Data matcherData = RayMatcher.Data.get(event.getWorld().func_180495_p(event.getPos()), event.getWorld().func_175625_s(event.getPos()), null);
        for (final InteractionTask task : FTBQuestsEventHandler.interactionTasks) {
            final TaskData taskData = data.getTaskData(task);
            if (!taskData.isComplete() && task.matcher.matches(matcherData) && task.quest.canStartTasks(data)) {
                taskData.submitTask((EntityPlayerMP)event.getEntityPlayer());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onEntityRightClick(final PlayerInteractEvent.EntityInteract event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        if (FTBQuestsEventHandler.interactionTasks == null) {
            FTBQuestsEventHandler.interactionTasks = ServerQuestFile.INSTANCE.collect(InteractionTask.class);
        }
        if (FTBQuestsEventHandler.interactionTasks.isEmpty()) {
            return;
        }
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)event.getEntityPlayer());
        if (data == null) {
            return;
        }
        final RayMatcher.Data matcherData = RayMatcher.Data.get(BlockUtils.AIR_STATE, null, event.getTarget());
        for (final InteractionTask task : FTBQuestsEventHandler.interactionTasks) {
            final TaskData taskData = data.getTaskData(task);
            if (!taskData.isComplete() && task.matcher.matches(matcherData) && task.quest.canStartTasks(data)) {
                taskData.submitTask((EntityPlayerMP)event.getEntityPlayer());
            }
        }
    }
    
    static {
        FTBQuestsEventHandler.killTasks = null;
        FTBQuestsEventHandler.autoSubmitTasks = null;
        FTBQuestsEventHandler.interactionTasks = null;
    }
}
