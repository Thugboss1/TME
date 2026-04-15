// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.world.chunk.NibbleArray;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ExtendedBlockStorage.class })
public class MixinExtendedBlockStorage
{
    @Shadow
    private NibbleArray field_76685_h;
    @Shadow
    private int field_76682_b;
    @Shadow
    private NibbleArray field_76679_g;
    private int lightRefCount;
    
    public MixinExtendedBlockStorage() {
        this.lightRefCount = -1;
    }
    
    @Overwrite
    public void func_76657_c(final int x, final int y, final int z, final int value) {
        this.field_76685_h.func_76581_a(x, y, z, value);
        this.lightRefCount = -1;
    }
    
    @Overwrite
    public void func_76677_d(final int x, final int y, final int z, final int value) {
        this.field_76679_g.func_76581_a(x, y, z, value);
        this.lightRefCount = -1;
    }
    
    @Overwrite
    public void func_76659_c(final NibbleArray array) {
        this.field_76679_g = array;
        this.lightRefCount = -1;
    }
    
    @Overwrite
    public void func_76666_d(final NibbleArray array) {
        this.field_76685_h = array;
        this.lightRefCount = -1;
    }
    
    @Overwrite
    public boolean func_76663_a() {
        if (this.field_76682_b != 0) {
            return false;
        }
        if (this.lightRefCount == -1) {
            if (this.checkLightArrayEqual(this.field_76685_h, (byte)(-1)) && this.checkLightArrayEqual(this.field_76679_g, (byte)0)) {
                this.lightRefCount = 0;
            }
            else {
                this.lightRefCount = 1;
            }
        }
        return this.lightRefCount == 0;
    }
    
    private boolean checkLightArrayEqual(final NibbleArray storage, final byte val) {
        if (storage == null) {
            return true;
        }
        final byte[] func_177481_a;
        final byte[] arr = func_177481_a = storage.func_177481_a();
        for (final byte b : func_177481_a) {
            if (b != val) {
                return false;
            }
        }
        return true;
    }
}
