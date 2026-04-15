// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.waypoints;

import net.minecraft.entity.Entity;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.Vec3d;

public class Waypoint implements Comparable<Waypoint>
{
    private int x;
    private int y;
    private int z;
    private String name;
    private String symbol;
    private int color;
    private boolean global;
    private boolean disabled;
    private int type;
    private boolean rotation;
    private int yaw;
    private boolean temporary;
    private boolean yIncluded;
    public static Vec3d RENDER_SORTING_POS;
    
    public Waypoint(final int x, final int y, final int z, final String name, final String symbol, final int color) {
        this(x, y, z, name, symbol, color, 0, false);
    }
    
    public Waypoint(final int x, final int y, final int z, final String name, final String symbol, final int color, final int type) {
        this(x, y, z, name, symbol, color, type, false);
    }
    
    public Waypoint(final int x, final int y, final int z, final String name, final String symbol, final int color, final int type, final boolean temp) {
        this(x, y, z, name, symbol, color, type, temp, true);
    }
    
    public Waypoint(final int x, final int y, final int z, final String name, final String symbol, final int color, final int type, final boolean temp, final boolean yIncluded) {
        this.disabled = false;
        this.type = 0;
        this.rotation = false;
        this.yaw = 0;
        this.x = x;
        this.y = y;
        this.z = z;
        this.symbol = symbol;
        this.color = color;
        this.type = type;
        this.name = name;
        this.temporary = temp;
        if (this.type == 1) {
            this.global = true;
        }
        this.yIncluded = yIncluded;
    }
    
    public double getDistanceSq(final double x, final double y, final double z) {
        final double d3 = this.x - x;
        final double d4 = this.y - y;
        final double d5 = this.z - z;
        return d3 * d3 + d4 * d4 + d5 * d5;
    }
    
    public String getLocalizedName() {
        return I18n.func_135052_a(this.name, new Object[0]);
    }
    
    public boolean isDisabled() {
        return this.disabled;
    }
    
    public void setDisabled(final boolean b) {
        this.temporary = false;
        this.disabled = b;
    }
    
    public int getType() {
        return this.type;
    }
    
    public void setType(final int type) {
        this.type = type;
        if (this.type == 1) {
            this.global = true;
        }
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getX(final double dimDiv) {
        if (dimDiv == 1.0) {
            return this.x;
        }
        return (int)Math.floor(this.x / dimDiv);
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getZ() {
        return this.z;
    }
    
    public int getZ(final double dimDiv) {
        if (dimDiv == 1.0) {
            return this.z;
        }
        return (int)Math.floor(this.z / dimDiv);
    }
    
    public void setX(final int x) {
        this.x = x;
    }
    
    public void setY(final int y) {
        this.y = y;
    }
    
    public void setZ(final int z) {
        this.z = z;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getNameSafe(final String replacement) {
        return this.getName().replace(":", replacement);
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public boolean isTemporary() {
        return this.temporary;
    }
    
    public void setTemporary(final boolean temporary) {
        this.temporary = temporary;
        this.disabled = false;
    }
    
    public String getSymbol() {
        return this.symbol;
    }
    
    public void setSymbol(final String symbol) {
        this.symbol = symbol;
    }
    
    public String getSymbolSafe(final String replacement) {
        return this.getSymbol().replace(":", replacement);
    }
    
    public boolean isRotation() {
        return this.rotation;
    }
    
    public void setRotation(final boolean rotation) {
        this.rotation = rotation;
    }
    
    public int getYaw() {
        return this.yaw;
    }
    
    public void setYaw(final int yaw) {
        this.yaw = yaw;
    }
    
    public int getColor() {
        if (this.color < 0) {
            return 0;
        }
        return this.color;
    }
    
    public int getActualColor() {
        return this.color;
    }
    
    public void setColor(final int c) {
        this.color = c;
    }
    
    public boolean isGlobal() {
        return this.global;
    }
    
    public void setGlobal(final boolean global) {
        if (this.type != 1) {
            this.global = global;
        }
    }
    
    public static String getStringFromStringSafe(final String stringSafe, final String replacement) {
        return stringSafe.replace(replacement, ":");
    }
    
    public boolean isServerWaypoint() {
        return false;
    }
    
    public String getComparisonName() {
        String comparisonName = this.getLocalizedName().toLowerCase().trim();
        if (comparisonName.startsWith("the ")) {
            comparisonName = comparisonName.substring(4);
        }
        if (comparisonName.startsWith("a ")) {
            comparisonName = comparisonName.substring(2);
        }
        return comparisonName;
    }
    
    public double getComparisonDistance(final Entity entity, final double dimDiv) {
        final double offX = this.getX(dimDiv) - entity.field_70165_t;
        final double offY = this.getY() - entity.field_70163_u;
        final double offZ = this.getZ(dimDiv) - entity.field_70161_v;
        return offX * offX + offY * offY + offZ * offZ;
    }
    
    private double getRenderSortingDistanceSquared() {
        final double fromCameraX = this.x - Waypoint.RENDER_SORTING_POS.field_72450_a;
        final double fromCameraY = this.yIncluded ? (this.y - Waypoint.RENDER_SORTING_POS.field_72448_b) : 0.0;
        final double fromCameraZ = this.z - Waypoint.RENDER_SORTING_POS.field_72449_c;
        return fromCameraX * fromCameraX + fromCameraY * fromCameraY + fromCameraZ * fromCameraZ;
    }
    
    @Override
    public int compareTo(final Waypoint other) {
        final double rsds = this.getRenderSortingDistanceSquared();
        final double otherRsds = other.getRenderSortingDistanceSquared();
        return (rsds > otherRsds) ? -1 : ((rsds == otherRsds) ? 0 : 1);
    }
    
    public boolean isYIncluded() {
        return this.yIncluded;
    }
    
    public void setYIncluded(final boolean yIncluded) {
        this.yIncluded = yIncluded;
    }
}
