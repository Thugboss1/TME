// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import gnu.trove.iterator.TByteIterator;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ByteArrayInputStream;
import javax.annotation.Nonnull;
import gnu.trove.list.TByteList;
import net.minecraft.util.math.BlockPos;
import gnu.trove.list.linked.TByteLinkedList;

public class Route<T extends IGridTileRoute<T, G>, G extends MultiBlockGrid<T>> implements Comparable<Route>
{
    public TByteLinkedList pathDirections;
    public T endPoint;
    public int pathWeight;
    public boolean routeFinished;
    public BlockPos dest;
    public static final byte[] tmpBuffer;
    
    public Route(final T myParent) {
        this.pathDirections = new TByteLinkedList();
        this.pathWeight = 0;
        this.routeFinished = false;
        this.endPoint = myParent;
    }
    
    public Route(final Route<T, G> prevRoute, final T newPlace, final byte direction, final boolean isFinished) {
        this.pathDirections = new TByteLinkedList();
        this.pathWeight = 0;
        this.routeFinished = false;
        this.pathDirections = new TByteLinkedList((TByteList)prevRoute.pathDirections);
        this.pathWeight = prevRoute.pathWeight + newPlace.getWeight();
        this.endPoint = newPlace;
        this.pathDirections.add(direction);
        this.routeFinished = isFinished;
    }
    
    public Route(final Route<T, G> prevRoute, final boolean endPath) {
        this.pathDirections = new TByteLinkedList();
        this.pathWeight = 0;
        this.routeFinished = false;
        this.pathDirections = new TByteLinkedList((TByteList)prevRoute.pathDirections);
        this.pathWeight = prevRoute.pathWeight;
        this.endPoint = prevRoute.endPoint;
        this.routeFinished = true;
    }
    
    public Route(final Route<T, G> prevRoute) {
        this.pathDirections = new TByteLinkedList();
        this.pathWeight = 0;
        this.routeFinished = false;
        this.pathDirections = new TByteLinkedList((TByteList)prevRoute.pathDirections);
        this.pathWeight = prevRoute.pathWeight;
        this.endPoint = prevRoute.endPoint;
        this.routeFinished = prevRoute.routeFinished;
    }
    
    @Override
    public int compareTo(@Nonnull final Route otherRoute) {
        if (this.pathWeight < otherRoute.pathWeight) {
            return -1;
        }
        if (this.pathWeight > otherRoute.pathWeight) {
            return 1;
        }
        if (this.pathDirections.size() < otherRoute.pathDirections.size()) {
            return -1;
        }
        if (this.pathDirections.size() > otherRoute.pathDirections.size()) {
            return 1;
        }
        return 0;
    }
    
    public Route copy() {
        return new Route(this);
    }
    
    public byte getNextDirection() {
        return this.pathDirections.removeAt(0);
    }
    
    public boolean hasNextDirection() {
        return this.pathDirections.size() > 0;
    }
    
    public int getCurrentDirection() {
        return this.pathDirections.get(0);
    }
    
    public int checkNextDirection() {
        return this.pathDirections.get(1);
    }
    
    public byte getLastSide() {
        return (byte)((this.pathDirections.size() > 0) ? this.pathDirections.get(this.pathDirections.size() - 1) : 0);
    }
    
    public Route(final byte[] b) {
        this.pathDirections = new TByteLinkedList();
        this.pathWeight = 0;
        this.routeFinished = false;
        final ByteArrayInputStream bais = new ByteArrayInputStream(b);
        try {
            byte[] array;
            if (bais.read() == 0) {
                array = new byte[bais.available()];
                bais.read(array);
            }
            else {
                final ByteArrayOutputStream baos = new ByteArrayOutputStream();
                final GZIPInputStream zis = new GZIPInputStream(bais);
                int n;
                while ((n = zis.read(Route.tmpBuffer)) >= 0) {
                    baos.write(Route.tmpBuffer, 0, n);
                }
                zis.close();
                array = baos.toByteArray();
            }
            for (final byte b2 : array) {
                final byte b3 = (byte)(b2 & 0x7);
                if (b3 < 6) {
                    this.pathDirections.add(b3);
                }
                final byte b4 = (byte)(b2 >> 3);
                if (b4 < 6) {
                    this.pathDirections.add(b4);
                }
            }
        }
        catch (final IOException ex) {}
    }
    
    public byte[] toByteArray() {
        final byte[] bytes = new byte[(this.pathDirections.size() + 1) / 2];
        int i = 0;
        final TByteIterator iterator = this.pathDirections.iterator();
        while (iterator.hasNext()) {
            bytes[i] = iterator.next();
            if (iterator.hasNext()) {
                final byte[] array = bytes;
                final int n = i;
                array[n] |= (byte)(iterator.next() << 3);
            }
            else {
                final byte[] array2 = bytes;
                final int n2 = i;
                array2[n2] |= 0x30;
            }
            ++i;
        }
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        try {
            if (bytes.length <= 20) {
                baos.write(0);
                baos.write(bytes);
            }
            else {
                baos.write(1);
                final GZIPOutputStream zos = new GZIPOutputStream(baos);
                zos.write(bytes);
                zos.close();
            }
        }
        catch (final IOException ex) {}
        return baos.toByteArray();
    }
    
    static {
        tmpBuffer = new byte[256];
    }
}
