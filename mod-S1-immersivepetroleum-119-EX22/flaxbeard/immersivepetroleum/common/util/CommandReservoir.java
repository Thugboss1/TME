// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.util;

import java.util.Locale;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import java.util.ArrayList;
import java.util.Iterator;
import flaxbeard.immersivepetroleum.common.IPSaveData;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandReservoir extends CommandHandler.IPSubCommand
{
    @Override
    public String getIdent() {
        return "reservoir";
    }
    
    @Override
    public void perform(final CommandHandler handler, final MinecraftServer server, final ICommandSender sender, final String[] args) {
        if (args.length > 1) {
            final DimensionChunkCoords coords = new DimensionChunkCoords(sender.func_130014_f_().field_73011_w.getDimension(), sender.func_180425_c().func_177958_n() >> 4, sender.func_180425_c().func_177952_p() >> 4);
            final String s2 = args[1];
            switch (s2) {
                case "list": {
                    String s = "";
                    int i = 0;
                    for (final PumpjackHandler.ReservoirType res : PumpjackHandler.reservoirList.keySet()) {
                        s = s + ((i++ > 0) ? ", " : "") + res.name;
                    }
                    sender.func_145747_a((ITextComponent)new TextComponentString(s));
                    break;
                }
                case "get": {
                    final PumpjackHandler.OilWorldInfo info = PumpjackHandler.getOilWorldInfo(sender.func_130014_f_(), coords.field_77276_a, coords.field_77275_b);
                    final String h = I18n.func_74837_a("chat.immersivepetroleum.command." + this.getIdent() + ".get", new Object[] { TextFormatting.GOLD + ((info.type != null) ? info.type.name : "null") + TextFormatting.RESET, TextFormatting.GOLD + ((info.overrideType != null) ? info.overrideType.name : "null") + TextFormatting.RESET, new StringBuilder().append(TextFormatting.GOLD).append(info.current).append("/").append(info.capacity).append(" mB").append(TextFormatting.RESET).toString() });
                    for (final String g : h.split("<br>")) {
                        sender.func_145747_a((ITextComponent)new TextComponentString(g));
                    }
                    break;
                }
                case "set": {
                    final PumpjackHandler.OilWorldInfo info = PumpjackHandler.getOilWorldInfo(sender.func_130014_f_(), coords.field_77276_a, coords.field_77275_b);
                    if (args.length < 3) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".set.clear", new Object[] { (info.overrideType != null) ? info.overrideType.name : "null" }));
                        info.overrideType = null;
                        return;
                    }
                    PumpjackHandler.ReservoirType reservoir = null;
                    for (final PumpjackHandler.ReservoirType res2 : PumpjackHandler.reservoirList.keySet()) {
                        if (res2.name.equalsIgnoreCase(args[2])) {
                            reservoir = res2;
                        }
                    }
                    if (reservoir == null) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".set.invalidReservoir", new Object[] { args[2] }));
                        return;
                    }
                    info.overrideType = reservoir;
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".set.sucess", new Object[] { reservoir.name }));
                    IPSaveData.setDirty(sender.func_130014_f_().field_73011_w.getDimension());
                    break;
                }
                case "setAmount": {
                    final PumpjackHandler.OilWorldInfo info = PumpjackHandler.getOilWorldInfo(sender.func_130014_f_(), coords.field_77276_a, coords.field_77275_b);
                    if (args.length < 3) {
                        final String h = I18n.func_74838_a(this.getHelp(".setAmount"));
                        for (final String str : h.split("<br>")) {
                            sender.func_145747_a((ITextComponent)new TextComponentString(str));
                        }
                        return;
                    }
                    int amount = 0;
                    try {
                        amount = Integer.parseInt(args[2].trim());
                    }
                    catch (final Exception e) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".setAmount.NFE", new Object[] { args[2].trim() }));
                        return;
                    }
                    amount = Math.min(info.capacity, amount);
                    amount = Math.max(0, amount);
                    info.current = amount;
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".setAmount.sucess", new Object[] { Integer.toString(amount) }));
                    IPSaveData.setDirty(sender.func_130014_f_().field_73011_w.getDimension());
                    break;
                }
                case "setCapacity": {
                    final PumpjackHandler.OilWorldInfo info = PumpjackHandler.getOilWorldInfo(sender.func_130014_f_(), coords.field_77276_a, coords.field_77275_b);
                    if (args.length < 3) {
                        final String h = I18n.func_74838_a(this.getHelp(".setCapacity"));
                        for (final String str2 : h.split("<br>")) {
                            sender.func_145747_a((ITextComponent)new TextComponentString(str2));
                        }
                        return;
                    }
                    int amount = 0;
                    try {
                        amount = Integer.parseInt(args[2].trim());
                    }
                    catch (final Exception e) {
                        sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".setCapacity.NFE", new Object[] { args[2].trim() }));
                        return;
                    }
                    amount = Math.max(0, amount);
                    info.capacity = amount;
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersivepetroleum.command." + this.getIdent() + ".setCapacity.sucess", new Object[] { Integer.toString(amount) }));
                    IPSaveData.setDirty(sender.func_130014_f_().field_73011_w.getDimension());
                    break;
                }
                default: {
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.getHelp(""), new Object[0]));
                    break;
                }
            }
        }
        else {
            sender.func_145747_a((ITextComponent)new TextComponentTranslation(this.getHelp(""), new Object[0]));
        }
    }
    
    @Override
    public ArrayList<String> getSubCommands(final CommandHandler h, final MinecraftServer server, final ICommandSender sender, final String[] args) {
        final ArrayList<String> list = new ArrayList<String>();
        if (args.length > 1) {
            final String s2 = args[0];
            switch (s2) {
                case "set": {
                    if (args.length > 2) {
                        break;
                    }
                    for (final ExcavatorHandler.MineralMix mineralMix : ExcavatorHandler.mineralList.keySet()) {
                        if (args[1].isEmpty() || mineralMix.name.toLowerCase(Locale.ENGLISH).startsWith(args[1].toLowerCase(Locale.ENGLISH))) {
                            list.add(mineralMix.name);
                        }
                    }
                    break;
                }
            }
            return list;
        }
        for (final String s : new String[] { "list", "get", "set", "setAmount", "setCapacity" }) {
            if (args.length == 0) {
                list.add(s);
            }
            else if (s.toLowerCase(Locale.ENGLISH).startsWith(args[0].toLowerCase(Locale.ENGLISH))) {
                list.add(s);
            }
        }
        return list;
    }
    
    @Override
    public int getPermissionLevel() {
        return 4;
    }
}
