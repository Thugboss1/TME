// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.command;

import net.minecraft.command.CommandException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import hellfirepvp.modularmachinery.common.network.PktCopyToClipboard;
import hellfirepvp.modularmachinery.ModularMachinery;
import net.minecraft.util.text.TextComponentString;
import hellfirepvp.modularmachinery.common.util.nbt.NBTJsonSerializer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.CommandBase;

public class CommandHand extends CommandBase
{
    public String func_71517_b() {
        return "mm-hand";
    }
    
    public int func_82362_a() {
        return 2;
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "command.modularmachinery.hand";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = func_71521_c(sender);
        ItemStack held = player.func_184614_ca();
        if (held.func_190926_b()) {
            held = player.func_184592_cb();
        }
        if (held.func_190926_b()) {
            player.func_145747_a((ITextComponent)new TextComponentTranslation("command.modularmachinery.hand.empty", new Object[0]));
            return;
        }
        final Item i = held.func_77973_b();
        final StringBuilder sb = new StringBuilder();
        sb.append(i.getRegistryName().toString());
        if (i.func_77614_k()) {
            sb.append("@").append(held.func_77952_i());
        }
        final NBTTagCompound cmp = held.serializeNBT();
        if (cmp.func_74764_b("tag")) {
            final String json = NBTJsonSerializer.serializeNBT(cmp.func_74781_a("tag"));
            if (!json.isEmpty()) {
                sb.append(" (with nbt: ").append(json).append(" )");
            }
        }
        final String str = sb.toString();
        player.func_145747_a((ITextComponent)new TextComponentString(str));
        ModularMachinery.NET_CHANNEL.sendTo((IMessage)new PktCopyToClipboard(str), player);
        final int burn = TileEntityFurnace.func_145952_a(held);
        if (burn > 0) {
            player.func_145747_a((ITextComponent)new TextComponentString("Fuel BurnTime: " + burn));
        }
    }
}
