// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

@Deprecated
public class ContributorEntry
{
    public final String name;
    public final String ign;
    public final String role;
    public final String comment;
    
    public ContributorEntry(final String name, final String ign, final String role, final String comment) {
        this.name = name;
        this.ign = ign;
        this.role = role;
        this.comment = comment;
    }
    
    @Override
    public String toString() {
        return String.format("Contributor: [Name: %s, IGN: %s, Role: %s, Comment: %s]", this.name, this.ign, this.role, this.comment);
    }
}
