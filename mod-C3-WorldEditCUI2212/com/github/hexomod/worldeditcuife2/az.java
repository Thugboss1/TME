// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.ChatAllowedCharacters;

public interface az extends M, O
{
    d c();
    
    az a(final d p0);
    
    int d();
    
    az e(final int p0);
    
    a p();
    
    az a(final a p0);
    
    String q();
    
    az a(final String p0);
    
    String r();
    
    void b(final String p0);
    
    void f(final int p0);
    
    void g(final int p0);
    
    void h(final int p0);
    
    void i(final int p0);
    
    public static class e implements a
    {
        @Override
        public boolean isAllowedCharacter(final char c) {
            return ChatAllowedCharacters.func_71566_a(c);
        }
    }
    
    public static class c implements a
    {
        @Override
        public boolean isAllowedCharacter(final char c) {
            return Character.isDigit(c) || c == '-';
        }
    }
    
    public static class b implements a
    {
        @Override
        public boolean isAllowedCharacter(final char c) {
            return Character.isDigit(c) || c == '-' || c == '.';
        }
    }
    
    public interface a
    {
        boolean isAllowedCharacter(final char p0);
    }
    
    public interface d
    {
        void keyTyped(final az p0, final char p1, final int p2);
    }
}
