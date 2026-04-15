// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

enum VanillaProfessions
{
    farmer(0, 1), 
    fisherman(0, 2), 
    shepherd(0, 3), 
    fletcher(0, 4), 
    librarian(1, 0), 
    cleric(2, 0), 
    armor(3, 1), 
    weapon(3, 2), 
    tool(3, 3), 
    butcher(4, 1), 
    leather(4, 2);
    
    final int profession;
    final int career;
    
    private VanillaProfessions(final int profession, final int career) {
        this.profession = profession;
        this.career = career;
    }
}
