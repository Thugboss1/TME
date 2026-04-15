// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.database;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.File;
import com.zeitheron.hammercore.lib.zlib.error.DatabaseException;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;

public class DatabaseWrapper
{
    public final Database db;
    
    public DatabaseWrapper(final Database db) {
        this.db = db;
    }
    
    public int size() {
        return this.db.size();
    }
    
    public TwoTuple<DatabaseEntry, Integer> addEntry(final String content, final String code) throws DatabaseException {
        if (this.db.dbType == EnumDBType.KEY_VALUE) {
            final DatabaseEntry dbe = new DatabaseEntry(content.getBytes(), code.getBytes(), this.db.dbType);
            return new TwoTuple<DatabaseEntry, Integer>(dbe, this.db.addEntry(dbe));
        }
        return null;
    }
    
    public TwoTuple<DatabaseEntry, Integer> addEntry(final String code) throws DatabaseException {
        if (this.db.dbType == EnumDBType.MATCHER) {
            final DatabaseEntry dbe = new DatabaseEntry(code.getBytes(), this.db.dbType);
            return new TwoTuple<DatabaseEntry, Integer>(dbe, this.db.addEntry(dbe));
        }
        return null;
    }
    
    public DatabaseEntry getEntry(final int id) {
        return this.db.getEntry(id);
    }
    
    public void save(final File out) throws IOException {
        final FileOutputStream fos = new FileOutputStream(out);
        this.save(fos);
        fos.close();
    }
    
    public void save(final OutputStream out) throws IOException {
        this.db.save(out);
    }
}
