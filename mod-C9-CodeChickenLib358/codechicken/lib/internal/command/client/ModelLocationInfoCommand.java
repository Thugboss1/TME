// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import java.util.Iterator;
import net.minecraft.client.renderer.block.statemap.BlockStateMapper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.text.TextFormatting;
import codechicken.lib.render.item.CCRenderItem;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

@SideOnly(Side.CLIENT)
public class ModelLocationInfoCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        ItemStack stack = player.func_184614_ca();
        if (stack.func_190926_b()) {
            stack = player.func_184592_cb();
            if (stack.func_190926_b()) {
                player.func_145747_a((ITextComponent)new TextComponentString("You do not appear to be holding anything."));
                return;
            }
        }
        final Item item = stack.func_77973_b();
        final String itemLoc = CCRenderItem.getModelForStack(stack).toString();
        player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + "ItemModel: " + TextFormatting.RESET + itemLoc));
        if (item instanceof ItemBlock) {
            final Block block = Block.func_149634_a(item);
            final BlockStateMapper stateMapper = mc.func_175602_ab().func_175023_a().func_178120_a();
            player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.BLUE + "IBlockState assignments" + TextFormatting.RESET + ":"));
            for (final Map.Entry<IBlockState, ModelResourceLocation> entry : stateMapper.func_188181_b(block).entrySet()) {
                player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + " " + entry.getKey()));
                player.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.AQUA + "  " + entry.getValue()));
            }
        }
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return "Dumps model info about the item you are holding.";
    }
    
    @Override
    public List<String> getHelp() {
        final List<String> lines = new ArrayList<String>();
        lines.add("Syntax: '/ccl model_loc_info'");
        lines.add("The command will the held item's current ModelResourceLocation being used.");
        lines.add("If the held item is an ItemBlock, it will dump all IBlockState <-> ModelResourceLocation assignments.");
        return lines;
    }
    
    public String func_71517_b() {
        return "model_info";
    }
}
