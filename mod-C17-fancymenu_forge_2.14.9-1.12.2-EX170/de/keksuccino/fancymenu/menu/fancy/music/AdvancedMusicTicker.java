// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.music;

import java.lang.reflect.Field;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.audio.ISound;
import de.keksuccino.fancymenu.menu.fancy.MenuCustomization;
import de.keksuccino.fancymenu.FancyMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.MusicTicker;

public class AdvancedMusicTicker extends MusicTicker
{
    public AdvancedMusicTicker(final Minecraft client) {
        super(client);
    }
    
    public void func_181558_a(final MusicTicker.MusicType type) {
        if (type != null && type == MusicTicker.MusicType.MENU && !(boolean)FancyMenu.config.getOrDefault("playmenumusic", (Object)true)) {
            return;
        }
        if (Minecraft.func_71410_x().field_71441_e != null && (boolean)FancyMenu.config.getOrDefault("stopworldmusicwhencustomizable", (Object)false) && Minecraft.func_71410_x().field_71462_r != null && MenuCustomization.isMenuCustomizable(Minecraft.func_71410_x().field_71462_r)) {
            Minecraft.func_71410_x().func_147118_V().func_147689_b();
            return;
        }
        super.func_181558_a(type);
    }
    
    public void stop() {
        if (this.getCurrentMusic() != null) {
            Minecraft.func_71410_x().func_147118_V().func_147683_b(this.getCurrentMusic());
            this.setCurrentMusic(null);
            this.setTimeUntilNext(0);
        }
    }
    
    protected ISound getCurrentMusic() {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)MusicTicker.class, "field_147678_c");
            return (ISound)f.get(this);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected void setCurrentMusic(final ISound sound) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)MusicTicker.class, "field_147678_c");
            f.set(this, sound);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void setTimeUntilNext(final int time) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)MusicTicker.class, "field_147676_d");
            f.set(this, time);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
}
