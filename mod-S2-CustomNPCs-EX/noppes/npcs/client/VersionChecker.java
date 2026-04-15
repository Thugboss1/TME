// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.Minecraft;

public class VersionChecker extends Thread
{
    @Override
    public void run() {
        final String name = "§2CustomNpcs§f";
        final String link = "§9§nClick here";
        final String text = name + " installed. For more info " + link;
        try {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        }
        catch (final NoSuchMethodError e) {
            return;
        }
        EntityPlayer player;
        while ((player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g) == null) {
            try {
                Thread.sleep(2000L);
            }
            catch (final InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        final TextComponentTranslation message = new TextComponentTranslation(text, new Object[0]);
        message.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.OPEN_URL, "http://www.kodevelopment.nl/minecraft/customnpcs/"));
        player.func_145747_a((ITextComponent)message);
    }
}
