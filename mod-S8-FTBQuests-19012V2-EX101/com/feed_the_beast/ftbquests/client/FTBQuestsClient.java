// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.client;

import net.minecraftforge.fluids.Fluid;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftbquests.quest.reward.XPReward;
import com.feed_the_beast.ftbquests.quest.reward.XPLevelsReward;
import java.util.function.Consumer;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftbquests.net.MessageSetCustomIcon;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import com.feed_the_beast.ftblib.lib.config.ConfigString;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigInt;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
import com.feed_the_beast.ftbquests.quest.reward.ItemReward;
import com.feed_the_beast.ftbquests.quest.reward.FTBQuestsRewards;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.tileentity.TileEntityStructure;
import net.minecraft.util.math.RayTraceResult;
import com.feed_the_beast.ftbquests.quest.task.LocationTask;
import com.feed_the_beast.ftbquests.quest.task.DimensionTask;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiSelectFluid;
import com.feed_the_beast.ftbquests.quest.task.FluidTask;
import net.minecraftforge.fluids.FluidRegistry;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiSelectItemStack;
import com.latmod.mods.itemfilters.filters.NBTMatchingMode;
import net.minecraftforge.items.ItemHandlerHelper;
import com.feed_the_beast.ftbquests.quest.task.ItemTask;
import com.feed_the_beast.ftbquests.quest.task.FTBQuestsTasks;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import com.feed_the_beast.ftbquests.quest.theme.ThemeLoader;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.KeyConflictContext;
import java.util.regex.Matcher;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.KeyBinding;
import java.util.regex.Pattern;
import com.feed_the_beast.ftbquests.FTBQuestsCommon;

public class FTBQuestsClient extends FTBQuestsCommon
{
    private static final Pattern I18N_PATTERN;
    public static KeyBinding KEY_QUESTS;
    
    public static String addI18nAndColors(String text) {
        if (text.isEmpty()) {
            return text;
        }
        for (Matcher i18nMatcher = FTBQuestsClient.I18N_PATTERN.matcher(text); i18nMatcher.find(); i18nMatcher = FTBQuestsClient.I18N_PATTERN.matcher(text)) {
            i18nMatcher.reset();
            final StringBuffer sb = new StringBuffer(text.length());
            while (i18nMatcher.find()) {
                i18nMatcher.appendReplacement(sb, I18n.func_135052_a(i18nMatcher.group(1), new Object[0]));
            }
            i18nMatcher.appendTail(sb);
            text = sb.toString();
        }
        text = StringUtils.addFormatting(text.trim());
        if (StringUtils.unformatted(text).isEmpty()) {
            return "";
        }
        return text;
    }
    
    @Override
    public void preInit() {
        ClientRegistry.registerKeyBinding(FTBQuestsClient.KEY_QUESTS = new KeyBinding("key.ftbquests.quests", (IKeyConflictContext)KeyConflictContext.IN_GAME, KeyModifier.NONE, 0, "key.categories.ftbmods"));
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new QuestFileCacheReloader());
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)new ThemeLoader());
    }
    
    @Nullable
    @Override
    public QuestFile getQuestFile(@Nullable final World world) {
        return this.getQuestFile((world == null) ? FMLCommonHandler.instance().getEffectiveSide().isClient() : world.field_72995_K);
    }
    
    @Nullable
    @Override
    public QuestFile getQuestFile(final boolean clientSide) {
        return clientSide ? ClientQuestFile.INSTANCE : ServerQuestFile.INSTANCE;
    }
    
    @Override
    public void setTaskGuiProviders() {
        FTBQuestsTasks.ITEM.setGuiProvider((gui, quest, callback) -> new GuiSelectItemStack(gui, stack -> {
            if (!stack.func_190926_b()) {
                final ItemTask itemTask = new ItemTask(quest);
                itemTask.items.add(ItemHandlerHelper.copyStackWithSize(stack, 1));
                itemTask.count = stack.func_190916_E();
                if (!stack.func_77985_e()) {
                    itemTask.nbtMode = NBTMatchingMode.IGNORE;
                    itemTask.ignoreDamage = !stack.func_77981_g();
                }
                callback.accept(itemTask);
            }
        }).openGui());
        FTBQuestsTasks.FLUID.setGuiProvider((gui, quest, callback) -> new GuiSelectFluid(gui, () -> FluidRegistry.WATER, fluid -> {
            if (fluid != null) {
                final FluidTask fluidTask = new FluidTask(quest);
                fluidTask.fluid = fluid;
                callback.accept(fluidTask);
            }
        }).openGui());
        FTBQuestsTasks.DIMENSION.setGuiProvider((gui, quest, callback) -> {
            final DimensionTask task = new DimensionTask(quest);
            task.dimension = Minecraft.func_71410_x().field_71441_e.field_73011_w.getDimension();
            callback.accept(task);
            return;
        });
        FTBQuestsTasks.LOCATION.setGuiProvider((gui, quest, callback) -> {
            final LocationTask task2 = new LocationTask(quest);
            final Minecraft mc = Minecraft.func_71410_x();
            if (mc.field_71476_x != null && mc.field_71476_x.field_72313_a == RayTraceResult.Type.BLOCK) {
                final TileEntity tileEntity = mc.field_71441_e.func_175625_s(mc.field_71476_x.func_178782_a());
                if (tileEntity instanceof TileEntityStructure) {
                    final BlockPos pos = ((TileEntityStructure)tileEntity).func_189711_e();
                    final BlockPos size = ((TileEntityStructure)tileEntity).func_189717_g();
                    task2.dimension = mc.field_71441_e.field_73011_w.getDimension();
                    task2.x = pos.func_177958_n() + tileEntity.func_174877_v().func_177958_n();
                    task2.y = pos.func_177956_o() + tileEntity.func_174877_v().func_177956_o();
                    task2.z = pos.func_177952_p() + tileEntity.func_174877_v().func_177952_p();
                    task2.w = Math.max(1, size.func_177958_n());
                    task2.h = Math.max(1, size.func_177956_o());
                    task2.d = Math.max(1, size.func_177952_p());
                    callback.accept(task2);
                    return;
                }
            }
            final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
            task2.getConfig(task2.createSubGroup(group));
            new GuiEditConfig(group, (g1, sender) -> callback.accept(task2)).openGui();
        });
    }
    
    @Override
    public void setRewardGuiProviders() {
        FTBQuestsRewards.ITEM.setGuiProvider((gui, quest, callback) -> new GuiSelectItemStack(gui, stack -> {
            if (!stack.func_190926_b()) {
                final ItemReward reward = new ItemReward(quest, ItemHandlerHelper.copyStackWithSize(stack, 1));
                reward.count = stack.func_190916_E();
                callback.accept(reward);
            }
        }).openGui());
        FTBQuestsRewards.XP.setGuiProvider((gui, quest, callback) -> {
            new GuiEditConfigValue("xp", (ConfigValue)new ConfigInt(100, 1, Integer.MAX_VALUE), (value, set) -> {
                gui.openGui();
                if (set) {
                    final XPReward reward = new XPReward(quest);
                    reward.xp = value.getInt();
                    callback.accept(reward);
                }
            });
            final GuiEditConfigValue guiEditConfigValue;
            guiEditConfigValue.openGui();
            return;
        });
        FTBQuestsRewards.XP_LEVELS.setGuiProvider((gui, quest, callback) -> {
            new GuiEditConfigValue("xp_levels", (ConfigValue)new ConfigInt(1, 1, Integer.MAX_VALUE), (value, set) -> {
                gui.openGui();
                if (set) {
                    final XPLevelsReward reward = new XPLevelsReward(quest);
                    reward.xpLevels = value.getInt();
                    callback.accept(reward);
                }
            });
            final GuiEditConfigValue guiEditConfigValue2;
            guiEditConfigValue2.openGui();
        });
    }
    
    @Override
    public String getLanguageCode() {
        return Minecraft.func_71410_x().func_135016_M().func_135041_c().func_135034_a();
    }
    
    @Override
    public void openCustomIconGui(final ItemStack stack) {
        new GuiEditConfigValue("icon", (ConfigValue)new ConfigString(stack.func_77942_o() ? stack.func_77978_p().func_74779_i("icon") : ""), (value, set) -> {
            if (set) {
                stack.func_77983_a("icon", (NBTBase)new NBTTagString(value.getString()));
                new MessageSetCustomIcon(value.getString()).sendToServer();
            }
            Minecraft.func_71410_x().field_71439_g.func_71053_j();
        }).openGui();
    }
    
    static {
        I18N_PATTERN = Pattern.compile("\\{([a-zA-Z0-9\\._\\-]*?)\\}", 8);
    }
}
