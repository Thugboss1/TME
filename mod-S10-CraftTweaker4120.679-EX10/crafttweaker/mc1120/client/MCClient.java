// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.client;

import org.lwjgl.input.Keyboard;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.client.Minecraft;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.client.IClient;

public class MCClient implements IClient
{
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
    }
    
    @Override
    public String getLanguage() {
        return FMLClientHandler.instance().getCurrentLanguage();
    }
    
    @Override
    public boolean isKeyDown(final String keyName) {
        return Keyboard.isKeyDown(Keyboard.getKeyIndex(keyName));
    }
    
    @Override
    public boolean isKeyDown(final int keyCode) {
        return Keyboard.isKeyDown(keyCode);
    }
}
