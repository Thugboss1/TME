// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.command;

import com.feed_the_beast.ftblib.lib.config.ConfigValueInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.text_components.Notification;
import com.feed_the_beast.ftblib.FTBLibConfig;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import java.util.Collections;
import java.util.Comparator;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.command.ICommandSender;

public abstract class CmdEditConfigBase extends CmdBase
{
    public CmdEditConfigBase(final String n, final Level l) {
        super(n, l);
    }
    
    public abstract ConfigGroup getGroup(final ICommandSender p0) throws CommandException;
    
    public IConfigCallback getCallback(final ICommandSender sender) throws CommandException {
        return IConfigCallback.DEFAULT;
    }
    
    @Override
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        try {
            final ConfigGroup group = this.getGroup(sender);
            if (args.length == 1) {
                final List<String> keys = func_175762_a(args, (Collection)group.getValueKeyTree());
                if (keys.size() > 1) {
                    keys.sort(StringUtils.ID_COMPARATOR);
                }
                return keys;
            }
            if (args.length == 2) {
                final ConfigValue value = group.getValue(args[0]);
                if (!value.isNull()) {
                    final List<String> variants = value.getVariants();
                    if (!variants.isEmpty()) {
                        return func_175762_a(args, (Collection)variants);
                    }
                }
                return Collections.emptyList();
            }
        }
        catch (final CommandException ex) {}
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length == 0 && sender instanceof EntityPlayerMP) {
            FTBLibAPI.editServerConfig(func_71521_c(sender), this.getGroup(sender), this.getCallback(sender));
            return;
        }
        this.checkArgs(sender, args, 1);
        final ConfigGroup group = this.getGroup(sender);
        final ConfigValueInstance instance = group.getValueInstance(args[0]);
        if (instance == null) {
            throw FTBLib.error(sender, "ftblib.lang.config_command.invalid_key", args[0]);
        }
        if (args.length >= 2) {
            final String valueString = String.valueOf(StringUtils.joinSpaceUntilEnd(1, args));
            if (!instance.getValue().setValueFromString(sender, valueString, true)) {
                return;
            }
            if (FTBLibConfig.debugging.log_config_editing) {
                FTBLib.LOGGER.info("Setting " + instance.getPath() + " to " + valueString);
            }
            instance.getValue().setValueFromString(sender, valueString, false);
            this.getCallback(sender).onConfigSaved(group, sender);
            Notification.of(Notification.VANILLA_STATUS, FTBLib.lang(sender, "ftblib.lang.config_command.set", instance.getDisplayName(), group.getValue(args[0]).toString())).send(server, (EntityPlayer)func_71521_c(sender));
        }
        sender.func_145747_a(instance.getValue().getStringForGUI());
    }
}
