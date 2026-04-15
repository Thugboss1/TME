// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers.data;

import java.util.Map;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.HashMap;
import java.util.Random;

public class Lines
{
    private static final Random random;
    private int lastLine;
    public HashMap<Integer, Line> lines;
    
    public Lines() {
        this.lastLine = -1;
        this.lines = new HashMap<Integer, Line>();
    }
    
    public NBTTagCompound writeToNBT() {
        final NBTTagCompound compound = new NBTTagCompound();
        final NBTTagList nbttaglist = new NBTTagList();
        for (final int slot : this.lines.keySet()) {
            final Line line = this.lines.get(slot);
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            nbttagcompound.func_74768_a("Slot", slot);
            nbttagcompound.func_74778_a("Line", line.getText());
            nbttagcompound.func_74778_a("Song", line.getSound());
            nbttaglist.func_74742_a((NBTBase)nbttagcompound);
        }
        compound.func_74782_a("Lines", (NBTBase)nbttaglist);
        return compound;
    }
    
    public void readNBT(final NBTTagCompound compound) {
        final NBTTagList nbttaglist = compound.func_150295_c("Lines", 10);
        final HashMap<Integer, Line> map = new HashMap<Integer, Line>();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound = nbttaglist.func_150305_b(i);
            final Line line = new Line();
            line.setText(nbttagcompound.func_74779_i("Line"));
            line.setSound(nbttagcompound.func_74779_i("Song"));
            map.put(nbttagcompound.func_74762_e("Slot"), line);
        }
        this.lines = map;
    }
    
    public Line getLine(final boolean isRandom) {
        if (this.lines.isEmpty()) {
            return null;
        }
        if (isRandom) {
            int i = Lines.random.nextInt(this.lines.size());
            for (final Map.Entry<Integer, Line> e : this.lines.entrySet()) {
                if (--i < 0) {
                    return e.getValue().copy();
                }
            }
        }
        ++this.lastLine;
        Line line;
        while (true) {
            this.lastLine %= 8;
            line = this.lines.get(this.lastLine);
            if (line != null) {
                break;
            }
            ++this.lastLine;
        }
        return line.copy();
    }
    
    public boolean isEmpty() {
        return this.lines.isEmpty();
    }
    
    static {
        random = new Random();
    }
}
