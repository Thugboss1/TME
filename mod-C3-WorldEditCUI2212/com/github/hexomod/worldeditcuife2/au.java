// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import java.util.Collection;
import com.google.common.collect.ImmutableList;

public interface au<O extends d<?>> extends M, com.github.hexomod.worldeditcuife2.O
{
    a<O> c();
    
    au<O> a(final a<O> p0);
    
    ImmutableList<O> d();
    
    au<O> a(final Collection<O> p0);
    
    O p();
    
    au<O> a(final O p0);
    
    public static final class b<D> implements d<D>
    {
        private final D a;
        
        public b(final D displayObject) {
            this.a = displayObject;
        }
        
        @Override
        public D a() {
            return this.a;
        }
        
        @Override
        public int hashCode() {
            return HashCodeBuilder.reflectionHashCode((Object)this, new String[0]);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return EqualsBuilder.reflectionEquals((Object)this, obj, new String[0]);
        }
        
        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString((Object)this, ToStringStyle.SHORT_PREFIX_STYLE);
        }
    }
    
    public static final class c<U, D> implements d<D>
    {
        private final U a;
        private final D b;
        
        public c(final U userObject, final D displayObject) {
            this.a = userObject;
            this.b = displayObject;
        }
        
        public U b() {
            return this.a;
        }
        
        @Override
        public D a() {
            return this.b;
        }
        
        @Override
        public int hashCode() {
            return HashCodeBuilder.reflectionHashCode((Object)this, new String[0]);
        }
        
        @Override
        public boolean equals(final Object obj) {
            return EqualsBuilder.reflectionEquals((Object)this, obj, new String[0]);
        }
        
        @Override
        public String toString() {
            return ToStringBuilder.reflectionToString((Object)this, ToStringStyle.SHORT_PREFIX_STYLE);
        }
    }
    
    public interface d<D>
    {
        D a();
    }
    
    public interface a<O extends d<?>>
    {
        void a(final au<O> p0, final O p1);
    }
}
