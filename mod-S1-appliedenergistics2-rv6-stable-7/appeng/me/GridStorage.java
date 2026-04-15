// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.core.worlddata.WorldData;
import java.io.IOException;
import appeng.core.AELog;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.ByteArrayInputStream;
import javax.xml.bind.DatatypeConverter;
import appeng.api.networking.IGrid;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import net.minecraft.nbt.NBTTagCompound;
import appeng.api.networking.IGridStorage;

public class GridStorage implements IGridStorage
{
    private final long myID;
    private final NBTTagCompound data;
    private final GridStorageSearch mySearchEntry;
    private final WeakHashMap<GridStorage, Boolean> divided;
    private WeakReference<IGrid> internalGrid;
    
    public GridStorage(final long id, final GridStorageSearch gss) {
        this.divided = new WeakHashMap<GridStorage, Boolean>();
        this.internalGrid = null;
        this.myID = id;
        this.mySearchEntry = gss;
        this.data = new NBTTagCompound();
    }
    
    public GridStorage(final String input, final long id, final GridStorageSearch gss) {
        this.divided = new WeakHashMap<GridStorage, Boolean>();
        this.internalGrid = null;
        this.myID = id;
        this.mySearchEntry = gss;
        NBTTagCompound myTag = null;
        try {
            final byte[] byteData = DatatypeConverter.parseBase64Binary(input);
            myTag = CompressedStreamTools.func_74796_a((InputStream)new ByteArrayInputStream(byteData));
        }
        catch (final Throwable t) {
            myTag = new NBTTagCompound();
        }
        this.data = myTag;
    }
    
    public GridStorage() {
        this.divided = new WeakHashMap<GridStorage, Boolean>();
        this.internalGrid = null;
        this.myID = 0L;
        this.mySearchEntry = null;
        this.data = new NBTTagCompound();
    }
    
    public String getValue() {
        final Grid currentGrid = (Grid)this.getGrid();
        if (currentGrid != null) {
            currentGrid.saveState();
        }
        try {
            final ByteArrayOutputStream out = new ByteArrayOutputStream();
            CompressedStreamTools.func_74799_a(this.data, (OutputStream)out);
            return DatatypeConverter.printBase64Binary(out.toByteArray());
        }
        catch (final IOException e) {
            AELog.debug(e);
            return "";
        }
    }
    
    public IGrid getGrid() {
        return (this.internalGrid == null) ? null : this.internalGrid.get();
    }
    
    void setGrid(final Grid grid) {
        this.internalGrid = new WeakReference<IGrid>(grid);
    }
    
    @Override
    public NBTTagCompound dataObject() {
        return this.data;
    }
    
    @Override
    public long getID() {
        return this.myID;
    }
    
    void addDivided(final GridStorage gs) {
        this.divided.put(gs, true);
    }
    
    boolean hasDivided(final GridStorage myStorage) {
        return this.divided.containsKey(myStorage);
    }
    
    void remove() {
        WorldData.instance().storageData().destroyGridStorage(this.myID);
    }
}
