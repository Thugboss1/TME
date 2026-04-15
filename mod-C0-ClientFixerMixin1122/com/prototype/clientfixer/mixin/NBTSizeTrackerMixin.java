// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.mixin;

import org.spongepowered.asm.mixin.Overwrite;
import com.prototype.clientfixer.ClientFixer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.nbt.NBTSizeTracker;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ NBTSizeTracker.class })
public class NBTSizeTrackerMixin
{
    @Shadow
    private long field_152453_c;
    @Shadow
    @Final
    private long field_152452_b;
    
    @Overwrite
    public void func_152450_a(final long bits) {
        this.field_152453_c += bits / 8L;
        if (this.field_152453_c > this.field_152452_b) {
            System.out.println("Tried to read NBT tag that was too big; tried to allocate: " + this.field_152453_c + "bytes where max allowed: " + this.field_152452_b);
        }
        if (this.field_152453_c > ClientFixer.max) {
            throw new RuntimeException("Tried to read NBT tag that was too big; tried to allocate: " + this.field_152453_c + "bytes where max allowed: " + ClientFixer.max);
        }
    }
}
