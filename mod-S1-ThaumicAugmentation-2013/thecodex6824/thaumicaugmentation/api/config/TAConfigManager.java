// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.Unpooled;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;
import java.util.ArrayList;

public final class TAConfigManager
{
    private static ArrayList<ConfigOption<?>> config;
    
    private TAConfigManager() {
    }
    
    public static <T extends ConfigOption<?>> T addOption(final T option) {
        TAConfigManager.config.add(option);
        return option;
    }
    
    public static void sync(final Side logicalSide, final ByteBuf buf) {
        for (final ConfigOption<?> option : TAConfigManager.config) {
            if (option.shouldSyncValue(logicalSide)) {
                option.deserialize(buf);
            }
        }
    }
    
    public static ByteBuf createSyncBuffer(final Side targetSide) {
        final ByteBuf buf = Unpooled.buffer();
        for (final ConfigOption<?> option : TAConfigManager.config) {
            if (option.shouldSyncValue(targetSide)) {
                option.serialize(buf);
            }
        }
        return buf;
    }
    
    static {
        TAConfigManager.config = new ArrayList<ConfigOption<?>>();
    }
}
