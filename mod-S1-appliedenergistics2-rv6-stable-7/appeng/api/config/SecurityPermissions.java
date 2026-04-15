// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.config;

public enum SecurityPermissions
{
    INJECT, 
    EXTRACT, 
    CRAFT, 
    BUILD, 
    SECURITY;
    
    private final String unlocalizedName;
    
    private SecurityPermissions() {
        this.unlocalizedName = "gui.appliedenergistics2.security." + this.name().toLowerCase();
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName + ".name";
    }
    
    public String getUnlocalizedTip() {
        return this.unlocalizedName + ".tip";
    }
}
