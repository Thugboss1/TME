// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

public class Version
{
    public int major;
    public int minor;
    public int build;
    
    public Version(final int majorNum, final int minorNum, final int buildNum) {
        this.major = majorNum;
        this.minor = minorNum;
        this.build = buildNum;
    }
    
    public static Version get(final String s) {
        final String[] split = s.replace('.', ':').split(":");
        if (split.length != 3) {
            return null;
        }
        for (final String i : split) {
            for (final Character c : i.toCharArray()) {
                if (!Character.isDigit(c)) {
                    return null;
                }
            }
        }
        final int[] digits = new int[3];
        for (int j = 0; j < 3; ++j) {
            digits[j] = Integer.parseInt(split[j]);
        }
        return new Version(digits[0], digits[1], digits[2]);
    }
    
    public void reset() {
        this.major = 0;
        this.minor = 0;
        this.build = 0;
    }
    
    public byte comparedState(final Version version) {
        if (version.major > this.major) {
            return -1;
        }
        if (version.major != this.major) {
            return 1;
        }
        if (version.minor > this.minor) {
            return -1;
        }
        if (version.minor == this.minor) {
            return (byte)Integer.compare(this.build, version.build);
        }
        return 1;
    }
    
    @Override
    public String toString() {
        if (this.major == 0 && this.minor == 0 && this.build == 0) {
            return "";
        }
        return this.major + "." + this.minor + "." + this.build;
    }
    
    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + this.build;
        result = 31 * result + this.major;
        result = 31 * result + this.minor;
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        final Version other = (Version)obj;
        return this.build == other.build && this.major == other.major && this.minor == other.minor;
    }
}
