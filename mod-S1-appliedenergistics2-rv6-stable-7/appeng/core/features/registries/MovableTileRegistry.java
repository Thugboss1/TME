// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.util.Iterator;
import appeng.api.movable.IMovableTile;
import appeng.api.exceptions.AppEngException;
import java.util.ArrayList;
import appeng.spatial.DefaultSpatialHandler;
import java.util.List;
import appeng.api.movable.IMovableHandler;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;
import net.minecraft.block.Block;
import java.util.HashSet;
import appeng.api.movable.IMovableRegistry;

public class MovableTileRegistry implements IMovableRegistry
{
    private final HashSet<Block> blacklisted;
    private final HashMap<Class<? extends TileEntity>, IMovableHandler> Valid;
    private final List<Class<? extends TileEntity>> test;
    private final List<IMovableHandler> handlers;
    private final DefaultSpatialHandler dsh;
    private final IMovableHandler nullHandler;
    
    public MovableTileRegistry() {
        this.blacklisted = new HashSet<Block>();
        this.Valid = new HashMap<Class<? extends TileEntity>, IMovableHandler>();
        this.test = new ArrayList<Class<? extends TileEntity>>();
        this.handlers = new ArrayList<IMovableHandler>();
        this.dsh = new DefaultSpatialHandler();
        this.nullHandler = new DefaultSpatialHandler();
    }
    
    @Override
    public void blacklistBlock(final Block blk) {
        this.blacklisted.add(blk);
    }
    
    @Override
    public void whiteListTileEntity(final Class<? extends TileEntity> c) {
        if (c.getName().equals(TileEntity.class.getName())) {
            throw new IllegalArgumentException(new AppEngException("Someone tried to make all tiles movable with " + c + ", this is a clear violation of the purpose of the white list."));
        }
        this.test.add(c);
    }
    
    @Override
    public boolean askToMove(final TileEntity te) {
        final Class myClass = te.getClass();
        IMovableHandler canMove = this.Valid.get(myClass);
        if (canMove == null) {
            canMove = this.testClass(myClass, te);
        }
        if (canMove != this.nullHandler) {
            if (te instanceof IMovableTile) {
                ((IMovableTile)te).prepareToMove();
            }
            te.func_145843_s();
            return true;
        }
        return false;
    }
    
    private IMovableHandler testClass(final Class myClass, final TileEntity te) {
        IMovableHandler handler = null;
        for (final IMovableHandler han : this.handlers) {
            if (han.canHandle(myClass, te)) {
                handler = han;
                break;
            }
        }
        if (handler != null) {
            this.Valid.put(myClass, handler);
            return handler;
        }
        if (te instanceof IMovableTile) {
            this.Valid.put(myClass, this.dsh);
            return this.dsh;
        }
        for (final Class<? extends TileEntity> testClass : this.test) {
            if (testClass.isAssignableFrom(myClass)) {
                this.Valid.put(myClass, this.dsh);
                return this.dsh;
            }
        }
        this.Valid.put(myClass, this.nullHandler);
        return this.nullHandler;
    }
    
    @Override
    public void doneMoving(final TileEntity te) {
        if (te instanceof IMovableTile) {
            final IMovableTile mt = (IMovableTile)te;
            mt.doneMoving();
        }
    }
    
    @Override
    public void addHandler(final IMovableHandler han) {
        this.handlers.add(han);
    }
    
    @Override
    public IMovableHandler getHandler(final TileEntity te) {
        final Class myClass = te.getClass();
        final IMovableHandler h = this.Valid.get(myClass);
        return (h == null) ? this.dsh : h;
    }
    
    @Override
    public IMovableHandler getDefaultHandler() {
        return this.dsh;
    }
    
    @Override
    public boolean isBlacklisted(final Block blk) {
        return this.blacklisted.contains(blk);
    }
}
