// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import net.minecraft.nbt.JsonToNBT;
import java.util.ArrayList;
import java.io.InputStream;
import net.minecraft.nbt.NBTException;
import com.google.common.io.ByteStreams;
import java.io.IOException;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class VampireBookManager
{
    private static final String TAG = "VampireBookManager";
    private static VampireBookManager ourInstance;
    private NBTTagCompound[] bookTags;
    
    public static VampireBookManager getInstance() {
        return VampireBookManager.ourInstance;
    }
    
    private VampireBookManager() {
        this.bookTags = null;
    }
    
    public void applyRandomBook(final ItemStack stack, final Random rnd) {
        final NBTTagCompound nbt = (this.bookTags == null || this.bookTags.length == 0) ? new NBTTagCompound() : this.bookTags[rnd.nextInt(this.bookTags.length)];
        stack.func_77982_d(nbt);
    }
    
    public ItemStack getRandomBook(final Random rnd) {
        final ItemStack book = new ItemStack((Item)ModItems.vampire_book, 1);
        this.applyRandomBook(book, rnd);
        return book;
    }
    
    public void init() {
        InputStream inputStream = null;
        try {
            inputStream = VampirismMod.class.getResourceAsStream("/vampireBooks.txt");
            if (inputStream == null) {
                throw new IOException("Could not find 'vampireBooks.txt' in resources");
            }
            final String data = new String(ByteStreams.toByteArray(inputStream));
            this.parseBooks(data);
        }
        catch (final NBTException e) {
            VampirismMod.log.w("VampireBookManager", "----------------------------------------", new Object[0]);
            VampirismMod.log.e("VampireBookManager", (Throwable)e, "Failed to convert vampire books to NBT", new Object[0]);
            VampirismMod.log.w("VampireBookManager", "----------------------------------------", new Object[0]);
        }
        catch (final IOException e2) {
            VampirismMod.log.e("VampireBookManager", e2, "Failed to read vampire books from resources", new Object[0]);
        }
        finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (final IOException e3) {
                    VampirismMod.log.e("VampireBookManager", e3, "Failed to close InputStream", new Object[0]);
                }
            }
        }
    }
    
    private void parseBooks(final String data) throws NBTException {
        final ArrayList<NBTTagCompound> books = new ArrayList<NBTTagCompound>();
        final String[] split;
        final String[] lines = split = data.split("\n");
        for (final String line : split) {
            final NBTTagCompound nbt = JsonToNBT.func_180713_a(line);
            books.add(nbt);
        }
        this.bookTags = books.toArray(new NBTTagCompound[books.size()]);
    }
    
    static {
        VampireBookManager.ourInstance = new VampireBookManager();
    }
}
