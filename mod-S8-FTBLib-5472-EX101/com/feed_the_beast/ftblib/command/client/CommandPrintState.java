// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.client;

import net.minecraft.command.CommandException;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.Minecraft;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import com.feed_the_beast.ftblib.lib.command.CmdBase;

public class CommandPrintState extends CmdBase
{
    public CommandPrintState() {
        super("print_block_state", Level.ALL);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        if (!Minecraft.func_71410_x().field_71439_g.func_184812_l_()) {
            return;
        }
        final RayTraceResult ray = Minecraft.func_71410_x().field_71476_x;
        if (ray.field_72313_a != RayTraceResult.Type.BLOCK) {
            return;
        }
        final BlockPos pos = ray.func_178782_a();
        final IBlockState state = sender.func_130014_f_().func_180495_p(pos);
        final ITextComponent component = (ITextComponent)new TextComponentString(state.func_177230_c().getPickBlock(state, ray, sender.func_130014_f_(), pos, (EntityPlayer)Minecraft.func_71410_x().field_71439_g).func_82833_r() + " :: " + BlockUtils.getNameFromState(state));
        component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, BlockUtils.getNameFromState(state)));
        sender.func_145747_a(component);
    }
}
