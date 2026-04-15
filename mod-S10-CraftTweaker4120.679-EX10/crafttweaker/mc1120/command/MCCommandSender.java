// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.command;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import crafttweaker.mc1120.server.MCServer;
import crafttweaker.api.server.IServer;
import crafttweaker.mc1120.world.MCWorld;
import crafttweaker.api.world.IWorld;
import crafttweaker.mc1120.world.MCBlockPos;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.command.ICommandSender;

public class MCCommandSender implements ICommandSender
{
    private final net.minecraft.command.ICommandSender sender;
    
    public MCCommandSender(final net.minecraft.command.ICommandSender commandSender) {
        this.sender = commandSender;
    }
    
    @Override
    public String getDisplayName() {
        return this.sender.func_145748_c_().func_150254_d();
    }
    
    @Override
    public IBlockPos getPosition() {
        return new MCBlockPos(this.sender.func_180425_c());
    }
    
    @Override
    public IWorld getWorld() {
        return new MCWorld(this.sender.func_130014_f_());
    }
    
    @Override
    public IServer getServer() {
        return new MCServer(this.sender.func_184102_h());
    }
    
    @Override
    public void sendMessage(final String text) {
        this.sender.func_145747_a((ITextComponent)new TextComponentString(text));
    }
    
    @Override
    public net.minecraft.command.ICommandSender getInternal() {
        return this.sender;
    }
}
