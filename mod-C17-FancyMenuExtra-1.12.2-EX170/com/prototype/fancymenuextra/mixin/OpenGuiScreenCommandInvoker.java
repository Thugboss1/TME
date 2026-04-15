// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.fancymenuextra.mixin;

import org.spongepowered.asm.mixin.gen.Invoker;
import net.minecraft.command.ICommandSender;
import de.keksuccino.fancymenu.commands.client.OpenGuiScreenCommand;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ OpenGuiScreenCommand.class })
public interface OpenGuiScreenCommandInvoker
{
    @Invoker(value = "openGui", remap = false)
    default int openGui(final ICommandSender sender, final String menuIdentifierOrCustomGuiName) {
        throw new AssertionError();
    }
}
