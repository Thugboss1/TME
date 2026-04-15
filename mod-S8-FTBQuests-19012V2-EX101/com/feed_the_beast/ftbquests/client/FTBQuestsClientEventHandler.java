// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import com.feed_the_beast.ftbquests.quest.loot.LootCrate;
import com.feed_the_beast.ftbquests.item.ItemLootCrate;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.IntIterator;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperties;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.net.MessageSubmitTask;
import net.minecraft.world.World;
import com.feed_the_beast.ftbquests.util.RayMatcher;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import com.feed_the_beast.ftblib.events.client.CustomClickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import com.feed_the_beast.ftbquests.events.ClearFileCacheEvent;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftblib.events.SidebarButtonCreatedEvent;
import net.minecraftforge.client.event.ColorHandlerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.feed_the_beast.ftbquests.tile.TileRewardCollector;
import com.feed_the_beast.ftbquests.tile.TilePlayerDetector;
import com.feed_the_beast.ftbquests.tile.TileProgressScreenCore;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.feed_the_beast.ftbquests.tile.TileTaskScreenCore;
import com.feed_the_beast.ftbquests.block.BlockDetector;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import com.feed_the_beast.ftbquests.quest.task.ObservationTask;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftbquests", value = { Side.CLIENT })
public class FTBQuestsClientEventHandler
{
    private static final ResourceLocation QUESTS_BUTTON;
    public static TextureAtlasSprite inputBlockSprite;
    private static List<ObservationTask> observationTasks;
    private static ObservationTask currentlyObserving;
    private static int currentlyObservingTime;
    
    private static void addModel(final Item item, final String variant) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), variant));
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        addModel(FTBQuestsItems.SCREEN, "facing=north");
        addModel(FTBQuestsItems.PROGRESS_DETECTOR, "normal");
        for (final BlockDetector.Variant variant : BlockDetector.Variant.VALUES) {
            ModelLoader.setCustomModelResourceLocation(FTBQuestsItems.DETECTOR, variant.ordinal(), new ModelResourceLocation(FTBQuestsItems.DETECTOR.getRegistryName(), "variant=" + variant.func_176610_l()));
        }
        addModel(FTBQuestsItems.PROGRESS_SCREEN, "facing=north");
        addModel(FTBQuestsItems.CHEST, "facing=north");
        addModel(FTBQuestsItems.LOOT_CRATE_STORAGE, "normal");
        addModel(FTBQuestsItems.LOOT_CRATE_OPENER, "normal");
        addModel(FTBQuestsItems.BARRIER, "completed=false");
        addModel(FTBQuestsItems.REWARD_COLLECTOR, "normal");
        addModel(FTBQuestsItems.BOOK, "inventory");
        addModel(FTBQuestsItems.LOOTCRATE, "inventory");
        addModel(FTBQuestsItems.CUSTOM_ICON, "inventory");
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileTaskScreenCore.class, (TileEntitySpecialRenderer)new RenderTaskScreen());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileProgressScreenCore.class, (TileEntitySpecialRenderer)new RenderProgressScreen());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePlayerDetector.class, (TileEntitySpecialRenderer)new RenderPlayerDetector());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileRewardCollector.class, (TileEntitySpecialRenderer)new RenderRewardCollector());
    }
    
    @SubscribeEvent
    public static void registerItemColors(final ColorHandlerEvent.Item event) {
        event.getItemColors().func_186730_a((stack, tintIndex) -> {
            final LootCrate crate = ItemLootCrate.getCrate(null, stack);
            return (crate == null) ? -1 : (0xFF000000 | crate.color.rgb());
        }, new Item[] { FTBQuestsItems.LOOTCRATE });
    }
    
    @SubscribeEvent
    public static void onSidebarButtonCreated(final SidebarButtonCreatedEvent event) {
        if (event.getButton().id.equals((Object)FTBQuestsClientEventHandler.QUESTS_BUTTON)) {
            event.getButton().setCustomTextHandler(() -> {
                if (ClientQuestFile.exists()) {
                    if (!ClientQuestFile.existsWithTeam()) {
                        return "[!]";
                    }
                    else {
                        final int r = ClientQuestFile.INSTANCE.getUnclaimedRewards(Minecraft.func_71410_x().field_71439_g.func_110124_au(), ClientQuestFile.INSTANCE.self, true);
                        if (r > 0) {
                            return Integer.toString(r);
                        }
                    }
                }
                return "";
            });
            event.getButton().setTooltipHandler(list -> {
                if (ClientQuestFile.exists() && !ClientQuestFile.existsWithTeam()) {
                    list.add(TextFormatting.GRAY + I18n.func_135052_a("sidebar_button.ftbquests.quests.no_team", new Object[0]));
                }
            });
        }
    }
    
    @SubscribeEvent
    public static void onFileCacheClear(final ClearFileCacheEvent event) {
        FTBQuestsClientEventHandler.observationTasks = null;
    }
    
    @SubscribeEvent
    public static void onKeyEvent(final InputEvent.KeyInputEvent event) {
        if (FTBQuestsClient.KEY_QUESTS.func_151468_f()) {
            ClientQuestFile.INSTANCE.openQuestGui((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
        }
    }
    
    @SubscribeEvent
    public static void onCustomClick(final CustomClickEvent event) {
        if (event.getID().func_110624_b().equals("ftbquests") && "open_gui".equals(event.getID().func_110623_a())) {
            ClientQuestFile.INSTANCE.openQuestGui((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onTextureStitchPre(final TextureStitchEvent.Pre event) {
        FTBQuestsClientEventHandler.inputBlockSprite = event.getMap().func_174942_a(new ResourceLocation("ftbquests", "blocks/screen_front_input"));
    }
    
    @SubscribeEvent
    public static void onClientTick(final TickEvent.ClientTickEvent event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.phase == TickEvent.Phase.START && mc.field_71441_e != null && ClientQuestFile.existsWithTeam()) {
            if (FTBQuestsClientEventHandler.observationTasks == null) {
                FTBQuestsClientEventHandler.observationTasks = ClientQuestFile.INSTANCE.collect(ObservationTask.class);
            }
            if (FTBQuestsClientEventHandler.observationTasks.isEmpty()) {
                return;
            }
            FTBQuestsClientEventHandler.currentlyObserving = null;
            final RayMatcher.Data data = RayMatcher.Data.get((World)mc.field_71441_e, mc.field_71476_x);
            for (final ObservationTask task : FTBQuestsClientEventHandler.observationTasks) {
                if (!task.isComplete(ClientQuestFile.INSTANCE.self) && task.matcher.matches(data) && task.quest.canStartTasks(ClientQuestFile.INSTANCE.self)) {
                    FTBQuestsClientEventHandler.currentlyObserving = task;
                    break;
                }
            }
            if (FTBQuestsClientEventHandler.currentlyObserving != null) {
                if (!mc.func_147113_T()) {
                    ++FTBQuestsClientEventHandler.currentlyObservingTime;
                }
                if (FTBQuestsClientEventHandler.currentlyObservingTime >= FTBQuestsClientEventHandler.currentlyObserving.timer.ticks()) {
                    new MessageSubmitTask(FTBQuestsClientEventHandler.currentlyObserving.id).sendToServer();
                    ClientQuestFile.INSTANCE.self.getTaskData(FTBQuestsClientEventHandler.currentlyObserving).addProgress(1L);
                    FTBQuestsClientEventHandler.currentlyObserving = null;
                    FTBQuestsClientEventHandler.currentlyObservingTime = 0;
                }
            }
            else {
                FTBQuestsClientEventHandler.currentlyObservingTime = 0;
            }
        }
    }
    
    @SubscribeEvent
    public static void onScreenRender(final RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL || !ClientQuestFile.existsWithTeam()) {
            return;
        }
        GlStateManager.func_179147_l();
        final Minecraft mc = Minecraft.func_71410_x();
        final int cy = event.getResolution().func_78328_b() / 2;
        if (FTBQuestsClientEventHandler.currentlyObserving != null) {
            final int cx = event.getResolution().func_78326_a() / 2;
            final String cot = TextFormatting.UNDERLINE.toString() + TextFormatting.YELLOW + FTBQuestsClientEventHandler.currentlyObserving.getTitle();
            final int sw = mc.field_71466_p.func_78256_a(cot);
            final int bw = Math.max(sw, 100);
            Color4I.DARK_GRAY.withAlpha(130).draw(cx - bw / 2 - 3, cy - 63, bw + 6, 29);
            GuiHelper.drawHollowRect(cx - bw / 2 - 3, cy - 63, bw + 6, 29, Color4I.DARK_GRAY, false);
            mc.field_71466_p.func_175063_a(cot, (float)(cx - sw / 2), (float)(cy - 60), 16777215);
            final double completed = (FTBQuestsClientEventHandler.currentlyObservingTime + event.getPartialTicks()) / (double)FTBQuestsClientEventHandler.currentlyObserving.timer.ticks();
            GuiHelper.drawHollowRect(cx - bw / 2, cy - 49, bw, 12, Color4I.DARK_GRAY, false);
            Color4I.LIGHT_BLUE.withAlpha(130).draw(cx - bw / 2 + 1, cy - 48, (int)((bw - 2.0) * completed), 10);
            final String cop = FTBQuestsClientEventHandler.currentlyObservingTime * 100L / FTBQuestsClientEventHandler.currentlyObserving.timer.ticks() + "%";
            mc.field_71466_p.func_175063_a(cop, (float)(cx - mc.field_71466_p.func_78256_a(cop) / 2), (float)(cy - 47), 16777215);
        }
        if (!ClientQuestFile.INSTANCE.pinnedQuests.isEmpty()) {
            final List<String> list = new ArrayList<String>();
            boolean first = true;
            if (ClientQuestFile.INSTANCE.pinnedQuests.contains(1)) {
                for (final Chapter chapter : ClientQuestFile.INSTANCE.chapters) {
                    for (final Quest quest : chapter.quests) {
                        if (!quest.isComplete(ClientQuestFile.INSTANCE.self) && quest.canStartTasks(ClientQuestFile.INSTANCE.self)) {
                            if (first) {
                                first = false;
                            }
                            else {
                                list.add("");
                            }
                            list.add(TextFormatting.BOLD + mc.field_71466_p.func_78269_a(quest.getTitle(), 160) + " " + TextFormatting.DARK_AQUA + quest.getRelativeProgress(ClientQuestFile.INSTANCE.self) + "%");
                            for (final Task task : quest.tasks) {
                                if (!task.isComplete(ClientQuestFile.INSTANCE.self)) {
                                    list.add(TextFormatting.GRAY + mc.field_71466_p.func_78269_a(task.getTitle(), 160) + " " + TextFormatting.GREEN + ClientQuestFile.INSTANCE.self.getTaskData(task).getProgressString() + "/" + task.getMaxProgressString());
                                }
                            }
                        }
                    }
                }
            }
            else {
                for (final int q : ClientQuestFile.INSTANCE.pinnedQuests) {
                    final Quest quest2 = ClientQuestFile.INSTANCE.getQuest(q);
                    if (quest2 != null) {
                        if (first) {
                            first = false;
                        }
                        else {
                            list.add("");
                        }
                        if (quest2.isComplete(ClientQuestFile.INSTANCE.self)) {
                            list.add(TextFormatting.BOLD.toString() + TextFormatting.GREEN + mc.field_71466_p.func_78269_a(quest2.getTitle(), 160) + TextFormatting.DARK_GREEN + " 100%");
                        }
                        else {
                            list.add(TextFormatting.BOLD + mc.field_71466_p.func_78269_a(quest2.getTitle(), 160) + " " + TextFormatting.DARK_AQUA + quest2.getRelativeProgress(ClientQuestFile.INSTANCE.self) + "%");
                            for (final Task task2 : quest2.tasks) {
                                if (!task2.isComplete(ClientQuestFile.INSTANCE.self)) {
                                    list.add(TextFormatting.GRAY + mc.field_71466_p.func_78269_a(task2.getTitle(), 160) + " " + TextFormatting.GREEN + ClientQuestFile.INSTANCE.self.getTaskData(task2).getProgressString() + "/" + task2.getMaxProgressString());
                                }
                            }
                        }
                    }
                }
            }
            if (!list.isEmpty()) {
                int mw = 0;
                for (final String s : list) {
                    mw = Math.max(mw, mc.field_71466_p.func_78256_a(s));
                }
                final double scale = ThemeProperties.PINNED_QUEST_SIZE.get(ClientQuestFile.INSTANCE);
                GlStateManager.func_179094_E();
                GlStateManager.func_179137_b(event.getResolution().func_78326_a() - mw * scale - 8.0, cy - list.size() * 4.5 * scale, 100.0);
                GlStateManager.func_179139_a(scale, scale, 1.0);
                Color4I.BLACK.withAlpha(100).draw(0, 0, mw + 8, list.size() * 9 + 8);
                for (int i = 0; i < list.size(); ++i) {
                    mc.field_71466_p.func_175063_a((String)list.get(i), 4.0f, (float)(i * 9 + 4), -1);
                }
                GlStateManager.func_179121_F();
            }
        }
    }
    
    static {
        QUESTS_BUTTON = new ResourceLocation("ftbquests", "quests");
        FTBQuestsClientEventHandler.observationTasks = null;
        FTBQuestsClientEventHandler.currentlyObserving = null;
        FTBQuestsClientEventHandler.currentlyObservingTime = 0;
    }
}
