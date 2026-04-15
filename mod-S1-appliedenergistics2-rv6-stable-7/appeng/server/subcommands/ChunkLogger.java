// 
// Decompiled by Procyon v0.6.0
// 

package appeng.server.subcommands;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import appeng.core.features.AEFeature;
import appeng.core.AEConfig;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import appeng.core.AELog;
import net.minecraftforge.event.world.ChunkEvent;
import appeng.server.ISubCommand;

public class ChunkLogger implements ISubCommand
{
    private boolean enabled;
    
    public ChunkLogger() {
        this.enabled = false;
    }
    
    @SubscribeEvent
    public void onChunkLoadEvent(final ChunkEvent.Load event) {
        if (!event.getWorld().field_72995_K) {
            AELog.info("Chunk Loaded:   " + event.getChunk().field_76635_g + ", " + event.getChunk().field_76647_h, new Object[0]);
            this.displayStack();
        }
    }
    
    private void displayStack() {
        if (AEConfig.instance().isFeatureEnabled(AEFeature.CHUNK_LOGGER_TRACE)) {
            boolean output = false;
            for (final StackTraceElement e : Thread.currentThread().getStackTrace()) {
                if (output) {
                    AELog.info("\t\t" + e.getClassName() + '.' + e.getMethodName() + " (" + e.getLineNumber() + ')', new Object[0]);
                }
                else {
                    output = (e.getClassName().contains("EventBus") && e.getMethodName().contains("post"));
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onChunkUnloadEvent(final ChunkEvent.Unload unload) {
        if (!unload.getWorld().field_72995_K) {
            AELog.info("Chunk Unloaded: " + unload.getChunk().field_76635_g + ", " + unload.getChunk().field_76647_h, new Object[0]);
            this.displayStack();
        }
    }
    
    @Override
    public String getHelp(final MinecraftServer srv) {
        return "commands.ae2.ChunkLogger";
    }
    
    @Override
    public void call(final MinecraftServer srv, final String[] data, final ICommandSender sender) {
        this.enabled = !this.enabled;
        if (this.enabled) {
            MinecraftForge.EVENT_BUS.register((Object)this);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ae2.ChunkLoggerOn", new Object[0]));
        }
        else {
            MinecraftForge.EVENT_BUS.unregister((Object)this);
            sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ae2.ChunkLoggerOff", new Object[0]));
        }
    }
}
