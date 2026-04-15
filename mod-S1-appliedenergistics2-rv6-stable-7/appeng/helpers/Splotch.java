// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.Vec3d;
import appeng.api.util.AEColor;
import net.minecraft.util.EnumFacing;

public class Splotch
{
    private final EnumFacing side;
    private final boolean lumen;
    private final AEColor color;
    private final int pos;
    
    public Splotch(final AEColor col, final boolean lit, final EnumFacing side, final Vec3d position) {
        this.color = col;
        this.lumen = lit;
        double x;
        double y;
        if (side == EnumFacing.SOUTH || side == EnumFacing.NORTH) {
            x = position.field_72450_a;
            y = position.field_72448_b;
        }
        else if (side == EnumFacing.UP || side == EnumFacing.DOWN) {
            x = position.field_72450_a;
            y = position.field_72449_c;
        }
        else {
            x = position.field_72448_b;
            y = position.field_72449_c;
        }
        final int a = (int)(x * 15.0);
        final int b = (int)(y * 15.0);
        this.pos = (a | b << 4);
        this.side = side;
    }
    
    public Splotch(final ByteBuf data) {
        this.pos = data.readByte();
        final int val = data.readByte();
        this.side = EnumFacing.field_82609_l[val & 0x7];
        this.color = AEColor.values()[val >> 3 & 0xF];
        this.lumen = ((val >> 7 & 0x1) > 0);
    }
    
    public void writeToStream(final ByteBuf stream) {
        stream.writeByte(this.pos);
        final int val = this.getSide().ordinal() | this.getColor().ordinal() << 3 | (this.isLumen() ? 128 : 0);
        stream.writeByte(val);
    }
    
    public float x() {
        return (this.pos & 0xF) / 15.0f;
    }
    
    public float y() {
        return (this.pos >> 4 & 0xF) / 15.0f;
    }
    
    public int getSeed() {
        final int val = this.getSide().ordinal() | this.getColor().ordinal() << 3 | (this.isLumen() ? 128 : 0);
        return Math.abs(this.pos + val);
    }
    
    public EnumFacing getSide() {
        return this.side;
    }
    
    public AEColor getColor() {
        return this.color;
    }
    
    public boolean isLumen() {
        return this.lumen;
    }
}
