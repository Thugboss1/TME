// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api.seals;

import net.minecraft.client.resources.I18n;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import thaumcraft.api.aspects.Aspect;

public class SealCombination
{
    public final Aspect[] slots;
    private final String modid;
    private String desc;
    
    public SealCombination(final Aspect i, final Aspect j, final Aspect k) {
        (this.slots = new Aspect[3])[0] = i;
        this.slots[1] = j;
        this.slots[2] = k;
        final ModContainer amc = Loader.instance().activeModContainer();
        if (amc != null) {
            this.modid = amc.getModId();
        }
        else {
            this.modid = null;
        }
    }
    
    public String getModid() {
        return this.modid;
    }
    
    public String getModName() {
        return (this.modid != null) ? Loader.instance().getIndexedModList().get(this.modid).getName() : "Unknown";
    }
    
    public String getAuthor() {
        final String al;
        return (this.modid != null && !(al = Loader.instance().getIndexedModList().get(this.modid).getMetadata().getAuthorList()).isEmpty()) ? al : "Unknown";
    }
    
    public String getRender(final TileSeal seal, final int index) {
        return "com.pengu.lostthaumaturgy.client.render.seal.LTSealRenders.renderNone";
    }
    
    public boolean isValid(final TileSeal seal) {
        for (int i = 0; i < 3; ++i) {
            if (this.slots[i] != seal.getSymbol(i)) {
                return false;
            }
        }
        return true;
    }
    
    private String nameAspect(final int i) {
        return (this.slots[i] != null) ? this.slots[i].getName() : "None";
    }
    
    public SealCombination withDescriptionKey(final String key) {
        this.desc = key;
        return this;
    }
    
    public String getDescription(final TileSeal seal) {
        return (this.desc != null) ? I18n.func_135052_a(this.desc, new Object[0]) : null;
    }
    
    @Override
    public String toString() {
        return this.nameAspect(0) + ", " + this.nameAspect(1) + ", " + this.nameAspect(2);
    }
}
