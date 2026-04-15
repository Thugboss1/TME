// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.fixers;

import net.minecraft.util.datafix.IFixableData;

public abstract class BaseMekanismFixer implements IFixableData
{
    private final MekanismDataFixers.MekFixers fixer;
    
    protected BaseMekanismFixer(final MekanismDataFixers.MekFixers fixer) {
        this.fixer = fixer;
    }
    
    public int func_188216_a() {
        return this.fixer.getFixVersion();
    }
}
