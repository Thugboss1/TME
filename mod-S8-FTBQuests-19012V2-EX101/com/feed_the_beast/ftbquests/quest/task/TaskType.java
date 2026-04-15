// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.client.resources.I18n;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfigValue;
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

public final class TaskType extends IForgeRegistryEntry.Impl<TaskType>
{
    private static ForgeRegistry<TaskType> REGISTRY;
    public final Provider provider;
    private String displayName;
    private Icon icon;
    private GuiProvider guiProvider;
    
    public static void createRegistry() {
        if (TaskType.REGISTRY == null) {
            final ResourceLocation registryName = new ResourceLocation("ftbquests", "tasks");
            TaskType.REGISTRY = (ForgeRegistry<TaskType>)new RegistryBuilder().setType((Class)TaskType.class).setName(registryName).create();
            MinecraftForge.EVENT_BUS.post((Event)new RegistryEvent.Register(registryName, (IForgeRegistry)TaskType.REGISTRY));
        }
    }
    
    public static ForgeRegistry<TaskType> getRegistry() {
        return TaskType.REGISTRY;
    }
    
    @Nullable
    public static Task createTask(final Quest quest, String id) {
        if (id.isEmpty()) {
            id = "ftbquests:item";
        }
        else if (id.indexOf(58) == -1) {
            id = "ftbquests:" + id;
        }
        final TaskType type = (TaskType)TaskType.REGISTRY.getValue(new ResourceLocation(id));
        if (type != null) {
            return type.provider.create(quest);
        }
        if (id.equals("ftbquests:ftb_money")) {
            return createTask(quest, "ftbmoney:money");
        }
        return null;
    }
    
    public TaskType(final Provider p) {
        this.provider = p;
        this.displayName = null;
        this.icon = GuiIcons.ACCEPT;
        this.guiProvider = new GuiProvider() {
            @SideOnly(Side.CLIENT)
            @Override
            public void openCreationGui(final IOpenableGui gui, final Quest quest, final Consumer<Task> callback) {
                final Task task = TaskType.this.provider.create(quest);
                if (task instanceof ISingleLongValueTask) {
                    new GuiEditConfigValue("value", (ConfigValue)((ISingleLongValueTask)task).getDefaultValue(), (value, set) -> {
                        gui.openGui();
                        if (set) {
                            ((ISingleLongValueTask)task).setValue(value.getLong());
                            callback.accept(task);
                        }
                    }).openGui();
                    return;
                }
                final ConfigGroup group = ConfigGroup.newGroup("ftbquests");
                task.getConfig(task.createSubGroup(group));
                new GuiEditConfig(group, (g1, sender) -> callback.accept(task)).openGui();
            }
        };
    }
    
    public String getTypeForNBT() {
        return this.getRegistryName().func_110624_b().equals("ftbquests") ? this.getRegistryName().func_110623_a() : this.getRegistryName().toString();
    }
    
    public TaskType setDisplayName(final String name) {
        this.displayName = name;
        return this;
    }
    
    public String getDisplayName() {
        if (this.displayName != null) {
            return this.displayName;
        }
        final ResourceLocation id = this.getRegistryName();
        return (id == null) ? "error" : I18n.func_135052_a("ftbquests.task." + id.func_110624_b() + '.' + id.func_110623_a(), new Object[0]);
    }
    
    public TaskType setIcon(final Icon i) {
        this.icon = i;
        return this;
    }
    
    public Icon getIcon() {
        return this.icon;
    }
    
    public TaskType setGuiProvider(final GuiProvider p) {
        this.guiProvider = p;
        return this;
    }
    
    public GuiProvider getGuiProvider() {
        return this.guiProvider;
    }
    
    public interface GuiProvider
    {
        @SideOnly(Side.CLIENT)
        void openCreationGui(final IOpenableGui p0, final Quest p1, final Consumer<Task> p2);
    }
    
    @FunctionalInterface
    public interface Provider
    {
        Task create(final Quest p0);
    }
}
