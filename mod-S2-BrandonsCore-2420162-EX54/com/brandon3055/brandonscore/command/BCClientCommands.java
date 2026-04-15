// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.command;

import java.util.HashMap;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.lib.Vec3D;
import java.util.ArrayList;
import net.minecraft.command.WrongUsageException;
import org.lwjgl.LWJGLException;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.DisplayMode;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import com.brandon3055.brandonscore.BrandonsCore;
import org.apache.commons.lang3.StringUtils;
import com.brandon3055.brandonscore.utils.DataUtils;
import net.minecraft.nbt.NBTBase;
import com.brandon3055.brandonscore.lib.StackReference;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import com.brandon3055.brandonscore.handlers.HandHelper;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.gui.config.GuiIncompatibleConfig;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.block.Block;
import java.util.Collection;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.CommandException;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.brandonscore.utils.BCProfiler;
import com.brandon3055.brandonscore.lib.DelayedTask;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.brandonscore.client.gui.modulargui.ModularGuiTest;
import net.minecraft.client.Minecraft;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.PairKV;
import java.util.Map;
import net.minecraft.command.CommandBase;

public class BCClientCommands extends CommandBase
{
    private static Map<String, PairKV<Integer, Integer>> RESOLUTIONS;
    
    public String func_71517_b() {
        return "bcore_client";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/bcore_client help";
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    public void func_184881_a(final MinecraftServer server, ICommandSender sender, final String[] args) throws CommandException {
        sender = (ICommandSender)Minecraft.func_71410_x().field_71439_g;
        if (args.length == 0) {
            this.help(sender);
            return;
        }
        try {
            final String function = args[0];
            if (function.equals("config_sync_gui")) {
                this.configSync(server, sender, args);
            }
            else if (function.equals("nbt")) {
                this.functionNBT(server, sender, args);
            }
            else if (function.equals("testui")) {
                DelayedTask.run(10, () -> Minecraft.func_71410_x().func_147108_a((GuiScreen)new ModularGuiTest()));
            }
            else if (function.equals("profiler")) {
                BCProfiler.enableProfiler = !BCProfiler.enableProfiler;
            }
            else if (function.equals("dump_event_listeners")) {
                BCUtilCommands.dumpEventListeners(sender);
            }
            else if (function.equals("set_ui_scale")) {
                this.setUiScale(server, sender, args);
            }
            else if (function.equals("set_ui_size")) {
                this.setUISize(server, sender, args);
            }
            else if (function.equals("clear_fx")) {
                BCEffectHandler.effectRenderer.clear();
            }
            else if (function.equals("pingblock")) {
                this.pingBlock(server, sender, args);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
            throw new CommandException(e.getMessage(), new Object[0]);
        }
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        if (args.length == 2 && args[0].equals("set_ui_size")) {
            return func_175762_a(args, (Collection)BCClientCommands.RESOLUTIONS.keySet());
        }
        if (args.length == 2 && args[0].equals("pingblock")) {
            return func_175762_a(args, (Collection)Block.field_149771_c.func_148742_b());
        }
        return func_71530_a(args, new String[] { "nbt", "profiler", "dump_event_listeners", "set_ui_scale", "clear_fx", "set_ui_size" });
    }
    
    private void help(final ICommandSender sender) {
        ChatHelper.message(sender, "NO!", TextFormatting.RED);
    }
    
    private void configSync(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!ModConfigParser.propsRequireRestart.isEmpty()) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiIncompatibleConfig(ModConfigParser.propsRequireRestart));
        }
    }
    
    private void functionNBT(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayer player = (EntityPlayer)sender;
        final ItemStack stack = HandHelper.getMainFirst(player);
        if (stack.func_190926_b()) {
            throw new CommandException("You are not holding an item!", new Object[0]);
        }
        if (!stack.func_77942_o()) {
            throw new CommandException("That stack has no NBT tag!", new Object[0]);
        }
        final NBTTagCompound compound = stack.func_77978_p();
        LogHelperBC.logNBT(compound);
        String s = compound + "";
        if (args.length == 2) {
            s = new StackReference(stack).toString();
        }
        LogHelperBC.info((Object)s);
        final StringBuilder builder = new StringBuilder();
        LogHelperBC.buildNBT(builder, (NBTBase)compound, "", "Tag", false);
        final String[] lines = builder.toString().split("\n");
        DataUtils.forEach(lines, st -> ChatHelper.message(sender, st, TextFormatting.GOLD));
        if (!StringUtils.isEmpty((CharSequence)(compound + "")) && !BrandonsCore.proxy.isDedicatedServer()) {
            try {
                final StringSelection stringselection = new StringSelection(s);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringselection, null);
                ChatHelper.message(sender, "NBT Copied to clipboard!", TextFormatting.GREEN);
            }
            catch (final Exception ex) {}
        }
    }
    
    private void setUiScale(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (args.length < 2) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Usage: /bcore_client set_ui_scale <0 to 8>"));
            return;
        }
        Minecraft.func_71410_x().field_71474_y.field_74335_Z = func_175764_a(args[1], 0, 8);
        Minecraft.func_71410_x().field_71474_y.func_74303_b();
        sender.func_145747_a((ITextComponent)new TextComponentString("Gui Scale Updated!"));
    }
    
    private void setUISize(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if ((args.length > 3 || args.length < 2) && !BCClientCommands.RESOLUTIONS.containsKey(args[1])) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Usage: /set_ui_size (<width> <height> or <res name>)"));
            return;
        }
        int width;
        int height;
        if (args.length == 2) {
            width = (int)BCClientCommands.RESOLUTIONS.get(args[1]).getKey();
            height = (int)BCClientCommands.RESOLUTIONS.get(args[1]).getValue();
        }
        else {
            width = func_175764_a(args[1], 64, 7680);
            height = func_175764_a(args[2], 64, 4320);
        }
        final Minecraft mc = Minecraft.func_71410_x();
        mc.func_71370_a(width, height);
        try {
            Display.setDisplayMode(new DisplayMode(mc.field_71443_c, mc.field_71440_d));
        }
        catch (final LWJGLException e) {
            e.printStackTrace();
            throw new CommandException(e.getMessage(), new Object[0]);
        }
    }
    
    private void pingBlock(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!sender.func_70005_c_().equals("brandon3055")) {
            return;
        }
        if (args.length < 2) {
            throw new WrongUsageException("Usage: /bcore_util pingblock <block> [meta] [rad] [trail]", new Object[0]);
        }
        final Block block = CommandBase.func_147180_g(sender, args[1]);
        final int meta = (args.length > 2) ? func_175764_a(args[2], 0, 15) : -1;
        final int range = (args.length > 3) ? func_175764_a(args[3], 3, 128) : 32;
        final boolean trail = args.length > 4 && func_180527_d(args[4]);
        sender.func_145747_a((ITextComponent)new TextComponentString("Searching for first " + args[1] + " within " + range + " Blocks"));
        final Iterable<BlockPos> positions = BlockPos.func_177980_a(sender.func_180425_c().func_177982_a(-range, -range, -range), sender.func_180425_c().func_177982_a(range, range, range));
        final List<BlockPos> found = new ArrayList<BlockPos>();
        for (final BlockPos pos : positions) {
            final IBlockState state = sender.func_130014_f_().func_180495_p(pos);
            if (state.func_177230_c() == block && (meta == -1 || meta == block.func_176201_c(state))) {
                found.add(pos);
            }
        }
        sender.func_145747_a((ITextComponent)new TextComponentString("Found " + found.size() + " matches"));
        for (final BlockPos blockPos : found) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Match At " + blockPos));
            if (trail) {
                final Vec3D playerPos = new Vec3D((Entity)sender).add(0.0, 1.4, 0.0);
                final Vec3D targetPos = Vec3D.getCenter(blockPos);
                final double dist = Utils.getDistanceAtoB(playerPos, targetPos);
                for (int i = 0; i < dist * 3.0; ++i) {
                    final Vec3D dirVec = Vec3D.getDirectionVec(playerPos, targetPos);
                    final double mult = dist * (i / (dist * 3.0));
                    final Vec3D partPos = playerPos.copy().add(dirVec.multiply(mult, mult, mult));
                    Minecraft.func_71410_x().field_71441_e.func_175682_a(EnumParticleTypes.DRAGON_BREATH, true, partPos.x, partPos.y, partPos.z, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
    }
    
    static {
        (BCClientCommands.RESOLUTIONS = new HashMap<String, PairKV<Integer, Integer>>()).put("240p", new PairKV<Integer, Integer>(352, 240));
        BCClientCommands.RESOLUTIONS.put("360p", new PairKV<Integer, Integer>(480, 360));
        BCClientCommands.RESOLUTIONS.put("480p", new PairKV<Integer, Integer>(858, 480));
        BCClientCommands.RESOLUTIONS.put("576p", new PairKV<Integer, Integer>(1024, 576));
        BCClientCommands.RESOLUTIONS.put("648p", new PairKV<Integer, Integer>(1152, 648));
        BCClientCommands.RESOLUTIONS.put("720p", new PairKV<Integer, Integer>(1280, 720));
        BCClientCommands.RESOLUTIONS.put("768p", new PairKV<Integer, Integer>(1366, 768));
        BCClientCommands.RESOLUTIONS.put("900p", new PairKV<Integer, Integer>(1600, 900));
        BCClientCommands.RESOLUTIONS.put("1080p", new PairKV<Integer, Integer>(1920, 1080));
        BCClientCommands.RESOLUTIONS.put("1440p", new PairKV<Integer, Integer>(2560, 1440));
        BCClientCommands.RESOLUTIONS.put("4k", new PairKV<Integer, Integer>(3840, 2160));
        BCClientCommands.RESOLUTIONS.put("8k", new PairKV<Integer, Integer>(7680, 4320));
    }
}
