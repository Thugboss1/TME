// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import net.minecraft.client.resources.I18n;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftbquests.gui.GuiSelectQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import java.util.function.Consumer;
import com.feed_the_beast.ftblib.lib.gui.IOpenableGui;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.registries.RegistryBuilder;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

public final class RewardType extends IForgeRegistryEntry.Impl<RewardType>
{
    private static ForgeRegistry<RewardType> REGISTRY;
    public final Provider provider;
    private String displayName;
    private Icon icon;
    private GuiProvider guiProvider;
    private boolean excludeFromListRewards;
    
    public static void createRegistry() {
        if (RewardType.REGISTRY == null) {
            final ResourceLocation registryName = new ResourceLocation("ftbquests", "rewards");
            RewardType.REGISTRY = (ForgeRegistry<RewardType>)new RegistryBuilder().setType((Class)RewardType.class).setName(registryName).create();
            MinecraftForge.EVENT_BUS.post((Event)new RegistryEvent.Register(registryName, (IForgeRegistry)RewardType.REGISTRY));
        }
    }
    
    public static ForgeRegistry<RewardType> getRegistry() {
        return RewardType.REGISTRY;
    }
    
    @Nullable
    public static Reward createReward(final Quest quest, String id) {
        if (id.isEmpty()) {
            id = "ftbquests:item";
        }
        else if (id.indexOf(58) == -1) {
            id = "ftbquests:" + id;
        }
        final RewardType type = (RewardType)RewardType.REGISTRY.getValue(new ResourceLocation(id));
        if (type != null) {
            return type.provider.create(quest);
        }
        if (id.equals("ftbquests:ftb_money")) {
            return createReward(quest, "ftbmoney:money");
        }
        return null;
    }
    
    public RewardType(final Provider p) {
        this.provider = p;
        this.displayName = null;
        this.icon = GuiIcons.MONEY_BAG;
        this.guiProvider = new GuiProvider() {
            @SideOnly(Side.CLIENT)
            @Override
            public void openCreationGui(final IOpenableGui gui, final Quest quest, final Consumer<Reward> callback) {
                final Reward reward = RewardType.this.provider.create(quest);
                if (reward instanceof RandomReward) {
                    final ConfigQuestObject config = new ConfigQuestObject(quest.getQuestFile(), 0, QuestObjectType.REWARD_TABLE);
                    new GuiSelectQuestObject(config, gui, () -> {
                        ((RandomReward)reward).table = config.file.getRewardTable(config.getObject());
                        callback.accept(reward);
                    }).openGui();
                    return;
                }
                final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
                reward.getConfig(reward.createSubGroup(group));
                new GuiEditConfig(group, (g1, sender) -> callback.accept(reward)).openGui();
            }
        };
    }
    
    public String getTypeForNBT() {
        return this.getRegistryName().func_110624_b().equals("ftbquests") ? this.getRegistryName().func_110623_a() : this.getRegistryName().toString();
    }
    
    public RewardType setDisplayName(final String name) {
        this.displayName = name;
        return this;
    }
    
    public String getDisplayName() {
        if (this.displayName != null) {
            return this.displayName;
        }
        final ResourceLocation id = this.getRegistryName();
        return (id == null) ? "error" : I18n.func_135052_a("ftbquests.reward." + id.func_110624_b() + '.' + id.func_110623_a(), new Object[0]);
    }
    
    public RewardType setIcon(final Icon i) {
        this.icon = i;
        return this;
    }
    
    public Icon getIcon() {
        return this.icon;
    }
    
    public RewardType setGuiProvider(final GuiProvider p) {
        this.guiProvider = p;
        return this;
    }
    
    public GuiProvider getGuiProvider() {
        return this.guiProvider;
    }
    
    public RewardType setExcludeFromListRewards(final boolean v) {
        this.excludeFromListRewards = v;
        return this;
    }
    
    public boolean getExcludeFromListRewards() {
        return this.excludeFromListRewards;
    }
    
    public interface GuiProvider
    {
        @SideOnly(Side.CLIENT)
        void openCreationGui(final IOpenableGui p0, final Quest p1, final Consumer<Reward> p2);
    }
    
    @FunctionalInterface
    public interface Provider
    {
        Reward create(final Quest p0);
    }
}
