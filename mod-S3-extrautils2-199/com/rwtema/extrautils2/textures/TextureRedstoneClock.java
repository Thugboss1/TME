// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureRedstoneClock extends TextureAtlasSprite
{
    public TextureRedstoneClock(final String spriteName) {
        super(spriteName);
    }
    
    public void func_94219_l() {
        ++this.field_110983_h;
        if (this.field_110983_h >= 2) {
            this.field_110983_h = 0;
            final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
            final int size = this.field_110976_a.size();
            final int t = (theWorld != null) ? ((int)(theWorld.func_82737_E() % (20 * size)) * size / 20 % size) : 0;
            int k = this.field_110973_g;
            if (t == this.field_110973_g) {
                return;
            }
            int numSteps = t - this.field_110973_g;
            if (numSteps < 0) {
                numSteps += 20;
            }
            if (numSteps <= 2) {
                k += numSteps;
            }
            else {
                if (numSteps > size * 3 / 4) {
                    return;
                }
                k += 4;
            }
            k %= size;
            if (this.field_110973_g != k) {
                TextureUtil.func_147955_a((int[][])this.field_110976_a.get(k), this.field_130223_c, this.field_130224_d, this.field_110975_c, this.field_110974_d, false, false);
                this.field_110973_g = k;
            }
        }
    }
}
