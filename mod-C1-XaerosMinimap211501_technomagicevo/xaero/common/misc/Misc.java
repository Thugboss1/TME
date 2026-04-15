// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.misc;

import net.minecraft.client.gui.GuiTextField;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import java.io.InputStream;
import java.io.BufferedOutputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.Chunk;
import xaero.common.gui.IScreenBase;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;
import net.minecraft.client.settings.KeyBinding;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;

public class Misc
{
    public static void minecraftOrtho(final ScaledResolution scaledresolution) {
        GlStateManager.func_179096_D();
        GlStateManager.func_179130_a(0.0, scaledresolution.func_78327_c(), scaledresolution.func_78324_d(), 0.0, 1000.0, 3000.0);
    }
    
    public static Path quickFileBackupMove(final Path file) throws IOException {
        Path backupPath = null;
        for (int backupNumber = 0; Files.exists(backupPath = file.resolveSibling(file.getFileName().toString() + ".backup" + backupNumber), new LinkOption[0]); ++backupNumber) {}
        Files.move(file, backupPath, new CopyOption[0]);
        return backupPath;
    }
    
    public static void safeMoveAndReplace(final Path from, final Path to, final boolean backupFromOnFail) throws IOException {
        Path backupPath = null;
        try {
            if (Files.exists(to, new LinkOption[0])) {
                backupPath = quickFileBackupMove(to);
            }
            Files.move(from, to, new CopyOption[0]);
        }
        catch (final IOException ioe) {
            while (backupFromOnFail) {
                try {
                    if (Files.exists(from, new LinkOption[0])) {
                        quickFileBackupMove(from);
                    }
                }
                catch (final IOException ioe2) {
                    try {
                        Thread.sleep(10L);
                    }
                    catch (final InterruptedException ex) {}
                    continue;
                }
                break;
            }
            throw ioe;
        }
        if (backupPath != null) {
            Files.delete(backupPath);
        }
    }
    
    public static boolean inputMatchesKeyBinding(final boolean mouse, int code, final KeyBinding kb) {
        if (code == 0) {
            return false;
        }
        if (mouse) {
            code -= 100;
        }
        return kb.func_151463_i() == code;
    }
    
    public static boolean screenShouldSkipWorldRender(final IXaeroMinimap modMain, final GuiScreen screen, final boolean checkOtherMod) {
        return (screen instanceof IScreenBase && ((IScreenBase)screen).shouldSkipWorldRender()) || (checkOtherMod && modMain.getSupportMods().worldmap() && modMain.getSupportMods().worldmapSupport.screenShouldSkipWorldRender(screen));
    }
    
    public static long getChunkPosAsLong(final Chunk chunk) {
        return ChunkPos.func_77272_a(chunk.func_76632_l().field_77276_a, chunk.func_76632_l().field_77275_b);
    }
    
    public static Field getFieldReflection(final Class<?> c, final String obfuscatedName, final String shortObfuscatedName, final String name) {
        Field field = null;
        try {
            field = c.getDeclaredField(obfuscatedName);
        }
        catch (final NoSuchFieldException e) {
            field = getFieldReflection(c, shortObfuscatedName, name);
        }
        return field;
    }
    
    public static Field getFieldReflection(final Class<?> c, final String obfuscatedName, final String name) {
        Field field = null;
        try {
            field = c.getDeclaredField(obfuscatedName);
        }
        catch (final NoSuchFieldException e) {
            try {
                field = c.getDeclaredField(name);
            }
            catch (final NoSuchFieldException e2) {
                throw new RuntimeException(e2);
            }
        }
        return field;
    }
    
    public static <A, B> B getReflectFieldValue(final A parentObject, final Field field) {
        final boolean accessibleBU = field.isAccessible();
        field.setAccessible(true);
        B result = null;
        try {
            result = (B)field.get(parentObject);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        field.setAccessible(accessibleBU);
        return result;
    }
    
    public static Method getMethodReflection(final Class<?> c, final String obfuscatedName, final String shortObfuscatedName, final String name, final Class<?>... parameters) {
        Method method = null;
        try {
            method = c.getDeclaredMethod(obfuscatedName, parameters);
        }
        catch (final NoSuchMethodException e) {
            method = getMethodReflection(c, shortObfuscatedName, name, parameters);
        }
        return method;
    }
    
    public static Method getMethodReflection(final Class<?> c, final String obfuscatedName, final String name, final Class<?>... parameters) {
        Method method = null;
        try {
            method = c.getDeclaredMethod(obfuscatedName, parameters);
        }
        catch (final NoSuchMethodException e) {
            try {
                method = c.getDeclaredMethod(name, parameters);
            }
            catch (final NoSuchMethodException e2) {
                throw new RuntimeException(e2);
            }
        }
        return method;
    }
    
    public static <A, B> B getReflectMethodValue(final A parentObject, final Method method, final Object... arguments) {
        final boolean accessibleBU = method.isAccessible();
        method.setAccessible(true);
        B result = null;
        try {
            result = (B)method.invoke(parentObject, arguments);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        method.setAccessible(accessibleBU);
        return result;
    }
    
    public static void download(final BufferedOutputStream output, final InputStream input) throws IOException {
        final byte[] buffer = new byte[256];
        while (true) {
            final int read = input.read(buffer, 0, buffer.length);
            if (read < 0) {
                break;
            }
            output.write(buffer, 0, read);
        }
        output.flush();
        input.close();
        output.close();
    }
    
    public static boolean hasItem(final EntityPlayer player, final Item item) {
        return hasItem((NonNullList<ItemStack>)player.field_71071_by.field_184439_c, -1, item) || hasItem((NonNullList<ItemStack>)player.field_71071_by.field_70460_b, -1, item) || hasItem((NonNullList<ItemStack>)player.field_71071_by.field_70462_a, 9, item);
    }
    
    public static boolean hasItem(final NonNullList<ItemStack> inventory, final int limit, final Item item) {
        for (int i = 0; i < inventory.size() && (limit == -1 || i < limit); ++i) {
            if (inventory.get(i) != null && ((ItemStack)inventory.get(i)).func_77973_b() == item) {
                return true;
            }
        }
        return false;
    }
    
    public static void setFieldText(final GuiTextField field, final String text) {
        setFieldText(field, text, -1);
    }
    
    public static void setFieldText(final GuiTextField field, final String text, final int color) {
        field.func_146193_g(color);
        if (field.func_146179_b().equals(text)) {
            return;
        }
        field.func_146180_a(text);
    }
}
