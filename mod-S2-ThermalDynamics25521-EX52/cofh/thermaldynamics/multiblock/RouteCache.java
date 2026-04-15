// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.multiblock;

import java.util.List;
import java.util.Collections;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;

public class RouteCache<T extends IGridTileRoute<T, G>, G extends MultiBlockGrid<T>>
{
    public T origin;
    public LinkedList<Route<T, G>> outputRoutes;
    public LinkedList<Route<T, G>> stuffableRoutes;
    public HashSet<T> visited;
    public HashSet<T> outputvisited;
    public int maxPathLength;
    public boolean invalid;
    private LinkedList<Route<T, G>> validRoutes;
    private boolean isFinishedGenerating;
    
    public RouteCache(final T origin) {
        this(origin, origin.getMaxRange());
    }
    
    public RouteCache(final T origin, final int maxPathLength) {
        this.invalid = false;
        this.origin = origin;
        this.maxPathLength = maxPathLength;
        this.init();
    }
    
    public void init() {
        this.outputRoutes = new LinkedList<Route<T, G>>();
        if (this.origin.isOutput()) {
            final Route<T, G> singleOutput = new Route<T, G>(this.origin);
            singleOutput.routeFinished = true;
            this.outputRoutes.add(singleOutput);
        }
        this.stuffableRoutes = new LinkedList<Route<T, G>>();
        (this.validRoutes = new LinkedList<Route<T, G>>()).add(new Route<T, G>(this.origin));
        (this.visited = new HashSet<T>()).add(this.origin);
        this.outputvisited = new HashSet<T>();
        if (this.origin.isOutput()) {
            this.outputvisited.add(this.origin);
        }
    }
    
    public synchronized void generateCache() {
        while (this.processStep()) {}
    }
    
    public boolean processStep() {
        if (this.isFinishedGenerating || this.invalid) {
            return false;
        }
        boolean continueLoop = false;
        final LinkedList<Route<T, G>> newRoutes = new LinkedList<Route<T, G>>();
        for (final Route<T, G> curRoute : this.validRoutes) {
            this.moveForwards(curRoute, newRoutes);
            if (!curRoute.routeFinished) {
                continueLoop = true;
            }
        }
        this.validRoutes.addAll(newRoutes);
        if (!continueLoop) {
            this.finished();
        }
        return continueLoop;
    }
    
    private void finished() {
        this.visited.clear();
        this.outputvisited.clear();
        this.validRoutes.clear();
        this.isFinishedGenerating = true;
        Collections.sort(this.outputRoutes);
    }
    
    public void moveForwards(final Route<T, G> route, final LinkedList<Route<T, G>> newRoutes) {
        boolean foundRoute = false;
        T foundPath = null;
        if (route.routeFinished) {
            return;
        }
        if (route.pathDirections.size() > this.maxPathLength) {
            route.routeFinished = true;
            return;
        }
        byte foundDir = -1;
        for (byte i = 0; i < 6; ++i) {
            final T validTile = ((IGridTileRoute<T, G>)route.endPoint).getCachedTile(i);
            if (validTile != null) {
                if (!this.visited.contains(validTile)) {
                    this.visited.add(validTile);
                    validTile.onNeighborBlockChange();
                    if (validTile.canStuffItem()) {
                        this.stuffableRoutes.add(new Route<T, G>(route, validTile, i, true));
                    }
                    if (!foundRoute) {
                        foundPath = validTile;
                        foundDir = i;
                        foundRoute = true;
                    }
                    else {
                        newRoutes.add(new Route<T, G>(route, validTile, i, false));
                    }
                }
                if (validTile.isOutput() && !this.outputvisited.contains(validTile)) {
                    this.outputRoutes.add(new Route<T, G>(route, validTile, i, true));
                    this.outputvisited.add(validTile);
                }
            }
        }
        if (!foundRoute) {
            route.routeFinished = true;
        }
        else {
            route.pathDirections.add(foundDir);
            route.pathWeight += foundPath.getWeight();
            route.endPoint = foundPath;
        }
    }
    
    public boolean isFinishedGenerating() {
        return this.isFinishedGenerating;
    }
    
    public void reset() {
        this.isFinishedGenerating = false;
        this.init();
    }
    
    public void invalidate() {
        this.invalid = true;
        this.outputRoutes.clear();
        this.stuffableRoutes.clear();
        this.origin = null;
    }
}
