// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.command;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.world.World;
import java.io.IOException;
import com.zeitheron.hammercore.utils.structure.io.StructureElement;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.utils.WorldLocation;
import java.io.OutputStream;
import java.io.FileOutputStream;
import com.zeitheron.hammercore.utils.structure.io.StructureOutputStream;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import java.io.File;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandExportStructure extends CommandBase
{
    public String func_71517_b() {
        return "hc_export";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "/hc_export <x1> <y1> <z1> <x2> <y2> <z2> <name> [save air]";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final int x = func_175755_a(args[0]);
        final int y = func_175755_a(args[1]);
        final int z = func_175755_a(args[2]);
        final int x2 = func_175755_a(args[3]);
        final int y2 = func_175755_a(args[4]);
        final int z2 = func_175755_a(args[5]);
        final int mx = Math.min(x, x2);
        final int my = Math.min(y, y2);
        final int mz = Math.min(z, z2);
        final int xx = Math.max(x, x2);
        final int xy = Math.max(y, y2);
        final int xz = Math.max(z, z2);
        final String name = args[6];
        final boolean bool = args.length == 8 && func_180527_d(args[7]);
        final World world = sender.func_130014_f_();
        sender.func_145747_a((ITextComponent)new TextComponentString("Saving tiles..."));
        new Thread(() -> {
            final File f = new File("HammerCore", "structures");
            if (!f.isDirectory()) {
                f.mkdirs();
            }
            new File(f, name + ".hsf");
            final File f2;
            final File struct = IOUtils.pickFile(f2);
            try {
                new StructureOutputStream(new FileOutputStream(struct));
                final StructureOutputStream structureOutputStream;
                final StructureOutputStream o = structureOutputStream;
                try {
                    new WorldLocation(world, new BlockPos(mx, my, mz));
                    final WorldLocation worldLocation;
                    final WorldLocation center = worldLocation;
                    int sa = 0;
                    int tot = 0;
                    for (int ox = mx; ox <= xx; ++ox) {
                        for (int oy = my; oy <= xy; ++oy) {
                            for (int oz = mz; oz <= xz; ++oz) {
                                ++tot;
                                new WorldLocation(world, new BlockPos(ox, oy, oz));
                                final WorldLocation worldLocation2;
                                final WorldLocation loc = worldLocation2;
                                if (!loc.isAir() || bool) {
                                    ++sa;
                                    o.write(StructureElement.capture(loc, center));
                                }
                            }
                        }
                    }
                    new(net.minecraft.util.text.TextComponentString.class)();
                    new StringBuilder().append("Saved ").append(sa).append(" tiles.");
                    String string;
                    if (sa != tot) {
                        string = " (" + (tot - sa) + " air tiles skipped)";
                    }
                    else {
                        string = "";
                    }
                    final StringBuilder sb;
                    new TextComponentString(sb.append(string).toString());
                    final ITextComponent textComponent;
                    sender.func_145747_a(textComponent);
                }
                catch (final Throwable t) {
                    throw t;
                }
                finally {
                    if (o != null) {
                        final Throwable t2;
                        if (t2 != null) {
                            try {
                                o.close();
                            }
                            catch (final Throwable t3) {
                                t2.addSuppressed(t3);
                            }
                        }
                        else {
                            o.close();
                        }
                    }
                }
            }
            catch (final IOException io) {
                io.printStackTrace();
            }
        }).start();
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, final BlockPos targetPos) {
        final List<String> tabs = new ArrayList<String>();
        if (args.length < 4) {
            tabs.addAll(func_175771_a(args, 0, targetPos));
        }
        if (args.length < 7) {
            tabs.addAll(func_175771_a(args, 3, targetPos));
        }
        if (args.length == 7) {
            tabs.addAll(func_71530_a(args, new String[] { "NAME" }));
        }
        if (args.length == 8) {
            tabs.addAll(func_71530_a(args, new String[] { "true", "false" }));
        }
        return tabs;
    }
}
