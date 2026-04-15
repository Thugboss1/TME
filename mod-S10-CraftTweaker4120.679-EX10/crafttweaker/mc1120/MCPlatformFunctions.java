// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120;

import crafttweaker.mc1120.item.MCItemDefinition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import crafttweaker.api.item.IItemDefinition;
import crafttweaker.mc1120.chat.MCChatMessage;
import crafttweaker.api.chat.IChatMessage;
import crafttweaker.IPlatformFunctions;

public class MCPlatformFunctions implements IPlatformFunctions
{
    public static final MCPlatformFunctions INSTANCE;
    
    private MCPlatformFunctions() {
    }
    
    @Override
    public IChatMessage getMessage(final String message) {
        return new MCChatMessage(message);
    }
    
    @Override
    public IItemDefinition getItemDefinition(final int id) {
        final Item item = Item.func_150899_d(id);
        final ResourceLocation res = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)item);
        final String sid = res.func_110624_b() + ":" + res.func_110623_a();
        return new MCItemDefinition(sid, item);
    }
    
    static {
        INSTANCE = new MCPlatformFunctions();
    }
}
