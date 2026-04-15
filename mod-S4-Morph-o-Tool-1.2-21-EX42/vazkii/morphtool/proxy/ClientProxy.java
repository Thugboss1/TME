// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool.proxy;

import net.minecraft.util.EnumHand;
import vazkii.morphtool.ConfigHandler;
import net.minecraft.client.Minecraft;
import vazkii.morphtool.ClientHandler;
import net.minecraftforge.common.MinecraftForge;

public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit() {
        super.preInit();
        MinecraftForge.EVENT_BUS.register((Object)ClientHandler.INSTANCE);
    }
    
    @Override
    public void updateEquippedItem() {
        Minecraft.func_71410_x().field_71460_t.field_78516_c.func_187460_a(ConfigHandler.invertHandShift ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
    }
}
