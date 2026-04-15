// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.util;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import java.util.Collections;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.Transferable;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import com.google.gson.JsonObject;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import cofh.thermaldynamics.init.TDItems;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.command.ICommand;

@SideOnly(Side.CLIENT)
public class CoverBlacklistCommand implements ICommand
{
    public String func_71517_b() {
        return "td_blacklist_cover";
    }
    
    public String func_71518_a(final ICommandSender sender) {
        return "Gets the json object to blacklist the cover in hand.";
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        boolean wild = false;
        if (args.length >= 1) {
            if (!args[0].equalsIgnoreCase("true")) {
                sender.func_145747_a((ITextComponent)new TextComponentString("Usage: /td_blacklist_cover [true]"));
                sender.func_145747_a((ITextComponent)new TextComponentString("True specifies to ignore metadata."));
                return;
            }
            wild = true;
        }
        final ItemStack stack = Minecraft.func_71410_x().field_71439_g.func_184614_ca();
        if (stack.func_190926_b() || stack.func_77973_b() != TDItems.itemCover) {
            sender.func_145747_a((ITextComponent)new TextComponentString("You need to be holding a cover in your main hand to use this command."));
            return;
        }
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt == null || !nbt.func_150297_b("Meta", 1) || !nbt.func_150297_b("Block", 8)) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Invalid cover."));
            return;
        }
        final int meta = nbt.func_74771_c("Meta");
        final Block block = Block.func_149684_b(nbt.func_74779_i("Block"));
        if (block == Blocks.field_150350_a) {
            sender.func_145747_a((ITextComponent)new TextComponentString("Invalid cover."));
            return;
        }
        final IBlockState state = block.func_176203_a(meta);
        final JsonObject object = new JsonObject();
        object.addProperty("block", block.getRegistryName().toString());
        if (wild) {
            object.addProperty("meta", Boolean.valueOf(false));
        }
        else {
            object.addProperty("meta", (Number)state.func_177230_c().func_176201_c(state));
        }
        final String json = object.toString();
        sender.func_145747_a((ITextComponent)new TextComponentString("Config entry json: " + json));
        final StringSelection sel = new StringSelection(json);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, sel);
        sender.func_145747_a((ITextComponent)new TextComponentString("Copied json to clipboard."));
    }
    
    public List<String> func_71514_a() {
        return Collections.emptyList();
    }
    
    public boolean func_184882_a(final MinecraftServer server, final ICommandSender sender) {
        return true;
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos targetPos) {
        return Collections.emptyList();
    }
    
    public boolean func_82358_a(final String[] args, final int index) {
        return false;
    }
    
    public int compareTo(final ICommand o) {
        return this.func_71517_b().compareTo(o.func_71517_b());
    }
}
