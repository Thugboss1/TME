// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration;

import appeng.integration.abstraction.IInvTweaks;
import appeng.integration.abstraction.IMekanism;
import appeng.integration.abstraction.IRC;
import appeng.integration.abstraction.IJEI;
import appeng.integration.abstraction.IIC2;

public final class Integrations
{
    static IIC2 ic2;
    static IJEI jei;
    static IRC rc;
    static IMekanism mekanism;
    static IInvTweaks invTweaks;
    
    private Integrations() {
    }
    
    public static IIC2 ic2() {
        return Integrations.ic2;
    }
    
    public static IJEI jei() {
        return Integrations.jei;
    }
    
    public static IRC rc() {
        return Integrations.rc;
    }
    
    public static IMekanism mekanism() {
        return Integrations.mekanism;
    }
    
    public static IInvTweaks invTweaks() {
        return Integrations.invTweaks;
    }
    
    static IIC2 setIc2(final IIC2 ic2) {
        return Integrations.ic2 = ic2;
    }
    
    static IJEI setJei(final IJEI jei) {
        return Integrations.jei = jei;
    }
    
    static IRC setRc(final IRC rc) {
        return Integrations.rc = rc;
    }
    
    static IMekanism setMekanism(final IMekanism mekanism) {
        return Integrations.mekanism = mekanism;
    }
    
    static IInvTweaks setInvTweaks(final IInvTweaks invTweaks) {
        return Integrations.invTweaks = invTweaks;
    }
    
    static {
        Integrations.ic2 = new IIC2.Stub();
        Integrations.jei = new IJEI.Stub();
        Integrations.rc = new IRC.Stub();
        Integrations.mekanism = new IMekanism.Stub();
        Integrations.invTweaks = new IInvTweaks.Stub();
    }
}
