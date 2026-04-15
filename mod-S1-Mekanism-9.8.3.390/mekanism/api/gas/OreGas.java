// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.gas;

import net.minecraft.util.text.translation.I18n;

public class OreGas extends Gas
{
    private String oreLangKey;
    private OreGas cleanGas;
    
    public OreGas(final String s, final String oreLangKey) {
        super(s, "mekanism:blocks/liquid/Liquid" + (s.contains("clean") ? "Clean" : "") + "Ore");
        this.oreLangKey = oreLangKey;
        this.setTint(15912295);
    }
    
    public OreGas(final String s, final String oreLangKey, final int tint, final boolean isClean) {
        super(s, "mekanism:blocks/liquid/Liquid" + (isClean ? "Clean" : "") + "Ore");
        this.oreLangKey = oreLangKey;
        this.setTint(tint);
        this.setVisible(false);
    }
    
    public OreGas(final String s, final String oreLangKey, final int tint) {
        this(s, oreLangKey, tint, true);
    }
    
    public OreGas(final String s, final String oreLangKey, final int tint, final OreGas clean) {
        this(s, oreLangKey, tint, false);
        this.setCleanGas(clean);
    }
    
    public boolean isClean() {
        return this.getCleanGas() == null;
    }
    
    public OreGas getCleanGas() {
        return this.cleanGas;
    }
    
    public OreGas setCleanGas(final OreGas gas) {
        this.cleanGas = gas;
        return this;
    }
    
    public String getOreName() {
        return I18n.func_74838_a(this.oreLangKey);
    }
}
