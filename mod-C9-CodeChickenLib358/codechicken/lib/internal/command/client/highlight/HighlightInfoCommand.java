// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.command.client.highlight;

import net.minecraft.util.ResourceLocation;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import codechicken.lib.util.LambdaUtils;
import net.minecraft.command.CommandException;
import codechicken.lib.internal.HighlightHandler;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;
import codechicken.lib.command.help.IBetterHelpCommand;
import codechicken.lib.command.ClientCommandBase;

public class HighlightInfoCommand extends ClientCommandBase implements IBetterHelpCommand
{
    @Override
    public void execute(final Minecraft mc, final EntityPlayerSP player, final String[] args) throws CommandException {
        final BlockPos pos = HighlightHandler.highlight;
        if (pos == null) {
            throw new CommandException("Highlight not enabled.", new Object[0]);
        }
        final IBlockState state = player.field_70170_p.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final TileEntity tile = player.field_70170_p.func_175625_s(pos);
        final StringBuilder builder = new StringBuilder("\n Block info:\n");
        builder.append("  BlockPos:      ").append(String.format("x:%s, y:%s, z:%s", pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p())).append("\n");
        builder.append("  Block Class:   ").append(LambdaUtils.tryOrNull(() -> block.getClass())).append("\n");
        builder.append("  Registry Name: ").append(LambdaUtils.tryOrNull(() -> block.getRegistryName())).append("\n");
        builder.append("  Metadata:      ").append(LambdaUtils.tryOrNull(() -> block.func_176201_c(state))).append("\n");
        builder.append("  State:         ").append(state).append("\n");
        builder.append(" Tile at position\n");
        builder.append("  Tile Class:    ").append(LambdaUtils.tryOrNull(() -> tile.getClass())).append("\n");
        builder.append("  Tile Id:       ").append(LambdaUtils.tryOrNull(() -> TileEntity.func_190559_a((Class)tile.getClass()))).append("\n");
        builder.append("  Tile NBT:      ").append(LambdaUtils.tryOrNull(() -> tile.func_189515_b(new NBTTagCompound()))).append("\n");
        player.func_145747_a((ITextComponent)new TextComponentString(builder.toString()));
    }
    
    public int func_82362_a() {
        return 0;
    }
    
    @Override
    public String getDesc() {
        return null;
    }
    
    @Override
    public List<String> getHelp() {
        return Collections.emptyList();
    }
    
    public String func_71517_b() {
        return "dump";
    }
}
