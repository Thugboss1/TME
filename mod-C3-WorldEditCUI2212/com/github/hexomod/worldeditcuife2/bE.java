// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;

public enum bE
{
    DOWN_NORTH(EnumFacing.DOWN, EnumFacing.NORTH, "down north"), 
    DOWN_SOUTH(EnumFacing.DOWN, EnumFacing.SOUTH, "down south"), 
    DOWN_WEST(EnumFacing.DOWN, EnumFacing.WEST, "down west"), 
    DOWN_EAST(EnumFacing.DOWN, EnumFacing.EAST, "down east"), 
    UP_NORTH(EnumFacing.UP, EnumFacing.NORTH, "up north"), 
    UP_SOUTH(EnumFacing.UP, EnumFacing.SOUTH, "up south"), 
    UP_WEST(EnumFacing.UP, EnumFacing.WEST, "up west"), 
    UP_EAST(EnumFacing.UP, EnumFacing.EAST, "up east"), 
    NORTH_DOWN(EnumFacing.NORTH, EnumFacing.DOWN, "north down", bE.DOWN_NORTH), 
    NORTH_UP(EnumFacing.NORTH, EnumFacing.UP, "north up", bE.UP_NORTH), 
    NORTH_WEST(EnumFacing.NORTH, EnumFacing.WEST, "north west"), 
    NORTH_EAST(EnumFacing.NORTH, EnumFacing.EAST, "north east"), 
    SOUTH_DOWN(EnumFacing.SOUTH, EnumFacing.DOWN, "south down", bE.DOWN_SOUTH), 
    SOUTH_UP(EnumFacing.SOUTH, EnumFacing.UP, "south up", bE.UP_SOUTH), 
    SOUTH_WEST(EnumFacing.SOUTH, EnumFacing.WEST, "south west"), 
    SOUTH_EAST(EnumFacing.SOUTH, EnumFacing.EAST, "south east"), 
    WEST_DOWN(EnumFacing.WEST, EnumFacing.DOWN, "west down", bE.DOWN_WEST), 
    WEST_UP(EnumFacing.WEST, EnumFacing.UP, "west up", bE.UP_WEST), 
    WEST_NORTH(EnumFacing.WEST, EnumFacing.NORTH, "west north", bE.NORTH_WEST), 
    WEST_SOUTH(EnumFacing.WEST, EnumFacing.SOUTH, "west south", bE.SOUTH_WEST), 
    EAST_DOWN(EnumFacing.EAST, EnumFacing.DOWN, "east down", bE.DOWN_EAST), 
    EAST_UP(EnumFacing.EAST, EnumFacing.UP, "east up", bE.UP_EAST), 
    EAST_NORTH(EnumFacing.EAST, EnumFacing.NORTH, "east north", bE.NORTH_EAST), 
    EAST_SOUTH(EnumFacing.EAST, EnumFacing.SOUTH, "east south", bE.SOUTH_EAST);
    
    private EnumFacing face;
    private EnumFacing direction;
    private bE sameAs;
    private String name;
    public static final ArrayList<bE> UNIQUE_EDGES;
    private static final Map<String, bE> NAME_LOOKUP;
    
    private bE(final EnumFacing face, final EnumFacing direction, final String name) {
        this.face = face;
        this.direction = direction;
        this.name = name;
    }
    
    private bE(final EnumFacing face, final EnumFacing direction, final String name, final bE sameAs) {
        this.face = face;
        this.direction = direction;
        this.name = name;
        this.sameAs = sameAs;
    }
    
    public static bE a(final bE edge) {
        for (final bE enumEdge : values()) {
            if (enumEdge.equals(edge)) {
                return edge;
            }
            if (enumEdge.sameAs != null && enumEdge.sameAs.equals(edge)) {
                return enumEdge;
            }
        }
        return null;
    }
    
    public static bE a(final String name) {
        return a(bE.NAME_LOOKUP.get(name.toLowerCase()));
    }
    
    public static bE a(final int index) {
        return a(values()[index]);
    }
    
    public static bE b(final int index) {
        return a(bE.UNIQUE_EDGES.get(index));
    }
    
    static {
        UNIQUE_EDGES = new ArrayList<bE>(12);
        NAME_LOOKUP = new HashMap<String, bE>(24);
        for (final bE enumEdge : values()) {
            if (enumEdge.sameAs != null) {
                enumEdge.sameAs.sameAs = enumEdge;
            }
            else {
                bE.UNIQUE_EDGES.add(enumEdge);
            }
            bE.NAME_LOOKUP.put(enumEdge.name.toLowerCase(), enumEdge);
        }
    }
}
