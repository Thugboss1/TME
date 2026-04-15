// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import net.optifine.BlockPosM;
import java.util.Iterator;

public class Iterator3d implements Iterator<et>
{
    private IteratorAxis iteratorAxis;
    private BlockPosM blockPos;
    private int axis;
    private int kX;
    private int kY;
    private int kZ;
    private static final int AXIS_X = 0;
    private static final int AXIS_Y = 1;
    private static final int AXIS_Z = 2;
    
    public Iterator3d(et posStart, et posEnd, final int width, final int height) {
        this.blockPos = new BlockPosM(0, 0, 0);
        this.axis = 0;
        final boolean revX = posStart.p() > posEnd.p();
        final boolean revY = posStart.q() > posEnd.q();
        final boolean revZ = posStart.r() > posEnd.r();
        posStart = this.reverseCoord(posStart, revX, revY, revZ);
        posEnd = this.reverseCoord(posEnd, revX, revY, revZ);
        this.kX = (revX ? -1 : 1);
        this.kY = (revY ? -1 : 1);
        this.kZ = (revZ ? -1 : 1);
        final bhe vec = new bhe((double)(posEnd.p() - posStart.p()), (double)(posEnd.q() - posStart.q()), (double)(posEnd.r() - posStart.r()));
        final bhe vecN = vec.a();
        final bhe vecX = new bhe(1.0, 0.0, 0.0);
        final double dotX = vecN.b(vecX);
        final double dotXabs = Math.abs(dotX);
        final bhe vecY = new bhe(0.0, 1.0, 0.0);
        final double dotY = vecN.b(vecY);
        final double dotYabs = Math.abs(dotY);
        final bhe vecZ = new bhe(0.0, 0.0, 1.0);
        final double dotZ = vecN.b(vecZ);
        final double dotZabs = Math.abs(dotZ);
        if (dotZabs >= dotYabs && dotZabs >= dotXabs) {
            this.axis = 2;
            final et pos1 = new et(posStart.r(), posStart.q() - width, posStart.p() - height);
            final et pos2 = new et(posEnd.r(), posStart.q() + width + 1, posStart.p() + height + 1);
            final int countX = posEnd.r() - posStart.r();
            final double deltaY = (posEnd.q() - posStart.q()) / (1.0 * countX);
            final double deltaZ = (posEnd.p() - posStart.p()) / (1.0 * countX);
            this.iteratorAxis = new IteratorAxis(pos1, pos2, deltaY, deltaZ);
        }
        else if (dotYabs >= dotXabs && dotYabs >= dotZabs) {
            this.axis = 1;
            final et pos1 = new et(posStart.q(), posStart.p() - width, posStart.r() - height);
            final et pos2 = new et(posEnd.q(), posStart.p() + width + 1, posStart.r() + height + 1);
            final int countX = posEnd.q() - posStart.q();
            final double deltaY = (posEnd.p() - posStart.p()) / (1.0 * countX);
            final double deltaZ = (posEnd.r() - posStart.r()) / (1.0 * countX);
            this.iteratorAxis = new IteratorAxis(pos1, pos2, deltaY, deltaZ);
        }
        else {
            this.axis = 0;
            final et pos1 = new et(posStart.p(), posStart.q() - width, posStart.r() - height);
            final et pos2 = new et(posEnd.p(), posStart.q() + width + 1, posStart.r() + height + 1);
            final int countX = posEnd.p() - posStart.p();
            final double deltaY = (posEnd.q() - posStart.q()) / (1.0 * countX);
            final double deltaZ = (posEnd.r() - posStart.r()) / (1.0 * countX);
            this.iteratorAxis = new IteratorAxis(pos1, pos2, deltaY, deltaZ);
        }
    }
    
    private et reverseCoord(et pos, final boolean revX, final boolean revY, final boolean revZ) {
        if (revX) {
            pos = new et(-pos.p(), pos.q(), pos.r());
        }
        if (revY) {
            pos = new et(pos.p(), -pos.q(), pos.r());
        }
        if (revZ) {
            pos = new et(pos.p(), pos.q(), -pos.r());
        }
        return pos;
    }
    
    @Override
    public boolean hasNext() {
        return this.iteratorAxis.hasNext();
    }
    
    @Override
    public et next() {
        final et pos = this.iteratorAxis.next();
        switch (this.axis) {
            case 0: {
                this.blockPos.setXyz(pos.p() * this.kX, pos.q() * this.kY, pos.r() * this.kZ);
                return this.blockPos;
            }
            case 1: {
                this.blockPos.setXyz(pos.q() * this.kX, pos.p() * this.kY, pos.r() * this.kZ);
                return this.blockPos;
            }
            case 2: {
                this.blockPos.setXyz(pos.r() * this.kX, pos.q() * this.kY, pos.p() * this.kZ);
                return this.blockPos;
            }
            default: {
                this.blockPos.setXyz(pos.p() * this.kX, pos.q() * this.kY, pos.r() * this.kZ);
                return this.blockPos;
            }
        }
    }
    
    @Override
    public void remove() {
        throw new RuntimeException("Not supported");
    }
    
    public static void main(final String[] args) {
        final et posStart = new et(10, 20, 30);
        final et posEnd = new et(30, 40, 20);
        final Iterator3d it = new Iterator3d(posStart, posEnd, 1, 1);
        while (it.hasNext()) {
            final et blockPos = it.next();
            System.out.println("" + blockPos);
        }
    }
}
