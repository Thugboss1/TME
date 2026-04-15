// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.fancymenuextra;

import lombok.Generated;
import org.lwjgl.input.Keyboard;
import java.util.Locale;
import gnu.trove.list.array.TIntArrayList;
import javax.annotation.Nonnull;
import gnu.trove.list.TIntList;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.nio.file.Path;
import java.io.IOException;
import java.util.List;
import net.minecraftforge.common.MinecraftForge;
import com.google.gson.JsonParseException;
import org.apache.commons.lang3.StringUtils;
import net.minecraft.util.JsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonArray;
import java.nio.charset.StandardCharsets;
import com.google.gson.Gson;
import com.google.common.collect.ImmutableList;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;
import de.keksuccino.fancymenu.menu.placeholder.v2.PlaceholderRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "fancymenuextra", name = "FancyMenuExtra", version = "1.0", dependencies = "required-after:fancymenu@[2.14.9,)")
public final class FancyMenuExtraMod
{
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        PlaceholderRegistry.registerPlaceholder((Placeholder)new PlayerSessionPlaceholder());
        PlaceholderRegistry.registerPlaceholder((Placeholder)new UnixTimestampPlaceholder());
        final Path path = event.getModConfigurationDirectory().toPath().resolve("fancymenuextra.json");
        if (Files.exists(path, new LinkOption[0])) {
            try {
                final ImmutableList.Builder<Action> builder = (ImmutableList.Builder<Action>)ImmutableList.builder();
                final Gson gson = new Gson();
                final String json = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
                final JsonArray root = (JsonArray)gson.fromJson(json, (Class)JsonArray.class);
                for (final JsonElement element : root) {
                    final JsonObject object = element.getAsJsonObject();
                    final TIntList keyboardShortcuts = parseKeyboardShortcuts(JsonUtils.func_151200_h(object, "keyboardShortcuts"));
                    final String command = JsonUtils.func_151219_a(object, "command", (String)null);
                    final String openGuiClass = JsonUtils.func_151219_a(object, "openGuiClass", (String)null);
                    if (StringUtils.isBlank((CharSequence)command) && StringUtils.isBlank((CharSequence)openGuiClass)) {
                        throw new JsonParseException("Expected command or openGuiClass to be a string, was null or blank");
                    }
                    builder.add((Object)new Action(keyboardShortcuts, command, openGuiClass));
                }
                final ImmutableList<Action> actions = (ImmutableList<Action>)builder.build();
                if (!actions.isEmpty()) {
                    MinecraftForge.EVENT_BUS.register((Object)new KeyInputHandler((List<Action>)actions));
                    event.getModLog().info("Register key input handler with {} actions", (Object)actions.size());
                }
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
    
    @Nonnull
    private static TIntList parseKeyboardShortcuts(@Nonnull final String keyboardShortcutsRaw) {
        final String[] shortcuts = keyboardShortcutsRaw.split("\\+");
        final TIntArrayList keyboardShortcuts = new TIntArrayList(shortcuts.length);
        for (final String shortcut : shortcuts) {
            final String shortcutUpperCase = shortcut.toUpperCase(Locale.ENGLISH);
            final int keyIndex = Keyboard.getKeyIndex(shortcutUpperCase);
            if (keyIndex == 0) {
                throw new JsonParseException("Invalid keyboard shortcut: " + shortcutUpperCase);
            }
            keyboardShortcuts.add(keyIndex);
        }
        return (TIntList)keyboardShortcuts;
    }
    
    public static final class Action
    {
        private final TIntList keyboardShortcuts;
        private final String command;
        private final String openGuiClass;
        
        @Generated
        public Action(final TIntList keyboardShortcuts, final String command, final String openGuiClass) {
            this.keyboardShortcuts = keyboardShortcuts;
            this.command = command;
            this.openGuiClass = openGuiClass;
        }
        
        @Generated
        public TIntList getKeyboardShortcuts() {
            return this.keyboardShortcuts;
        }
        
        @Generated
        public String getCommand() {
            return this.command;
        }
        
        @Generated
        public String getOpenGuiClass() {
            return this.openGuiClass;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Action)) {
                return false;
            }
            final Action other = (Action)o;
            final Object this$keyboardShortcuts = this.getKeyboardShortcuts();
            final Object other$keyboardShortcuts = other.getKeyboardShortcuts();
            Label_0055: {
                if (this$keyboardShortcuts == null) {
                    if (other$keyboardShortcuts == null) {
                        break Label_0055;
                    }
                }
                else if (this$keyboardShortcuts.equals(other$keyboardShortcuts)) {
                    break Label_0055;
                }
                return false;
            }
            final Object this$command = this.getCommand();
            final Object other$command = other.getCommand();
            Label_0092: {
                if (this$command == null) {
                    if (other$command == null) {
                        break Label_0092;
                    }
                }
                else if (this$command.equals(other$command)) {
                    break Label_0092;
                }
                return false;
            }
            final Object this$openGuiClass = this.getOpenGuiClass();
            final Object other$openGuiClass = other.getOpenGuiClass();
            if (this$openGuiClass == null) {
                if (other$openGuiClass == null) {
                    return true;
                }
            }
            else if (this$openGuiClass.equals(other$openGuiClass)) {
                return true;
            }
            return false;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final Object $keyboardShortcuts = this.getKeyboardShortcuts();
            result = result * 59 + (($keyboardShortcuts == null) ? 43 : $keyboardShortcuts.hashCode());
            final Object $command = this.getCommand();
            result = result * 59 + (($command == null) ? 43 : $command.hashCode());
            final Object $openGuiClass = this.getOpenGuiClass();
            result = result * 59 + (($openGuiClass == null) ? 43 : $openGuiClass.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "FancyMenuExtraMod.Action(keyboardShortcuts=" + this.getKeyboardShortcuts() + ", command=" + this.getCommand() + ", openGuiClass=" + this.getOpenGuiClass() + ")";
        }
    }
}
