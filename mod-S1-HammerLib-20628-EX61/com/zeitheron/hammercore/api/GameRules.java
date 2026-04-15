// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import net.minecraft.world.World;
import java.util.HashMap;
import net.minecraft.server.MinecraftServer;
import javax.annotation.Nonnull;
import java.util.Map;

public class GameRules
{
    public static final Map<String, GameRuleEntry> entries;
    
    public static void registerGameRule(final GameRuleEntry entry) {
        GameRules.entries.put(entry.name, entry);
    }
    
    @Nonnull
    public static GameRuleEntry getEntry(final String name) {
        return GameRules.entries.getOrDefault(name, GameRuleEntry.NIL);
    }
    
    public static void load(final MinecraftServer server) {
    }
    
    public static void cleanup() {
    }
    
    static {
        entries = new HashMap<String, GameRuleEntry>();
    }
    
    public static class GameRuleEntry
    {
        private static final GameRuleEntry NIL;
        public final String name;
        public final String i18nDesc;
        public final Object defVal;
        public final ValueType type;
        
        public GameRuleEntry(final String name, final Object defValue, final String i18nDesc, final ValueType type) {
            this.i18nDesc = i18nDesc;
            this.name = name;
            this.defVal = defValue;
            this.type = type;
        }
        
        public String getValue(final World world) {
            if (this == GameRuleEntry.NIL) {
                return "";
            }
            if (!world.func_82736_K().func_82765_e(this.name)) {
                return (String)this.defVal;
            }
            return world.func_82736_K().func_82767_a(this.name);
        }
        
        public int getInt(final World world) {
            if (this == GameRuleEntry.NIL) {
                return 0;
            }
            if (this.type != ValueType.INT_VALUE) {
                return 0;
            }
            if (!world.func_82736_K().func_82765_e(this.name)) {
                return (int)this.defVal;
            }
            return world.func_82736_K().func_180263_c(this.name);
        }
        
        public boolean getBool(final World world) {
            if (this == GameRuleEntry.NIL) {
                return false;
            }
            if (this.type != ValueType.BOOLEAN_VALUE) {
                return false;
            }
            if (!world.func_82736_K().func_82765_e(this.name)) {
                return (boolean)this.defVal;
            }
            return world.func_82736_K().func_82766_b(this.name);
        }
        
        public double getDouble(final World world) {
            if (this == GameRuleEntry.NIL) {
                return 0.0;
            }
            if (this.type != ValueType.DECIMAL_VALUE) {
                return 0.0;
            }
            if (!world.func_82736_K().func_82765_e(this.name)) {
                return ((Number)this.defVal).doubleValue();
            }
            try {
                return Double.parseDouble(this.getValue(world));
            }
            catch (final Throwable t) {
                return 0.0;
            }
        }
        
        public float getFloat(final World world) {
            if (this == GameRuleEntry.NIL) {
                return 0.0f;
            }
            if (this.type != ValueType.DECIMAL_VALUE && !this.name.equals("hc_falldamagemult")) {
                return 0.0f;
            }
            if (!world.func_82736_K().func_82765_e(this.name)) {
                return ((Number)this.defVal).floatValue();
            }
            try {
                return Float.parseFloat(this.getValue(world));
            }
            catch (final Throwable t) {
                return 0.0f;
            }
        }
        
        static {
            NIL = new GameRuleEntry("unknown", "", "gamerules.hc_unknown", ValueType.STRING_VALUE);
        }
    }
    
    public enum ValueType
    {
        STRING_VALUE(0), 
        BOOLEAN_VALUE(1), 
        INT_VALUE(2), 
        DECIMAL_VALUE(0);
        
        final int ord;
        
        private ValueType(final int ord) {
            this.ord = ord;
        }
        
        public net.minecraft.world.GameRules.ValueType toNM() {
            return net.minecraft.world.GameRules.ValueType.values()[this.ord];
        }
    }
}
