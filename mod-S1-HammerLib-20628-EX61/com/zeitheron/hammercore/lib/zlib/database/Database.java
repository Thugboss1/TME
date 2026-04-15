// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.database;

import java.util.Arrays;
import java.util.Iterator;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.ObjectInputStream;
import com.zeitheron.hammercore.lib.zlib.error.DatabaseException;
import java.io.IOException;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class Database
{
    public final EnumDBType dbType;
    private final List<DatabaseEntry> entries;
    
    public Database(final EnumDBType type) {
        this.entries = new ArrayList<DatabaseEntry>();
        this.dbType = type;
    }
    
    public Database(final File file, final EnumDBType type) throws IOException, DatabaseException {
        this(new FileInputStream(file), type);
    }
    
    public Database(final File in) throws IOException, DatabaseException {
        this(new FileInputStream(in));
    }
    
    public Database(final InputStream in) throws IOException, DatabaseException {
        this.entries = new ArrayList<DatabaseEntry>();
        final int type = in.read();
        this.dbType = ((type < 0 || type >= EnumDBType.values().length) ? null : EnumDBType.values()[type]);
        if (this.dbType == null) {
            this.report(in, "Unknown db type: " + type);
        }
        this.load(in, false);
    }
    
    public Database(final InputStream in, final EnumDBType type) throws IOException, DatabaseException {
        this.entries = new ArrayList<DatabaseEntry>();
        this.dbType = type;
        this.load(in, true);
    }
    
    private void load(final InputStream input, final boolean readType) throws IOException, DatabaseException {
        if (readType) {
            final int _tbyte = input.read();
            if (this.dbType.ordinal() != _tbyte) {
                throw this.report(input, "Invalid db type: " + _tbyte);
            }
        }
        final ObjectInputStream ois = new ObjectInputStream(input);
        int left = ois.readInt();
        int entry = 0;
        while (left > 0) {
            ++entry;
            try {
                final DatabaseEntry dbe = (DatabaseEntry)ois.readObject();
                if (dbe.type != this.dbType) {
                    throw this.report(ois, "Invalid db type (" + dbe.type.ordinal() + ") in entry #" + entry + ". Required: " + this.dbType.ordinal());
                }
                this.entries.add(dbe);
            }
            catch (final ClassNotFoundException ex) {}
            --left;
        }
        final int end = input.read();
        if (end != 85) {
            throw this.report(input, "Corrupted end of db (" + end + ") !");
        }
    }
    
    public void save(final OutputStream output) throws IOException {
        output.write(this.dbType.ordinal());
        final ObjectOutputStream out = (ObjectOutputStream)((output instanceof ObjectOutputStream) ? output : new ObjectOutputStream(output));
        out.writeInt(this.entries.size());
        for (final DatabaseEntry entry : this.entries) {
            out.writeObject(entry);
        }
        output.write(85);
    }
    
    public int size() {
        return this.entries.size();
    }
    
    public DatabaseEntry[] entries() {
        return this.entries.toArray(new DatabaseEntry[0]);
    }
    
    public int addEntry(final DatabaseEntry entry) throws DatabaseException {
        if (entry.type != this.dbType) {
            throw new DatabaseException("Invalid db type (" + entry.type.ordinal() + ") in entry " + entry + ". Required: " + this.dbType.ordinal());
        }
        for (final DatabaseEntry ent : this.entries) {
            if (Arrays.equals(ent.data, entry.data)) {
                if (ent.type.ordinal() != entry.type.ordinal()) {
                    continue;
                }
                return this.entries.indexOf(ent);
            }
        }
        int index = this.entries.indexOf(entry);
        if (index == -1) {
            this.entries.add(entry);
            index = this.entries.indexOf(entry);
        }
        return index;
    }
    
    public DatabaseEntry getEntry(final int id) {
        return this.entries.get(id);
    }
    
    public DatabaseException report(final InputStream input, final String message) throws IOException, DatabaseException {
        input.close();
        return new DatabaseException(message);
    }
}
